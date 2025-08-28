package net.daum.android.cafe.model.join;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class JoinQuestion implements Serializable {
    private List exampleAnswer;
    private String question;

    public JoinQuestion() {
        super();
    }

    public List getExampleAnswer() {
        if(this.exampleAnswer == null) {
            this.exampleAnswer = new ArrayList();
        }
        return this.exampleAnswer;
    }

    public String getQuestion() {
        return this.question;
    }
}

