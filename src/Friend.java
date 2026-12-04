// 고민을 들어 주는 친구. 어떤 답을 할지는 물려받은 클래스가 정한다
public abstract class Friend {

    // 고민을 안 적고 냈을 때 하는 말 (테스트도 이 값을 쓴다)
    static final String BLANK_REPLY = "고민을 적어줘";

    // 사용자가 질문을 하지 않고 공백으로 내는걸 방지하는 예외처리
    public String reply(String worry) {
        if (worry == null || worry.isBlank()) {
            return BLANK_REPLY;
        }
        return "\"" + answer() + "\"";
    }

    public abstract String answer();
}
