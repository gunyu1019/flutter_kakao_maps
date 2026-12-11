# 기여 가이드

Kakao Map SDK for Flutter에 관심을 가져주셔서 감사합니다.
버그 제보, 기능 제안, 코드 수정, 테스트 보강, 문서 개선 등 다양한 기여를 환영합니다.

이 저장소의 이름은 `flutter_kakao_maps`이며, Dart 패키지 이름은 `kakao_map_sdk`입니다. 
Android · iOS의 네이티브 Kakao Maps SDK와 Web의 Kakao Maps JavaScript SDK를 공통 Dart API로 연결합니다.

## 1. 기여 시작하기

- 사용 중 발생한 문제는 [Bug report](https://github.com/gunyu1019/flutter_kakao_maps/issues/new?template=bug_report.md)로 알려주세요.
- 새로운 기능이나 개선 아이디어는 [Feature request](https://github.com/gunyu1019/flutter_kakao_maps/issues/new?template=feature_request.md)로 제안해 주세요.
- 오타 수정, 예제 개선, 재현 테스트 추가도 Pull Requests로 제안해주셔도 됩니다.
- 공개 API 변경이나 여러 플랫폼에 영향을 주는 기능은 구현 전에 이슈에서 지원 범위와 접근 방법을 논의하는 것을 권장합니다.

먼저, 기존 [이슈](https://github.com/gunyu1019/flutter_kakao_maps/issues)와 [PR](https://github.com/gunyu1019/flutter_kakao_maps/pulls)을 확인해 주세요.

## 2. 이슈 작성하기

버그 제보에는 다음 정보를 포함해 주세요. 
기존 [버그 제보 양식](.github/ISSUE_TEMPLATE/bug_report.md)을 사용하면 필요한 항목을 확인할 수 있습니다.

- 문제 요약과 최소 재현 코드, 재현 순서
- 기대한 결과와 실제 결과
- `kakao_map_sdk` 버전 또는 문제가 발생한 커밋
- `flutter --version`, 실행 플랫폼과 OS 버전
- Android 기기 모델 · ABI, iOS 기기 또는 시뮬레이터, Web 브라우저 종류 · 버전
- 관련 오류 메시지, 스택 트레이스, 필요한 경우 스크린샷이나 영상

기능 제안에는 해결하려는 문제, 사용 예시, 필요한 플랫폼을 적어주세요. 
Kakao Maps SDK의 관련 문서나 API가 있다면 링크를 함께 첨부하면 도움이 됩니다.

## 3. 개발 환경 설정

### 개발 도구

Flutter와 Dart는 [pubspec.yaml](pubspec.yaml)의 제약을 만족하면 됩니다.

| 항목          | Android                                              | iOS                                                                                                  |
|-------------|------------------------------------------------------|------------------------------------------------------------------------------------------------------|
| 개발 도구       | Android SDK(Android Studio), JDK 17                  | macOS, Xcode 15 이상                                                                                   |
| 최소 지원 OS    | API 23 (Android 6.0)                                 | iOS 13                                                                                               |
| 그래픽 / 빌드 요구 | OpenGL ES 2.0 이상, `compileSdk 34`                    | Swift 5.9 이상                                                                                         |
| 지원 아키텍처     | `armeabi-v7a`, `arm64-v8a` (`x86`, `x86_64` 미지원)     | 제한 없음                                                                                                |
| 의존성 관리      | Gradle                                               | Swift Package Manager, CocoaPods                                                                     |
| 기준 파일       | [android/build.gradle.kts](android/build.gradle.kts) | [Package.swift](ios/kakao_map_sdk/Package.swift), [kakao_map_sdk.podspec](ios/kakao_map_sdk.podspec) |

Web은 Chrome 등 Flutter Web을 지원하는 브라우저가 필요하고, 실험적 지원이라 네이티브와 기능 차이가 있습니다. 
자세한 내용은 [플랫폼 지원 범위](doc/gitbook/getting_started/platform-support.md)를 참고하시면 됩니다.

#### GitHub Codespaces

저장소에 [.devcontainer](.devcontainer)가 있어 Github Codespaces에서 바로 개발 환경을 만들 수 있습니다. 
Fork한 저장소 페이지에서 Code → Codespaces → Create codespace를 선택하세요.

컨테이너에는 Flutter, JDK, Gradle, Android SDK와 VS Code 확장(Dart·Flutter, Kotlin, Gradle, Swift)이 들어 있습니다. 
생성 후에 `flutter pub get`과 `.env` 작성은 직접 하셔야 됩니다. 
지도를 실제로 띄워 보는 확인은 에뮬레이터나 기기가 있는 로컬 환경에서 하시는 것을 권장드립니다.

### 저장소 준비

저장소를 Fork한 다음 본인의 저장소를 clone합니다.

```bash
git clone https://github.com/YOUR_USERNAME/flutter_kakao_maps.git
cd flutter_kakao_maps
git remote add origin https://github.com/gunyu1019/flutter_kakao_maps.git
git remote update origin
git switch -c feature/describe-your-change origin/develop
flutter pub get
```

일반적인 기여는 `develop`을 기준으로 작업하고 PR의 대상 브랜치도 `develop`으로 선택해 주세요. 
기존 이력에서는 `feature/...`, `bugfix/...`, `hotfix/...` 등의 작업 브랜치를 사용합니다. 
목적을 알 수 있는 이름을 권장합니다.

### 예제 앱 실행

예제 앱과 네이티브 통합 테스트는 `example/assets/config/.env`의 값을 읽습니다. 
해당 디렉터리와 파일을 만들고 본인의 **네이티브 앱 키**를 설정해 주세요.

```bash
mkdir -p example/assets/config
```

```dotenv
KAKAO_API_KEY=YOUR_NATIVE_APP_KEY
```

Kakao Developers의 플랫폼 등록 방법은 [애플리케이션 인증하기](doc/gitbook/getting_started/authentication.md)를 참고하세요. Android는 예제 앱의 패키지명과 본인의 서명 키 해시를, iOS는 번들 ID를 확인해야 합니다.

```bash
cd example
flutter pub get
flutter devices
flutter run -d <device-id>
```

`example/pubspec.yaml`은 루트 패키지를 `path: ../`로 참조하므로 로컬 수정 사항을 바로 확인할 수 있습니다.

Web에서 실제 지도를 실행하려면 `example/web/index.html`의 SDK 스크립트에 본인의 **JavaScript 키**를 설정하고 로컬 실행 주소를 허용 도메인으로 등록합니다. 
`.env`의 네이티브 키만으로 Web 지도가 인증되지는 않습니다.

```bash
# example/ 디렉터리에서 실행
flutter run -d chrome --web-port 8080
```

## 4. 프로젝트 구조

| 경로                                                               | 역할                                    |
|------------------------------------------------------------------|---------------------------------------|
| `lib/kakao_map_sdk.dart`                                         | 공통 Dart 라이브러리 진입점과 `part` 선언          |
| `lib/controller/`, `lib/controller/overlay/`                     | 지도 · 오버레이 API와 플랫폼 호출                 |
| `lib/models/`, `lib/channel/`, `lib/initializer/`, `lib/widget/` | 모델, 채널 정의, SDK 초기화, 지도 위젯             |
| `android/src/main/kotlin/kr/yhs/flutter_kakao_maps/`             | Android 구현: 컨트롤러, 핸들러, 변환기, 뷰         |
| `ios/kakao_map_sdk/Sources/kakao_map_sdk/`                       | iOS 구현: 컨트롤러, 핸들러, 변환기, 뷰             |
| `lib/web/`                                                       | JavaScript SDK 연동과 Web 전용 렌더링 · 수명 관리 |
| `test/`                                                          | 직렬화 · 채널 mock · 위젯 · 브라우저 테스트         |
| `doc/gitbook/`                                                   | 사용 문서와 플랫폼 지원 안내                      |
| `.github/workflows/`                                             | 린트, 테스트, 배포, 의존성 점검                   |

공통 Dart 코드는 `lib/kakao_map_sdk.dart`, Web 코드는 `lib/web/kakao_map_sdk_web.dart`를 중심으로 `part` · `part of` 구조를 사용합니다. 
파일을 추가할 때 관련 라이브러리 선언도 확인해 주세요.

## 5. 구현 시 확인할 사항

### 플랫폼 간 호출과 데이터 형식

공통 API를 수정할 때는 Dart 호출부뿐 아니라 영향을 받는 Android · iOS · Web의 핸들러와 변환기를 함께 확인합니다.

- 채널 메서드명, payload 키, 반환값, 이벤트 이름이 송신부와 수신부에서 일치해야 합니다.
- 숫자의 `int` · `double` 구분, `null` 처리, enum의 네이티브 값과 단위를 확인합니다. 예를 들어 POI 애니메이션 시간은 현재 `duration` 키와 정수 밀리초를 사용합니다.
- 모델 필드를 추가하면 `toMessageable()`, 해당하는 역직렬화, `copyWith()` 및 네이티브 변환 과정에서 값이 유지되는지 확인합니다.
- Web에서 제공할 수 없는 기능은 지원하는 것처럼 처리하지 말고, 기존 대체 동작과 [지원 범위 문서](doc/gitbook/getting_started/platform-support.md)를 검토해 주세요.
- 특정 플랫폼만 수정한 경우에도 공통 API와 다른 플랫폼에 영향이 없는지 확인하고, 검증한 범위를 PR에 적어주세요.

### 수명 관리와 오류 처리

지도와 오버레이는 네이티브 자원 또는 브라우저 이벤트 리스너를 가집니다. 관련 변경은 아래 상황을 함께 확인해 주세요.

- 지도 준비 전, 화면 이탈 후, 삭제된 오버레이에 대한 호출
- 지도 해제와 파괴 콜백의 중복 실행
- Android의 백그라운드 전환과 복귀
- Web의 이벤트 리스너 제거, 오버레이 컬렉션과 DOM 정리
- 네이티브 핸들러에서 결과나 오류를 반환하지 않아 Dart의 `Future`가 완료되지 않는 경로

잘못된 네이티브 자원 접근은 기존 `NativeCallGuard`와 오류 반환 방식을 참고해 처리합니다. 
정상 동작을 유지하기 위한 임시 우회 처리가 필요하다면 이유와 제한을 코드 · 문서 · PR에 설명해 주세요.

공개 메서드나 매개변수의 삭제 · 이름 · 타입 · 기본값을 변경할 때는 기존 사용자 코드에 미치는 영향을 확인합니다. 
호환성을 깨는 변경은 PR에 명시하고 대체 사용법을 안내해 주세요.

### 코드 스타일과 문서

- Dart는 `flutter_lints`와 `dart format`을 사용합니다.
- Kotlin은 CI의 **ktfmt 0.54, Google style**을 따릅니다.
- Swift는 CI의 **SwiftFormat** 검사를 따릅니다.
- 기능 수정과 관계없는 전체 파일 포맷 변경은 별도 커밋으로 구분하는 것을 권장합니다.
- 공개 API에는 Dart 문서 주석과 필요한 예제를 추가하고, 사용 방법이 바뀌면 `README.md` 또는 `doc/gitbook/`의 관련 문서도 수정해 주세요.

SDK 의존성을 변경할 때는 Android의 `android/build.gradle.kts`, iOS의 `ios/kakao_map_sdk/Package.swift`와 `ios/kakao_map_sdk.podspec`을 확인합니다. 
iOS는 SPM과 CocoaPods 양쪽에서 호환되는 SDK를 사용하도록 두 정의를 함께 검토하고, 신규 API의 플랫폼별 지원 여부를 확인해 주세요.

## 6. 테스트 및 검증

### 기본 검사

예제의 `.env` 파일과 의존성 설치를 마친 후 **저장소 루트**에서 실행합니다. 
정적 분석용으로 파일만 준비할 때는 `KAKAO_API_KEY=1234` 같은 더미 값을 사용할 수 있지만, 실제 지도 실행과 통합 테스트에는 유효한 키가 필요합니다.

```bash
flutter analyze
dart format --output=none --set-exit-if-changed lib example/lib
flutter test
```

포맷을 적용하려면 `dart format lib example/lib`를 실행합니다. 
테스트 파일을 수정했다면 해당 파일에도 포맷을 적용해 주세요. Kotlin · Swift 수정 시에는 [lint.yml](.github/workflows/lint.yml)의 도구와 옵션으로 해당 언어의 검사도 실행합니다.

### 변경에 맞는 테스트
| 변경 기능        | 파일명                                                                                                                            |
|--------------|--------------------------------------------------------------------------------------------------------------------------------|
| 모델 · 직렬화     | [serialization_test.dart](test/serialization_test.dart)                                                                        |
| 지도 · 오버레이 호출 | [controller_mocking_test.dart](test/controller_mocking_test.dart), [overlay_mocking_test.dart](test/overlay_mocking_test.dart) |
| 이벤트 · 오류     | [controller_handler_test.dart](test/controller_handler_test.dart)                                                              |
| 초기화 · 플랫폼 분기 | [sdk_initializer_mocking_test.dart](test/sdk_initializer_mocking_test.dart)                                                    |
| 위젯           | [kakao_map_widget_test.dart](test/kakao_map_widget_test.dart)                                                                  |
| Web 위젯 · 도형  | [kakao_map_widget_web_test.dart](test/kakao_map_widget_web_test.dart)                                                          |
| 네이티브 지도 연동   | [app_test.dart](example/integration_test/app_test.dart)                                                                        |                                                                   |

버그 수정은 가능하면 수정 전 실패하고 수정 후 통과하는 회귀 테스트를 추가합니다. 
플랫폼 분기 테스트는 실행 PC의 OS에만 의존하지 않도록 `debugDefaultTargetPlatformOverride` 등 기존 mock 방식을 참고하고, 변경한 전역 상태와 채널 핸들러는 테스트 후 복원해 주세요.

브라우저 전용 위젯 테스트는 루트에서 별도로 실행합니다.

```bash
flutter test --platform chrome test/kakao_map_widget_web_test.dart
```

이 테스트는 Web 위젯과 플랫폼 분기를 검사합니다. 실제 JavaScript SDK의 지도 렌더링이나 오버레이 동작은 `example/`을 브라우저에서 실행하여 별도로 확인해 주세요.

네이티브 통합 테스트는 앱 인증과 테스트 기기를 준비한 뒤 실행합니다.

```bash
cd example
flutter test integration_test/app_test.dart -d <device-id>
```

현재 통합 테스트 일부는 지도 준비 시간 초과 등 headless 환경의 제약이 있으면 검증을 건너뛸 수 있습니다. 명령의 성공 여부와 함께 실제로 지도 관련 검증이 수행됐는지 로그를 확인해 주세요.

네이티브 코드 · 의존성 · 플랫폼 설정을 변경했다면 해당 예제 빌드도 확인합니다.

```bash
# example/ 디렉터리에서 필요한 플랫폼의 명령을 실행
flutter build apk --release
flutter build ios --simulator --debug
flutter build web --release --wasm
```

빌드는 실제 지도 동작 검증을 대신하지 않습니다. 
지도 · 카메라 · 오버레이 변경은 가능한 기기에서 동작도 확인하고, 확인하지 못한 플랫폼과 이유를 PR에 적어주세요.

### CI 실행 범위

현재 [린트](.github/workflows/lint.yml)와 [테스트](.github/workflows/test.yml) 워크플로는 `main` 대상 PR과 `main` push에서 자동 실행됩니다. 
**`develop` 대상 PR에서는 이 검사들이 자동으로 실행되지 않습니다.** 
로컬 검사 결과를 PR에 첨부하고, 필요한 CI 실행은 메인테이너와 조율해 주세요.
iOS 통합 테스트에는 Repository Secret의 앱 키도 필요합니다.

## 7. 커밋 메시지

기존 커밋 이력의 `[Type] 설명` 형식을 권장합니다. 가능한 영어로 작성하시는 것을 권장하며, 짧고 간략하게 변경 대상과 동작을 적습니다.

```text
[Feat] Add mergeOverlappingHoles property to shape point models
[Fix] Rename POI payload key millis to duration and use int durations
[Test] Verify serialization and copying of overlapping-hole merge settings
[Docs] Add documentation for merging overlapping holes in polygon shapes
```

| Type         | 용도                       |
|--------------|--------------------------|
| `Feat`       | 기능 추가 · 확장, SDK 의존성 업데이트 |
| `Fix`        | 버그 수정                    |
| `Docs`       | 사용 문서, API 주석, 변경 이력     |
| `Test`       | 테스트 추가 · 수정              |
| `Refactor`   | 코드 구조 개선                 |
| `Formatting` | 포맷 정리                    |
| `CI`         | GitHub Actions 등 자동화 설정  |
| `Deploy`     | 버전 변경과 배포 준비             |

관련 이슈가 있다면 기존 이력처럼 `[Fix] #번호 - 설명` 또는 설명 뒤의 `(#번호)`로 연결할 수 있습니다. 
한 커밋에는 관련된 변경을 담고, 기능 · 버그 수정과 문서 · 테스트를 검토하기 쉽게 정리해 주세요.

## 8. Pull Request 제출

1. 최신 `origin/develop`을 기준으로 작업했는지 확인합니다.
2. 구현과 필요한 테스트 · 문서를 수정하고 관련 검사를 실행합니다.
3. 본인의 Fork에 작업 브랜치를 push합니다.
4. 원본 저장소 `gunyu1019/flutter_kakao_maps`의 **`develop` 브랜치**를 대상으로 PR을 만듭니다.
5. [PR 템플릿](.github/PULL_REQUEST_TEMPLATE.md)을 채우고 리뷰 의견을 반영합니다.

PR 제목에도 `[Fix] 설명`, `[Feat] 설명`처럼 변경 목적을 적는 것을 권장합니다. 본문에는 아래 내용을 포함해 주세요.

- **Change Log**: 해결한 문제, 수정 전후 동작, 주요 변경 사항
- **Issue Number**: 관련 이슈 링크 또는 번호
- **검증 결과**: 실행한 명령, 기기 · OS · 브라우저, 성공 · 실패 · 미검증 여부
- **플랫폼 영향**: Android · iOS · Web별 적용 범위와 제한
- **호환성**: 공개 API 변경 여부와 필요한 마이그레이션 방법

템플릿의 Checklist는 해당하는 항목만 표시합니다. 
버그 수정 · 기능 추가 · 호환성을 깨는 변경은 변경 유형을 나타내므로 모든 항목을 체크할 필요는 없습니다. 화면 변화가 있다면 스크린샷이나 영상을 첨부해 주세요.

버전 변경과 배포는 메인테이너와 조율합니다. 
일반적인 기여에서 `pubspec.yaml`과 podspec의 **패키지 버전**을 임의로 올리거나 릴리스 태그를 만들 필요는 없습니다. 
사용자에게 보이는 변경 사항은 PR에 설명하고 필요한 문서 · 변경 이력을 함께 정리해 주세요.

## 9. 라이선스와 민감한 정보

기여한 코드는 프로젝트의 [BSD 3-Clause License](LICENSE)에 따라 제공됩니다. 외부 코드를 추가할 때는 원본 라이선스와 필요한 저작권 표기를 확인해 주세요.

앱 키, 인증 정보, 서명 파일 등 민감한 정보는 공개 이슈 · PR · 로그에 포함하지 마세요! 보안상 민감한 제보는 [이메일](mailto:gunyu1019@gmail.com)를 이용해 주세요.
