package net.daum.android.cafe.model.apply;

public class ApplyQuestion {
    // 部分失败：枚举糖化
    // 枚举按原样呈现，而不是糖化为Java 5枚举。
    public static final class QuestionType extends Enum {
        private static final QuestionType[] $VALUES;
        public static final enum QuestionType image;
        public static final enum QuestionType text;

        private static QuestionType[] $values() [...] // Inlined contents

        static {
            QuestionType.text = new QuestionType("text", 0);
            QuestionType.image = new QuestionType("image", 1);
            QuestionType.$VALUES = new QuestionType[]{QuestionType.text, QuestionType.image};
        }

        private QuestionType(String s, int v) {
            super(s, v);
        }

        public static QuestionType valueOf(String s) {
            return (QuestionType)Enum.valueOf(QuestionType.class, s);
        }

        public static QuestionType[] values() {
            return (QuestionType[])QuestionType.$VALUES.clone();
        }
    }

    private String answer;
    private String answerId;
    private String description;
    private int order;
    private String question;
    private int questionId;
    private String questionType;
    private String type;

    public ApplyQuestion() {
        super();
    }

    public String getAnswer() {
        return this.answer == null ? "" : this.answer;
    }

    public String getAnswerId() {
        return this.answerId;
    }

    public String getDescription() {
        return this.description;
    }

    public int getOrder() {
        return this.order;
    }

    public String getQuestion() {
        return this.question;
    }

    public int getQuestionId() {
        return this.questionId;
    }

    // 去混淆评级： 低(20)
    public QuestionType getType() {
        return "image".equals(this.type) || "image".equals(this.questionType) ? QuestionType.image : QuestionType.text;
    }

    public void setAnswer(String s) {
        this.answer = s;
    }

    public void setAnswerId(String s) {
        this.answerId = s;
    }

    public void setDescription(String s) {
        this.description = s;
    }

    public void setOrder(int v) {
        this.order = v;
    }

    public void setQuestion(String s) {
        this.question = s;
    }

    public void setQuestionId(int v) {
        this.questionId = v;
    }

    public void setQuestionType(String s) {
        this.questionType = s;
    }

    public void setType(String s) {
        this.type = s;
    }
}

