package net.daum.android.cafe.model.apply;

import java.io.Serializable;
import java.util.ArrayList;

public class ApplyResult implements Serializable {
    private String fldId;
    private String grpCode;
    private ApplyMember member;
    private ArrayList questions;
    private String regDate;

    public ApplyResult() {
        super();
    }

    public String getFldId() {
        return this.fldId;
    }

    public String getGrpCode() {
        return this.grpCode;
    }

    public ApplyMember getMember() {
        return this.member;
    }

    public ArrayList getQuestions() {
        return this.questions;
    }

    public String getRegDate() {
        return this.regDate;
    }

    public void setFldId(String s) {
        this.fldId = s;
    }

    public void setGrpCode(String s) {
        this.grpCode = s;
    }

    public void setMember(ApplyMember applyMember0) {
        this.member = applyMember0;
    }

    public void setQuestions(ArrayList arrayList0) {
        this.questions = arrayList0;
    }

    public void setRegDate(String s) {
        this.regDate = s;
    }
}

