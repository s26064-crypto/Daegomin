import java.io.IOException;

/** 대훈이를 만나는 화면. 콘솔, 창, 사이트 모두 open()으로 연다. */
public interface Screen {

    void open() throws IOException;
}
