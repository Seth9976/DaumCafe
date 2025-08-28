package net.daum.android.cafe.model.schedule;

public class ScheduleFolderInfo {
    private String fldid;
    private String grpcode;
    private String notiyn;

    public ScheduleFolderInfo(String s, String s1, String s2) {
        super();
        this.grpcode = s;
        this.fldid = s1;
        this.notiyn = s2;
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public boolean isNotiYN() {
        return "Y".equals(this.notiyn);
    }

    public void setNotiyn(String s) {
        this.notiyn = s;
    }
}

