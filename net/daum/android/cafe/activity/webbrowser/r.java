package net.daum.android.cafe.activity.webbrowser;

import android.webkit.WebView;

public interface r {
    boolean handleCancelUrl(String arg1, WebView arg2);

    boolean handleReturnUrl(String arg1, WebView arg2);

    boolean handleScheme(String arg1, WebView arg2);
}

