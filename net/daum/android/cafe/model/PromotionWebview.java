package net.daum.android.cafe.model;

import java.io.Serializable;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;

public class PromotionWebview implements Serializable {
    private String permlink;
    private String viewType;

    public PromotionWebview() {
        super();
    }

    public String getPermlink() {
        return this.permlink;
    }

    public WebBrowserType getTypeForWebBrowser() {
        if("N".equals(this.viewType.toUpperCase())) {
            return WebBrowserType.NotOpenForever;
        }
        return "D".equals(this.viewType.toUpperCase()) ? WebBrowserType.NotOpenToday : WebBrowserType.Default;
    }

    public void setPermlink(String s) {
        this.permlink = s;
    }

    public void setViewType(String s) {
        this.viewType = s;
    }
}

