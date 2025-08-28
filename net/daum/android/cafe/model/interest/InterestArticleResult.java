package net.daum.android.cafe.model.interest;

import android.content.Context;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.model.RequestResult;

public class InterestArticleResult extends RequestResult {
    public static final String OFF = "OFF";
    public static final String ON = "ON";
    private String dataid;
    private String fldid;
    private String grpcode;
    private String turn;

    public InterestArticleResult() {
        super();
        this.grpcode = "";
        this.fldid = "";
        this.dataid = "";
        this.turn = "OFF";
    }

    public InterestArticleResult(String s, String s1, String s2, boolean z) {
        super();
        String s3 = "OFF";
        this.turn = "OFF";
        this.grpcode = s;
        this.fldid = s1;
        this.dataid = s2;
        if(z) {
            s3 = "ON";
        }
        this.turn = s3;
        this.setResultCode(200);
    }

    public String getDataid() {
        return this.dataid;
    }

    public String getDisplayToastMessage(Context context0) {
        if(this.isResultOk()) {
            return this.isOn() ? context0.getString(Z0.InterestArticleSettingFragment_success_on_interest_article) : context0.getString(Z0.InterestArticleSettingFragment_success_off_interest_article);
        }
        return this.isDefinedErrorCode() ? this.getResultMessage() : context0.getString(Z0.InterestArticleSettingFragment_failed_to_set_interest_article);
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getTurn() {
        return this.turn;
    }

    public boolean isOff() {
        return "OFF".equals(this.turn);
    }

    public boolean isOn() {
        return "ON".equals(this.turn);
    }

    public void setArticleInfo(String s, String s1, String s2) {
        this.grpcode = s;
        this.fldid = s1;
        this.dataid = s2;
    }
}

