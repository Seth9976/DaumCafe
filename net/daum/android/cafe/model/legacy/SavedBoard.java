package net.daum.android.cafe.model.legacy;

public class SavedBoard {
    private String fldid;
    private String fldname;
    private String fldtype;
    private String grpcode;
    private String userid;

    public SavedBoard() {
        super();
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getFldname() {
        return this.fldname;
    }

    public String getFldtype() {
        return this.fldtype;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getUserid() {
        return this.userid;
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setFldname(String s) {
        this.fldname = s;
    }

    public void setFldtype(String s) {
        this.fldtype = s;
    }

    public void setGrpcode(String s) {
        this.grpcode = s;
    }

    public void setUserid(String s) {
        this.userid = s;
    }
}

