package net.daum.android.cafe.model.cafe;

import net.daum.android.cafe.model.RequestResult;

public class CafeIconResult extends RequestResult {
    private String iconImage;

    public CafeIconResult() {
        super();
    }

    public String getIconImage() {
        return this.iconImage;
    }

    public void setIconImage(String s) {
        this.iconImage = s;
    }
}

