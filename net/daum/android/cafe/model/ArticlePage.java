package net.daum.android.cafe.model;

import java.io.Serializable;

public class ArticlePage implements Serializable {
    private String dataid;
    private int favorShrtCmtCnt;
    private int favorViewCnt;
    private String fldid;
    private String grpcode;
    private boolean isUpdate;
    private String mode;
    private String regDttm;
    private int rowNum;
    private String searchCtx;

    public ArticlePage(String s, String s1, String s2) {
        super();
        this.mode = "";
        this.regDttm = "";
        this.grpcode = s;
        this.fldid = s1;
        this.dataid = s2;
    }

    public String getDataid() {
        return this.dataid;
    }

    public int getFavorShrtCmtCnt() {
        return this.favorShrtCmtCnt;
    }

    public int getFavorViewCnt() {
        return this.favorViewCnt;
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getMode() {
        return this.mode;
    }

    public String getRegDttm() {
        return this.regDttm;
    }

    public int getRowNum() {
        return this.rowNum;
    }

    public String getSearchCtx() {
        return this.searchCtx;
    }

    public boolean isUpdate() {
        return this.isUpdate;
    }

    public void setDataid(String s) {
        this.dataid = s;
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setGrpcode(String s) {
        this.grpcode = s;
    }

    public void setMode(String s) {
        this.mode = s;
    }

    public void setSearchCtx(String s) {
        this.searchCtx = s;
    }

    public void setUpdate(boolean z) {
        this.isUpdate = z;
    }
}

