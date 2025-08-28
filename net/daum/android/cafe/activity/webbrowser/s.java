package net.daum.android.cafe.activity.webbrowser;

import android.webkit.WebView;

public interface s {
    void onPageFinished(WebView arg1);

    void onWebViewHistoryChange(WebBrowserWebViewClient.HistoryType arg1, boolean arg2);
}

