# finale-backend

핀알래 (Finále) | 내 금융 혜택, 알고 고를래.

기준 문서(기획, DB 스키마, API 명세): [finale-docs](https://github.com/3Pingus/finale-docs)

## 기술 스택

| 구분 | 내용 |
|:---|:---|
| 언어 | Java 21 |
| 프레임워크 | Spring Boot 4.1.3 (Web MVC, Validation) |
| 빌드 | Gradle 9.9.4 |
| DB 접근 | MyBatis (mybatis-spring-boot-starter 4.1.0) |
| DB | PostgreSQL |
| 기타 | Lombok |

## 로컬 설정

`src/main/resources/application-local.yml.example`을 복사해 `application-local.yml`을 만들고 본인 값을 채웁니다. `application-local.yml`은 `.gitignore`에 들어 있습니다.

## 오류 응답

모든 오류는 아래 형식으로 돌려줍니다. 값이 없는 필드는 빠집니다. 오류 코드 목록은 finale-docs [`api/spec.md`](https://github.com/3Pingus/finale-docs/blob/main/api/spec.md)의 "오류 응답"을 봅니다.

```json
{
  "code": "...",
  "message": "...",
  "fieldErrors": [ { "field": "...", "reason": "...", "message": "..." } ],
  "details": { },
  "traceId": "..."
}
```

관련 코드: `com.finale.global.error` (`ErrorCode`, `BusinessException`, `ErrorResponse`, `GlobalExceptionHandler`)

## 브랜치와 병합

간소화된 Git Flow(`main` - `develop` - `feature`)를 씁니다.

| 병합 | 방식 |
|:---|:---|
| `feature` → `develop` | Squash and Merge |
| `develop` → `main` | Create a merge commit |

## 커밋 규칙

[Angular Commit Convention](https://github.com/angular/angular/blob/main/contributing-docs/commit-message-guidelines.md)을 따르고, 헤더와 본문은 한국어로 씁니다.

```text
<type>: <summary>             ← 헤더 (필수)

<body>                        ← 본문 (docs를 빼면 필수, 20자 이상)

<footer>                      ← 꼬리말 (선택)
```

| type | 쓰임 |
|:---|:---|
| `feat` | 새 기능 |
| `fix` | 버그 수정 |
| `docs` | 문서만 변경 |
| `refactor` | 기능 추가도 버그 수정도 아닌 코드 변경 |
| `perf` | 성능 개선 |
| `test` | 테스트 추가·수정 |
| `build` | 빌드 시스템, 외부 의존성 변경 |
| `ci` | CI 설정·스크립트 변경 |

- **scope**: 쓰지 않습니다.
- **summary**: 끝에 마침표를 찍지 않습니다.
- **body**: 왜 바꿨는지를 씁니다. 필요하면 바꾸기 전과 후를 비교합니다.
- **footer**: 호환성이 깨지는 변경(`BREAKING CHANGE: ...`), 관련 이슈·PR(`Closes #12`)을 적습니다.

## PR

PR 본문에는 아래 세 가지를 적습니다.

1. **무엇을 했나?** (작업 요약)
2. **어떻게 테스트했나?** (로컬 실행 결과, 스크린샷 등)
3. **리뷰어에게 부탁할 점** (고민했던 부분)
