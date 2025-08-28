package net.daum.android.cafe.model;

import java.io.Serializable;

public class CheerWidget implements Serializable {
    private String bgImage;
    private int widgetId;

    public CheerWidget() {
        super();
    }

    public String getBgImage() {
        return this.bgImage;
    }

    public int getWidgetId() {
        return this.widgetId;
    }
}

