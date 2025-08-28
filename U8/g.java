package U8;

import Td.d;
import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.jvm.internal.A;

public final class g extends WebViewClient {
    public final j a;

    public g(j j0) {
        this.a = j0;
        super();
    }

    @Override  // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
        A.checkNotNullParameter(webView0, "view");
        A.checkNotNullParameter(webResourceRequest0, "request");
        Uri uri0 = webResourceRequest0.getUrl();
        A.checkNotNullExpressionValue(uri0, "getUrl(...)");
        String s = d.httpToHttps(uri0).toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        j.access$doUrlAction(this.a, s);
        return true;
    }
}

