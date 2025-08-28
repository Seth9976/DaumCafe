package net.daum.android.cafe.model.apply;

import java.util.ArrayList;
import net.daum.android.cafe.model.BasicInfoRequestResult;

public class ApplyWriteResult extends BasicInfoRequestResult {
    private ArrayList answers;
    private ApplyConfig config;

    public ApplyWriteResult() {
        super();
    }

    public ArrayList getAnswers() {
        return this.answers;
    }

    public ApplyConfig getConfig() {
        return this.config;
    }

    @Override  // net.daum.android.cafe.model.RequestResult
    public String toString() {
        return super.toString() + "ApplyWriteResult{config=" + this.config + ",answers=" + this.answers + '}';
    }
}

