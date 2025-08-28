package net.daum.android.cafe.model;

import java.io.Serializable;

public class SearchHistoryCompat implements Serializable {
    private int _id;
    private String date;
    private String query;
    private String userid;

    public SearchHistoryCompat() {
        super();
    }

    public String getDate() {
        return this.date;
    }

    public String getQuery() {
        return this.query;
    }

    public String getUserid() {
        return this.userid;
    }

    public int get_id() {
        return this._id;
    }

    public void setDate(String s) {
        this.date = s;
    }

    public void setQuery(String s) {
        this.query = s;
    }

    public void setUserid(String s) {
        this.userid = s;
    }

    public void set_id(int v) {
        this._id = v;
    }
}

