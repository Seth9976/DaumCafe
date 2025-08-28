package net.daum.android.cafe.model.homeedit;

public class AppHomeBody {
    private String lastupdatedt;
    private String platform;
    private String userid;
    private int version;
    private String view;

    public AppHomeBody(String s, String s1) {
        super();
        this.view = s1;
        this.platform = s;
    }

    public String getPlatform() {
        return this.platform;
    }

    public String getUserid() {
        return this.userid;
    }

    public int getVersion() {
        return this.version;
    }

    public String getView() {
        return this.view;
    }

    public boolean matchId(String s) {
        return this.getUserid().equals(s);
    }

    public boolean matchPlatform(String s) {
        return this.getPlatform().equals(s);
    }

    public void setPlatform(String s) {
        this.platform = s;
    }

    public void setUserid(String s) {
        this.userid = s;
    }

    public void setVersion(int v) {
        this.version = v;
    }

    public void setView(String s) {
        this.view = s;
    }
}

