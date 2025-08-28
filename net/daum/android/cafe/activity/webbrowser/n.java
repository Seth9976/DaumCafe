package net.daum.android.cafe.activity.webbrowser;

import android.view.inputmethod.InputMethodManager;
import android.webkit.WebView;
import kotlin.jvm.internal.A;

public final class n implements s {
    public final WebBrowserActivity a;

    public n(WebBrowserActivity webBrowserActivity0) {
        super();
        this.a = webBrowserActivity0;
    }

    @Override  // net.daum.android.cafe.activity.webbrowser.s
    public void onPageFinished(WebView webView0) {
        A.checkNotNullParameter(webView0, "view");
        WebBrowserActivity webBrowserActivity0 = this.a;
        if(webBrowserActivity0.h().getNeedRequestFocus()) {
            webView0.requestFocus();
            Object object0 = webBrowserActivity0.getSystemService("input_method");
            A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            ((InputMethodManager)object0).showSoftInput(webView0, 1);
        }
    }

    @Override  // net.daum.android.cafe.activity.webbrowser.s
    public void onWebViewHistoryChange(WebBrowserWebViewClient.HistoryType webBrowserWebViewClient$HistoryType0, boolean z) {
        A.checkNotNullParameter(webBrowserWebViewClient$HistoryType0, "type");
        WebBrowserActivity webBrowserActivity0 = this.a;
        if(webBrowserWebViewClient$HistoryType0.isBACK()) {
            webBrowserActivity0.h().setBackButtonEnabled(z);
            return;
        }
        if(webBrowserWebViewClient$HistoryType0.isFORWARD()) {
            webBrowserActivity0.h().setForwardButtonEnabled(z);
        }
    }
}

