package net.daum.android.cafe.model;

import java.io.Serializable;
import java.util.List;

public class FavArticle implements Serializable {
    protected int cmtCnt;
    protected String dataid;
    protected String fldid;
    protected String fldname;
    protected String grpcode;
    protected String grpid;
    protected String grpname;
    protected List imgurls;
    protected boolean open;
    protected boolean searchOpen;
    private String searchQuery;
    protected String title;
    protected int viewCnt;

    public FavArticle() {
        super();
    }

    public String getDataid() {
        return this.dataid;
    }

    public String getFldid() {
        return this.fldid;
    }

    public String getFldname() {
        return this.fldname;
    }

    public String getGrpcode() {
        return this.grpcode;
    }

    public String getGrpid() {
        return this.grpid;
    }

    public String getGrpname() {
        return this.grpname;
    }

    public String getTitle() {
        return this.title;
    }

    public boolean isOpen() {
        return this.open;
    }

    public boolean isSearchOpen() {
        return this.searchOpen;
    }

    public void setDataid(String s) {
        this.dataid = s;
    }

    public void setFldid(String s) {
        this.fldid = s;
    }

    public void setFldname(String s) {
        this.fldname = s;
    }

    public void setGrpcode(String s) {
        this.grpcode = s;
    }

    public void setGrpid(String s) {
        this.grpid = s;
    }

    public void setGrpname(String s) {
        this.grpname = s;
    }

    public void setOpen(boolean z) {
        this.open = z;
    }

    public void setSearchOpen(boolean z) {
        this.searchOpen = z;
    }

    public void setSearchQuery(String s) {
        this.searchQuery = s;
    }

    public void setTitle(String s) {
        this.title = s;
    }
}

