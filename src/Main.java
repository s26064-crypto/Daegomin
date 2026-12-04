import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.file.Path;

/**
 * 대훈이의 고민 해결소를 시작하는 곳.
 * 번호로 화면을 고르면 그 화면을 연다.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        BufferedReader in = new BufferedReader(new InputStreamReader(System.in, DaehuniConsole.inputCharset()));

        Counselor daehuni = new Daehuni(); // 상담사 자리에 대훈이를 넣는다
        Screen screen = null;
        while (screen == null) {
            System.out.print("화면을 골라 줘 (1 콘솔, 2 창, 3 사이트) > ");
            String number = in.readLine();
            if (number == null) { // Ctrl+Z 등으로 입력이 끝난 경우
                return;
            }
            screen = pick(number.strip(), in, daehuni);
        }
        screen.open(); // 어떤 화면이든 여는 방법은 똑같다
    }

    /** 번호에 맞는 화면을 만든다. 없는 번호면 null. */
    static Screen pick(String number, BufferedReader in, Counselor daehuni) throws IOException {
        return switch (number) {
            case "1" -> new DaehuniConsole(in, System.out, daehuni);
            case "2" -> new DaehuniWindow(daehuni);
            case "3" -> new DaehuniServer(8080, Path.of("web"), daehuni);
            default -> null;
        };
    }
}
