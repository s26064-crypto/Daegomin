import java.io.IOException;
import java.nio.file.Path;

/**
 * 대훈이의 고민 해결소를 시작하는 곳.
 * 실행하고 브라우저에서 http://localhost:8080 에 들어가면 된다.
 */
public class Main {

    public static void main(String[] args) throws IOException {
        Counselor daehuni = new Daehuni(); // 상담사 자리에 대훈이를 넣는다
        new DaehuniServer(8080, Path.of("web"), daehuni).open();
    }
}
