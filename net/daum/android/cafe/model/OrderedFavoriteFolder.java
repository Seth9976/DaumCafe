package net.daum.android.cafe.model;

public class OrderedFavoriteFolder {
    private String fldid;
    private String grpid;

    public OrderedFavoriteFolder() {
        super();
        this.grpid = "";
        this.fldid = "";
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setGrpid(String s) {
        this.grpid = s;
    }
}

