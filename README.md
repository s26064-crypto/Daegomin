# 대훈이의 고민 해결소

고민을 적으면 대훈이가 해결책 하나를 랜덤으로 알려 주는 사이트예요. 서버와 답 고르기는 자바, 화면은 HTML, CSS, JS로 만들었어요.
고민 내용과 상관없이 `src/Daehuni.java`에 적어 둔 답변 중 하나가 나오고, 같은 답은 연달아 나오지 않아요.

```
Q. 내가 연애를 할 수 있을까요?
대훈이: "될 놈은 된다. 그리고 너는 될 놈이다."
```

## 실행 방법

JDK 17 이상이 필요해요. 프로젝트 폴더에서 컴파일하고 `Main`을 실행해요.

```bash
javac -d out src/*.java
java -cp out Main
```

브라우저로 http://localhost:8080 에 들어가서, 고민을 적고 `물어보기`를 누르면 돼요. 끄려면 `Ctrl+C`.

8080을 다른 프로그램이 쓰고 있으면 번호를 바꿔서 켤 수 있어요.

```bash
java -cp out DaehuniServer 9000
```

자바 서버가 `web` 폴더의 화면을 보여 주고, 버튼을 누르면 JS가 서버의 `/answer`에 물어봐서 자바(`Daehuni`)가 고른 대답을 받아 와요.

## 객체 지향을 쓴 곳

| 개념 | 쓴 곳 |
|------|-------|
| 객체, 캡슐화 | `Daehuni`: 답변 목록과 방금 나온 번호를 `private`으로 숨겨요 |
| 상속 | `Daehuni extends Friend`: 빈칸 검사와 `reply()`는 `Friend`한테 물려받아요 |
| 인터페이스 | `Daehuni implements Counselor`: 고민을 들으면 `reply()`로 대답한다는 약속. 서버는 이 약속만 알아요 |
| 다형성, 오버라이딩 | `Friend`는 `answer()`를 부르기만 하고, 실제로는 `Daehuni`가 오버라이딩한 `answer()`가 실행돼요 |

## 테스트

```bash
javac -d out src/*.java test/*.java
java -cp out DaehuniTest
```

## 파일 구조

| 파일 | 하는 일 |
|------|---------|
| `src/Main.java` | 시작하는 곳: 대훈이를 만들고 사이트를 연다 |
| `src/Daehuni.java` | 대훈이: 답변 목록, 랜덤 뽑기 |
| `src/Friend.java` | 대훈이의 부모 클래스: 빈칸이면 다시 물어보고, 아니면 답을 돌려준다 |
| `src/Counselor.java` | 대훈이가 구현하는 인터페이스: `reply()` 약속 |
| `src/DaehuniServer.java` | 자바 웹 서버: 화면 파일과 `/answer` 대답 |
| `web/index.html`, `web/style.css`, `web/app.js` | 사이트 화면 |
| `test/DaehuniTest.java` | JUnit 없이 돌아가는 테스트 |
