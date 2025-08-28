package net.daum.android.cafe.model.chat;

public class BlockCafe {
    private String grpid;
    private String grpname;
    private long regdt;

    public BlockCafe() {
        super();
        this.grpname = "";
    }

    public String getGrpid() {
        return this.grpid;
    }

    public String getGrpname() {
        return this.grpname;
    }

    public long getRegdt() {
        return this.regdt;
    }

    public void setGrpid(String s) {
        this.grpid = s;
    }

    public void setGrpname(String s) {
        this.grpname = s;
    }

    public void setRegdt(long v) {
        this.regdt = v;
    }
}

