package net.daum.android.cafe.activity.webbrowser;

import android.net.Uri;
import android.webkit.WebView;
import java.util.Locale;
import kotlin.jvm.internal.A;
import kotlin.text.N;
import kotlin.text.T;
import net.daum.android.cafe.util.F;
import yc.f;

public final class m implements r {
    public final WebBrowserActivity a;

    public m(WebBrowserActivity webBrowserActivity0) {
        super();
        this.a = webBrowserActivity0;
    }

    @Override  // net.daum.android.cafe.activity.webbrowser.r
    public boolean handleCancelUrl(String s, WebView webView0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(webView0, "view");
        this.a.finish();
        return true;
    }

    @Override  // net.daum.android.cafe.activity.webbrowser.r
    public boolean handleReturnUrl(String s, WebView webView0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(webView0, "view");
        this.a.setResult(-1);
        this.a.finish();
        return true;
    }

    @Override  // net.daum.android.cafe.activity.webbrowser.r
    public boolean handleScheme(String s, WebView webView0) {
        A.checkNotNullParameter(s, "url");
        A.checkNotNullParameter(webView0, "view");
        String s1 = s.toLowerCase(Locale.ROOT);
        A.checkNotNullExpressionValue(s1, "toLowerCase(...)");
        Uri uri0 = Uri.parse(s).normalizeScheme();
        boolean z = N.startsWith$default(s1, "https://cs.daum.net/redbell", false, 2, null);
        WebBrowserActivity webBrowserActivity0 = this.a;
        if(z) {
            F.openUrl(webBrowserActivity0, s);
            return true;
        }
        String s2 = uri0.getScheme();
        if(s2 != null) {
            switch(s2) {
                case "daumapps": {
                    F.openUrlOrMarket(webBrowserActivity0, s, "net.daum.android.daum");
                    return true;
                }
                case "daumcafe": {
                    f.getCafeScheme(uri0).goAppHomeWithScheme(webBrowserActivity0);
                    return true;
                }
                case "daummaps": {
                    F.openUrlOrMarket(webBrowserActivity0, s, "net.daum.android.map");
                    return true;
                }
                case "http": 
                case "https": {
                    break;
                }
                case "intent": {
                    F.openIntentUrl(webBrowserActivity0, s);
                    return true;
                }
                case "kakaoplus": 
                case "kakaotalk": {
                    F.openUrlOrMarket(webBrowserActivity0, s, "com.kakao.talk");
                    return true;
                }
                case "kakaostory": 
                case "storylink": {
                    F.openUrlOrMarket(webBrowserActivity0, s, "com.kakao.story");
                    return true;
                }
                default: {
                    F.openUrl(webBrowserActivity0, s);
                    return true;
                }
            }
        }
        if(T.contains$default(s1, "newwindow=n", false, 2, null)) {
            WebBrowserActivity.Companion.intent(webBrowserActivity0).url(s).type(WebBrowserType.NotOpenForever).start();
            return true;
        }
        if(T.contains$default(s1, "newwindow=d", false, 2, null)) {
            WebBrowserActivity.Companion.intent(webBrowserActivity0).url(s).type(WebBrowserType.NotOpenToday).start();
            return true;
        }
        if(T.contains$default(s1, "type=i", false, 2, null)) {
            WebBrowserActivity.Companion.intent(webBrowserActivity0).url(s).type(WebBrowserType.Default).start();
            return true;
        }
        if(T.contains$default(s1, "type=o", false, 2, null)) {
            F.openUrl(webBrowserActivity0, s);
            return true;
        }
        return false;
    }
}

