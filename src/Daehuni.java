import java.util.List;
import java.util.Random;

// 질문에 대한 답
public class Daehuni {

    // 고민을 안 적고 냈을 때 하는 말 (테스트도 이 값을 쓴다)
    static final String BLANK_REPLY = "고민을 적어줘";

    private static final List<String> ANSWERS = List.of(
            "급할수록 돌아가",
            "아니 이건 불가능이야",
            "이건 가능이야",
            "오늘 말고 내일 하자",
            "난 1번이 좋아",
            "난 2번이 좋아",
            "난 3번이 좋아",
            "난 4번이 좋아",
            "오늘은 아무것도 하지 말자",
            "오늘은 무조건 하는거야",
            "지금 당장 운동해",
            "내일로 미루지마",
            "짧고 굵게 해야해"
    );

    private final Random random;
    private int lastIndex = -1;

    public Daehuni() {
        this(new Random());
    }

    public Daehuni(Random random) {
        this.random = random;
    }

    // 사용자가 질문을 하지 않고 공백으로 내는걸 방지하는 예외처리
    public String reply(String worry) {
        if (worry == null || worry.isBlank()) {
            return BLANK_REPLY;
        }
        return "\"" + answer() + "\"";
    }
    // 계속해서 중복된 답이 나올 수 있으므로 같은 답이 연속으로 나오지 않게 하는 코드
    public String answer() {
        int index;
        do {
            index = random.nextInt(ANSWERS.size());
        } while (index == lastIndex);
        lastIndex = index;
        return ANSWERS.get(index);
    }
    // 모든 답변 목록을 돌려주는 코드
    public List<String> answers() {
        return ANSWERS;
    }
}
