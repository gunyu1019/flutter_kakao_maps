package kr.yhs.flutter_kakao_maps.controller.overlay.handler

import com.kakao.vectormap.LatLng
import com.kakao.vectormap.label.BadgeOptions
import com.kakao.vectormap.label.Label
import com.kakao.vectormap.label.LabelLayer
import com.kakao.vectormap.label.LabelLayerOptions
import com.kakao.vectormap.label.LabelManager
import com.kakao.vectormap.label.LabelOptions
import com.kakao.vectormap.label.LabelStyles
import com.kakao.vectormap.label.PathOptions
import com.kakao.vectormap.label.PolylineLabel
import com.kakao.vectormap.label.PolylineLabelOptions
import com.kakao.vectormap.label.PolylineLabelStyles
import io.flutter.plugin.common.MethodCall
import io.flutter.plugin.common.MethodChannel
import kr.yhs.flutter_kakao_maps.converter.CameraTypeConverter.asLatLng
import kr.yhs.flutter_kakao_maps.converter.LabelTypeConverter.asBadgeOptions
import kr.yhs.flutter_kakao_maps.converter.LabelTypeConverter.asLabelLayerOptions
import kr.yhs.flutter_kakao_maps.converter.LabelTypeConverter.asLabelOptions
import kr.yhs.flutter_kakao_maps.converter.LabelTypeConverter.asLabelStyles
import kr.yhs.flutter_kakao_maps.converter.LabelTypeConverter.asPathOptions
import kr.yhs.flutter_kakao_maps.converter.LabelTypeConverter.asPolylineTextOption
import kr.yhs.flutter_kakao_maps.converter.LabelTypeConverter.asPolylineTextStyles
import kr.yhs.flutter_kakao_maps.converter.PrimitiveTypeConverter.asBoolean
import kr.yhs.flutter_kakao_maps.converter.PrimitiveTypeConverter.asFloat
import kr.yhs.flutter_kakao_maps.converter.PrimitiveTypeConverter.asInt
import kr.yhs.flutter_kakao_maps.converter.PrimitiveTypeConverter.asLong
import kr.yhs.flutter_kakao_maps.converter.PrimitiveTypeConverter.asMap
import kr.yhs.flutter_kakao_maps.converter.PrimitiveTypeConverter.asString

interface LabelControllerHandler {
  val labelManager: LabelManager?

  fun labelHandle(call: MethodCall, result: MethodChannel.Result) {
    val arguments = call.arguments!!.asMap<Any?>()
    if (labelManager == null) {
      throw NullPointerException("LabelManager is null.")
    }

    val layer =
      arguments["layerId"]?.asString()?.let<String, LabelLayer> { labelManager!!.getLayer(it) }
    val poi = layer?.run { arguments["poiId"]?.asString()?.let(layer::getLabel) }
    val polylineText = layer?.run { arguments["labelId"]?.asString()?.let(layer::getPolylineLabel) }

    val poiBadgeId = arguments["badgeId"]?.asString()

    when (call.method) {
      "createLabelLayer" -> {
        createLabelLayer(arguments.asLabelLayerOptions(), result::success)
      }
      "removeLabelLayer" -> {
        removeLabelLayer(layer!!, result::success)
      }
      "addPoiStyle" -> {
        addPoiStyle(arguments.asLabelStyles()!!, result::success)
      }
      "addPoi" -> {
        val poiOption = arguments["poi"]!!.asLabelOptions(labelManager!!)
        addPoi(layer!!, poiOption, result::success)
      }
      "addPolylineText" -> {
        val labelOption = arguments["label"]!!.asPolylineTextOption()
        addPolylineText(layer!!, labelOption, result::success)
      }
      "removePoi" -> removePoi(layer!!, poi!!, result::success)
      "removePolylineText" -> removePolylineText(layer!!, polylineText!!, result::success)
      // poi Handler
      "changePoiOffsetPosition" -> {
        val x = arguments["x"]?.asFloat()!!
        val y = arguments["y"]?.asFloat()!!
        val forceDpScale = arguments["forceDpScale"]?.asBoolean()
        changePoiOffsetPosition(poi!!, x, y, forceDpScale, result::success)
      }
      "changePoiVisible" -> {
        val visible = arguments["visible"]?.asBoolean()!!
        val autoMove = arguments["autoMove"]?.asBoolean()
        val duration = (arguments["duration"] as Number?)?.toInt()
        changePoiVisible(poi!!, visible, autoMove, duration, result::success)
      }
      "changePoiStyle" -> {
        val styleId = arguments["styleId"]?.asString()!!
        val transition = arguments["transition"]?.asBoolean() ?: false
        changePoiStyle(poi!!, styleId, transition, result::success)
      }
      "changePoiText" -> {
        val text = arguments["text"]?.asString()!!
        val transition = arguments["transition"]?.asBoolean() ?: false
        changePoiText(poi!!, text, transition, result::success)
      }
      "invalidatePoi" -> {
        val styleId = arguments["styleId"]?.asString()!!
        val text = arguments["text"]?.asString()!!
        val transition = arguments["transition"]?.asBoolean() ?: false
        invalidatePoi(poi!!, styleId, text, transition, result::success)
      }
      "movePoi" -> {
        val position = arguments.asLatLng()
        val duration = (arguments["duration"] as Number?)?.toInt()
        movePoi(poi!!, position, duration, result::success)
      }
      "rotatePoi" -> {
        val angle = arguments["angle"]?.asFloat()!!
        val duration = (arguments["duration"] as Number?)?.toInt()
        rotatePoi(poi!!, angle, duration, result::success)
      }
      "scalePoi" -> {
        val x = arguments["x"]?.asFloat()!!
        val y = arguments["y"]?.asFloat()!!
        val duration = (arguments["duration"] as Number?)?.toInt()
        scalePoi(poi!!, x, y, duration, result::success)
      }
      "rankPoi" -> {
        val rank = arguments["rank"]?.asLong()!!
        rankPoi(poi!!, rank, result::success)
      }
      // polyline text handler
      "changePolylineTextStyle" -> {
        val style = arguments["styles"]?.asPolylineTextStyles()
        val text = arguments["text"]?.asString()
        changePolylineTextAndStyle(polylineText!!, style!!, text, result::success)
      }
      "changePolylineTextVisible" -> {
        val visible = arguments["visible"]?.asBoolean()!!
        changePolylineTextVisible(polylineText!!, visible, result::success)
      }
      // label layer handler
      "changeVisibleAllPoi" -> {
        val visible = arguments["visible"]?.asBoolean()!!
        changePoiAllVisible(layer!!, visible, result::success)
      }
      "changeVisibleAllPolylineText" -> {
        val visible = arguments["visible"]?.asBoolean()!!
        changePolylineTextAllVisible(layer!!, visible, result::success)
      }
      "setLayerClickable" -> {
        val clickable = arguments["clickable"]?.asBoolean()!!
        changeLabelLayerClickable(layer!!, clickable, result::success)
      }
      "setLayerZOrder" -> {
        val zOrder = arguments["zOrder"]?.asInt()!!
        changeLabelLayerZOrder(layer!!, zOrder, result::success)
      }
      "addPoiBadge" -> {
        val badgeOption = arguments["badge"]!!.asBadgeOptions()
        val badgeVisible = arguments["badge"]!!.asMap<Any?>()["visible"]?.asBoolean() ?: true
        addPoiBadge(poi!!, badgeOption, badgeVisible, result::success)
      }
      "removePoiBadge" -> removePoiBadge(poi!!, poiBadgeId!!, result::success)
      "changePoiBadgeVisible" -> {
        val visible = arguments["visible"]?.asBoolean()!!
        changePoiBadgeVisible(poi!!, poiBadgeId!!, visible, result::success)
      }
      "addShareTransformPoi" -> {
        val targetLabelLayerId = arguments["targetLabelLayerId"]?.asString()!!
        val targetPoiId = arguments["targetPoiId"]?.asString()!!
        val targetPoi = labelManager?.getLayer(targetLabelLayerId)?.getLabel(targetPoiId)!!
        addShareTransformPoi(poi!!, targetPoi, result::success)
      }
      "addShareTransformShape" -> {
        val targetShapeLayerId = arguments["targetShapeLayerId"]?.asString()!!
        val targetShapeId = arguments["targetShapeId"]?.asString()!!
        addShareTransformPoi(poi!!, targetShapeLayerId, targetShapeId, result::success)
      }
      "removeShareTransformPoi" -> {
        val targetLabelLayerId = arguments["targetLabelLayerId"]?.asString()!!
        val targetPoiId = arguments["targetPoiId"]?.asString()!!
        val targetPoi = labelManager?.getLayer(targetLabelLayerId)?.getLabel(targetPoiId)!!
        removeShareTransformPoi(poi!!, targetPoi, result::success)
      }
      "removeShareTransformShape" -> {
        val targetShapeLayerId = arguments["targetShapeLayerId"]?.asString()!!
        val targetShapeId = arguments["targetShapeId"]?.asString()!!
        removeShareTransformPoi(poi!!, targetShapeLayerId, targetShapeId, result::success)
      }
      "addSharePositionPoi" -> {
        val targetLabelLayerId = arguments["targetLabelLayerId"]?.asString()!!
        val targetPoiId = arguments["targetPoiId"]?.asString()!!
        val targetPoi = labelManager?.getLayer(targetLabelLayerId)?.getLabel(targetPoiId)!!
        addSharePositionPoi(poi!!, targetPoi, result::success)
      }
      "removeSharePositionPoi" -> {
        val targetLabelLayerId = arguments["targetLabelLayerId"]?.asString()!!
        val targetPoiId = arguments["targetPoiId"]?.asString()!!
        val targetPoi = labelManager?.getLayer(targetLabelLayerId)?.getLabel(targetPoiId)!!
        removeSharePositionPoi(poi!!, targetPoi, result::success)
      }
      "movePathPoi" -> movePathPoi(poi!!, arguments.asPathOptions(), result::success)
      else -> result.notImplemented()
    }
  }

  fun createLabelLayer(options: LabelLayerOptions, onSuccess: (Any?) -> Unit)

  fun removeLabelLayer(layer: LabelLayer, onSuccess: (Any?) -> Unit)

  fun addPoiStyle(style: LabelStyles, onSuccess: (Any?) -> Unit)

  fun addPoi(layer: LabelLayer, poi: LabelOptions, onSuccess: (String?) -> Unit)

  fun removePoi(layer: LabelLayer, poi: Label, onSuccess: (Any?) -> Unit)

  fun addPolylineText(layer: LabelLayer, label: PolylineLabelOptions, onSuccess: (String?) -> Unit)

  fun removePolylineText(layer: LabelLayer, label: PolylineLabel, onSuccess: (Any?) -> Unit)

  // Poi Controller
  fun changePoiOffsetPosition(
    poi: Label,
    x: Float,
    y: Float,
    forceDpScale: Boolean?,
    onSuccess: (Any?) -> Unit,
  )

  fun changePoiVisible(
    poi: Label,
    visible: Boolean,
    autoMove: Boolean?,
    duration: Int?,
    onSuccess: (Any?) -> Unit,
  )

  fun changePoiStyle(poi: Label, styleId: String, transition: Boolean, onSuccess: (Any?) -> Unit)

  fun changePoiText(poi: Label, text: String, transition: Boolean, onSuccess: (Any?) -> Unit)

  fun invalidatePoi(
    poi: Label,
    styleId: String,
    text: String,
    transition: Boolean,
    onSuccess: (Any?) -> Unit,
  )

  fun movePoi(poi: Label, position: LatLng, millis: Int?, onSuccess: (Any?) -> Unit)

  fun rotatePoi(poi: Label, angle: Float, millis: Int?, onSuccess: (Any?) -> Unit)

  fun scalePoi(poi: Label, x: Float, y: Float, millis: Int?, onSuccess: (Any?) -> Unit)

  fun rankPoi(poi: Label, rank: Long, onSuccess: (Any?) -> Unit)

  // Polyline Text Controller
  fun changePolylineTextAndStyle(
    label: PolylineLabel,
    style: PolylineLabelStyles,
    text: String?,
    onSuccess: (Any?) -> Unit,
  )

  fun changePolylineTextVisible(label: PolylineLabel, visible: Boolean, onSuccess: (Any?) -> Unit)

  // Label Controller
  fun changePoiAllVisible(layer: LabelLayer, visible: Boolean, onSuccess: (Any?) -> Unit)

  fun changePolylineTextAllVisible(layer: LabelLayer, visible: Boolean, onSuccess: (Any?) -> Unit)

  fun changeLabelLayerClickable(layer: LabelLayer, clickable: Boolean, onSuccess: (Any?) -> Unit)

  fun changeLabelLayerZOrder(layer: LabelLayer, zOrder: Int, onSuccess: (Any?) -> Unit)

  fun addPoiBadge(
    poi: Label,
    badgeOption: BadgeOptions,
    visible: Boolean,
    onSuccess: (String?) -> Unit,
  )

  fun removePoiBadge(poi: Label, badgeId: String, onSuccess: (Any?) -> Unit)

  fun changePoiBadgeVisible(
    poi: Label,
    badgeId: String,
    visible: Boolean,
    onSuccess: (Any?) -> Unit,
  )

  fun addShareTransformPoi(poi: Label, targetPoi: Label, onSuccess: (Any?) -> Unit)

  fun addShareTransformPoi(
    poi: Label,
    targetShapeLayerId: String,
    targetShapeId: String,
    onSuccess: (Any?) -> Unit,
  )

  fun removeShareTransformPoi(poi: Label, targetPoi: Label, onSuccess: (Any?) -> Unit)

  fun removeShareTransformPoi(
    poi: Label,
    targetShapeLayerId: String,
    targetShapeId: String,
    onSuccess: (Any?) -> Unit,
  )

  fun addSharePositionPoi(poi: Label, targetPoi: Label, onSuccess: (Any?) -> Unit)

  fun removeSharePositionPoi(poi: Label, targetPoi: Label, onSuccess: (Any?) -> Unit)

  fun movePathPoi(poi: Label, path: PathOptions, onSuccess: (Any?) -> Unit)
}
