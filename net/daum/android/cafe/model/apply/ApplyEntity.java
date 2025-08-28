package net.daum.android.cafe.model.apply;

import r6.c;

public class ApplyEntity {
    @c("answer")
    private String answer;
    @c("questionId")
    private int questionId;

    public ApplyEntity() {
        super();
    }

    public String getAnswer() {
        return this.answer;
    }

    public int getQuestionId() {
        return this.questionId;
    }

    public void setAnswer(String s) {
        this.answer = s;
    }

    public void setQuestionId(int v) {
        this.questionId = v;
    }
}

