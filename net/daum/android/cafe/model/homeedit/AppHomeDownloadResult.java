package net.daum.android.cafe.model.homeedit;

import net.daum.android.cafe.model.RequestResult;

public class AppHomeDownloadResult extends RequestResult {
    private AppHomeBody appHome;

    public AppHomeDownloadResult() {
        super();
    }

    public AppHomeBody getAppHome() {
        return this.appHome;
    }

    public void setAppHome(AppHomeBody appHomeBody0) {
        this.appHome = appHomeBody0;
    }
}

