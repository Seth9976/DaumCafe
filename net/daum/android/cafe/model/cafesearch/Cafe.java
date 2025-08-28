package net.daum.android.cafe.model.cafesearch;

public class Cafe {
    private String cateid;
    private String catename;
    private String grpcode;
    private String grpdesc;
    private String grpid;
    private String grpname;
    private String iconimg;
    private String parcateid;
    private String parcatename;
    private double rank;
    private String regdt;
    private double score;
    private double totmbr;

    public Cafe(String s, String s1, String s2, String s3, String s4, double f, String s5, double f1, double f2, String s6, String s7, String s8, String s9) {
        super();
        this.grpid = s;
        this.grpcode = s1;
        this.grpname = s2;
        this.grpdesc = s3;
        this.iconimg = s4;
        this.totmbr = f;
        this.regdt = s5;
        this.score = f1;
        this.rank = f2;
        this.cateid = s6;
        this.catename = s7;
        this.parcateid = s8;
        this.parcatename = s9;
    }

    public String getCateid() {
        return this.cateid;
    }

    public String getCatename() {
        return this.catename;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getGrpdesc() {
        return this.grpdesc;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public String getGrpname() {
        return this.grpname;
    }

    public String getIconimg() {
        return this.iconimg;
    }

    public String getParcateid() {
        return this.parcateid;
    }

    public String getParcatename() {
        return this.parcatename;
    }

    public double getRank() {
        return this.rank;
    }

    public String getRegdt() {
        return this.regdt;
    }

    public double getScore() {
        return this.score;
    }

    public double getTotmbr() {
        return this.totmbr;
    }
}

