package net.daum.android.cafe.model.chat;

public class BlockUser extends BlockCafe {
    private String encTargetUserid;
    private String regdtYYYYMMDD;
    private String targetNickname;
    private String targetUserid;
    private String userid;

    public BlockUser() {
        super();
    }

    public String getRegdtYYYYMMDD() {
        return this.regdtYYYYMMDD;
    }

    public String getTargetNickname() {
        return this.targetNickname;
    }

    public String getTargetUserid() {
        return this.targetUserid;
    }

    public String getUserid() {
        return this.userid;
    }

    public void setTargetUserid(String s) {
        this.targetUserid = s;
    }

    public void setUserid(String s) {
        this.userid = s;
    }
}

