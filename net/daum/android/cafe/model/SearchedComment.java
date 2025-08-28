package net.daum.android.cafe.model;

import java.io.Serializable;

public class SearchedComment implements Serializable {
    private int cmtdataid;
    private String cmtdepth;

    public SearchedComment() {
        super();
    }

    public int getCmtdataid() {
        return this.cmtdataid;
    }

    public String getCmtdepth() {
        return this.cmtdepth;
    }
}

