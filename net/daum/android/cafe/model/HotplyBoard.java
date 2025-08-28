package net.daum.android.cafe.model;

import java.io.Serializable;

public class HotplyBoard implements Serializable {
    private int count;
    private String fldid;
    private String fldname;
    private String fldtype;
    private String grpid;
    private String grpname;
    private String iconImage;
    private int id;

    public HotplyBoard() {
        super();
        this.id = -1;
        this.count = -1;
        this.grpid = "";
        this.grpname = "";
        this.fldid = "";
        this.fldtype = "";
        this.fldname = "";
        this.iconImage = "";
    }

    public int getCount() {
        return this.count;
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

    public String getGrpid() {
        return this.grpid;
    }

    public String getGrpname() {
        return this.grpname;
    }

    public String getIconImage() {
        return this.iconImage;
    }

    public int getId() {
        return this.id;
    }

    public void setCount(int v) {
        this.count = v;
    }

    public void setId(int v) {
        this.id = v;
    }
}

