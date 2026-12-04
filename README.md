# 대훈이의 고민 해결소

고민을 적으면 대훈이가 해결책 하나를 랜덤으로 알려 주는 자바 프로그램이에요. 사이트 버전, 창(화면) 버전, 콘솔 버전이 있어요.
고민 내용과 상관없이 `src/Daehuni.java`에 적어 둔 답변 중 하나가 나오고, 같은 답은 연달아 나오지 않아요.

```
=== 대훈이의 고민 해결소 ===
고민을 적어 주면 대훈이가 해결책을 알려 줄게!

고민을 적어 줘 (끝내려면 '끝') > 내가 연애를 할 수 있을까요?
대훈이: "될 놈은 된다. 그리고 너는 될 놈이다."
```

## 실행 방법

JDK 17 이상이 필요해요. 먼저 컴파일하고:

```bash
javac -d out src/*.java
```

`Main`을 실행하고 번호로 화면을 골라요. (1 콘솔, 2 창, 3 사이트)

```bash
java -cp out Main
```

콘솔 버전은 `끝`을 입력하면 끝나요. 창과 사이트는 아래처럼 바로 켤 수도 있어요.

**사이트 버전:** 프로젝트 폴더에서 서버를 켜고, 브라우저로 http://localhost:8080 에 들어가요. 끄려면 `Ctrl+C`.

```bash
java -cp out DaehuniServer
```

자바 서버가 `web` 폴더의 화면(HTML, CSS, JS)을 보여 주고, 버튼을 누르면 JS가 서버의 `/answer`에 물어봐서 자바(`Daehuni`)가 고른 대답을 받아 와요.

**창 버전:** 고민을 적고 엔터를 치거나 `물어보기`를 누르면 돼요.

```bash
java -cp out DaehuniWindow
```

## 객체 지향을 쓴 곳

| 개념 | 쓴 곳 |
|------|-------|
| 객체, 캡슐화 | `Daehuni`: 답변 목록과 방금 나온 번호를 `private`으로 숨겨요 |
| 상속 | `Daehuni extends Friend`: 빈칸 검사와 `reply()`는 `Friend`한테 물려받아요 |
| 인터페이스 | `Daehuni implements Counselor`: 고민을 들으면 `reply()`로 대답한다는 약속. 세 화면은 이 약속만 알아요 |
| 다형성, 오버라이딩 | `Friend`는 `answer()`를 부르기만 하고, 실제로는 `Daehuni`가 오버라이딩한 `answer()`가 실행돼요 |

화면 쪽에도 썼어요.

| 개념 | 쓴 곳 |
|------|-------|
| 상속, 오버라이딩 | `RoundButton extends JButton`: 버튼 기능은 물려받고 `paintComponent()`만 다시 써서 둥글게 그려요 |
| 인터페이스 | `Screen`: 콘솔, 창, 사이트가 모두 지켜야 하는 `open()` 약속 |
| 다형성 | `Main`: 어떤 화면을 골라도 `screen.open()` 한 줄로 열어요 |

## 테스트

```bash
javac -d out src/*.java test/*.java
java -cp out DaehuniTest
```

## 파일 구조

| 파일 | 하는 일 |
|------|---------|
| `src/DaehuniServer.java` | 사이트 버전 서버: 화면 파일과 `/answer` 대답 |
| `web/index.html`, `web/style.css`, `web/app.js` | 사이트 화면 |
| `src/DaehuniWindow.java` | 창 버전 (Swing) |
| `src/RoundButton.java` | 알약 모양 둥근 버튼 |
| `src/RoundTextField.java` | 알약 모양 입력칸 (예시 문구, 클릭하면 파란 테두리) |
| `src/RoundPanel.java` | 대답이 들어가는 둥근 카드 |
| `src/Main.java` | 시작하는 곳: 번호로 화면을 골라서 연다 |
| `src/Screen.java` | 세 화면이 구현하는 인터페이스 |
| `src/DaehuniConsole.java` | 콘솔 버전: 고민을 입력받고 대훈이 답을 출력하는 반복 |
| `src/Daehuni.java` | 대훈이: 답변 목록, 랜덤 뽑기 |
| `src/Friend.java` | 대훈이의 부모 클래스: 빈칸이면 다시 물어보고, 아니면 답을 돌려준다 |
| `src/Counselor.java` | 대훈이가 구현하는 인터페이스: `reply()` 약속 |
| `test/DaehuniTest.java` | JUnit 없이 돌아가는 테스트 |
