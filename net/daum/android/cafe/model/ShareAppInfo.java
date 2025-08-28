package net.daum.android.cafe.model;

import java.io.Serializable;

public class ShareAppInfo implements Serializable {
    private int iconRes;
    private String name;

    public ShareAppInfo(String s, int v) {
        super();
        this.name = s;
        this.iconRes = v;
    }

    public int getIconRes() {
        return this.iconRes;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String s) {
        this.name = s;
    }
}

