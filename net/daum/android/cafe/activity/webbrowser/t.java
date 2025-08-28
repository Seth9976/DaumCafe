package net.daum.android.cafe.activity.webbrowser;

import Td.c;
import Td.d;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import java.util.Locale;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.login.LoginFacade;

public final class t extends c {
    public static final int $stable = 0;
    public static final q Companion = null;
    public static final String SCHEME_DAUMAPPS = "daumapps";
    public static final String SCHEME_DAUMCAFE = "daumcafe";
    public static final String SCHEME_DAUMMAPS = "daummaps";
    public static final String SCHEME_INTENT = "intent";
    public static final String SCHEME_KAKAOPLUS = "kakaoplus";
    public static final String SCHEME_KAKAOSTORY = "kakaostory";
    public static final String SCHEME_KAKAOTALK = "kakaotalk";
    public static final String SCHEME_MARKET = "market";
    public static final String SCHEME_STORYLINK = "storylink";
    public static final String URL_PARAM_NEWWINDOW_INNER_BROWSER = "type=i";
    public static final String URL_PARAM_NEWWINDOW_NOT_OPEN_NEVER = "newwindow=n";
    public static final String URL_PARAM_NEWWINDOW_NOT_OPEN_TODAY = "newwindow=d";
    public static final String URL_PARAM_NEWWINDOW_OUTER_BROWSER = "type=o";
    public final r a;
    public s b;
    public String c;
    public String d;

    static {
        t.Companion = new q(null);
        t.$stable = 8;
    }

    public t(r r0) {
        A.checkNotNullParameter(r0, "urlHandler");
        super();
        this.a = r0;
    }

    @Override  // android.webkit.WebViewClient
    public void onPageFinished(WebView webView0, String s) {
        A.checkNotNullParameter(webView0, "view");
        A.checkNotNullParameter(s, "url");
        super.onPageFinished(webView0, s);
        s s1 = this.b;
        if(s1 != null) {
            boolean z = webView0.canGoBack();
            ((n)s1).onWebViewHistoryChange(WebBrowserWebViewClient.HistoryType.BACK, z);
        }
        s s2 = this.b;
        if(s2 != null) {
            boolean z1 = webView0.canGoForward();
            ((n)s2).onWebViewHistoryChange(WebBrowserWebViewClient.HistoryType.FORWARD, z1);
        }
        s s3 = this.b;
        if(s3 != null) {
            ((n)s3).onPageFinished(webView0);
        }
    }

    public final void setCancelUrl(String s) {
        this.d = s;
    }

    public final void setReturnUrl(String s) {
        this.c = s;
    }

    public final void setWebBrowserEventListener(s s0) {
        this.b = s0;
    }

    @Override  // Td.c
    public boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
        A.checkNotNullParameter(webView0, "view");
        A.checkNotNullParameter(webResourceRequest0, "request");
        Uri uri0 = webResourceRequest0.getUrl();
        A.checkNotNullExpressionValue(uri0, "getUrl(...)");
        String s = d.httpToHttps(uri0).toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        String s1 = s.toLowerCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
        return LoginFacade.INSTANCE.shouldOverrideUrlLoading(webView0, s) || (this.c != null && this.c.length() != 0 && A.areEqual(s1, this.c) && ((m)this.a).handleReturnUrl(s, webView0) || (this.d != null && this.d.length() != 0 && A.areEqual(s1, this.d) && ((m)this.a).handleCancelUrl(s, webView0) || ((m)this.a).handleScheme(s, webView0))) ? true : super.shouldOverrideUrlLoading(webView0, webResourceRequest0);
    }
}

