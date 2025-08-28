package net.daum.android.cafe.activity.cafe;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;

public final class a0 extends WebViewClient {
    public final FandomRankActivity a;

    public a0(FandomRankActivity fandomRankActivity0) {
        this.a = fandomRankActivity0;
        super();
    }

    @Override  // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
        Uri uri0 = webResourceRequest0.getUrl();
        if("daumcafe".equals(uri0.getScheme())) {
            boolean z = "cafehome".equals(uri0.getHost());
            FandomRankActivity fandomRankActivity0 = this.a;
            if(z) {
                CafeActivity.intent(fandomRankActivity0).grpCode(uri0.getQueryParameter("grpcode")).start();
                return true;
            }
            if("article".equals(uri0.getHost())) {
                CafeActivity.intent(fandomRankActivity0).startFragment(CafeFragmentType.ARTICLE_FROM_SCHEME).grpCode(uri0.getQueryParameter("grpcode")).fldId(uri0.getQueryParameter("fldid")).dataId(uri0.getQueryParameter("dataid")).start();
                return true;
            }
        }
        return super.shouldOverrideUrlLoading(webView0, webResourceRequest0);
    }
}

