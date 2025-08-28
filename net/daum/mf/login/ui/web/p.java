package net.daum.mf.login.ui.web;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build.VERSION;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.core.util.h;
import java.net.URISyntaxException;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.r;
import net.daum.mf.login.util.b;
import net.daum.mf.login.util.g;

public class p extends WebViewClient {
    public p() {
        super();
    }

    public static boolean a(WebView webView0, String s) {
        Object object0;
        Intent intent0;
        Context context0 = webView0.getContext();
        A.checkNotNullExpressionValue(context0, "getContext(...)");
        Activity activity0 = b.INSTANCE.findActivity(context0);
        if(activity0 == null) {
            return false;
        }
        if(activity0.isFinishing() || activity0.isDestroyed() || Pattern.compile("(?i)((?:http|https|file):\\/\\/|(?:inline|data|about|content|javascript):)(.*)").matcher(s).matches()) {
            return false;
        }
        try {
            intent0 = Intent.parseUri(s, 1);
            A.checkNotNull(intent0);
        }
        catch(URISyntaxException unused_ex) {
            return false;
        }
        if(Build.VERSION.SDK_INT >= 30) {
            try {
                intent0.addCategory("android.intent.category.BROWSABLE");
                intent0.setComponent(null);
                Intent intent1 = intent0.getSelector();
                if(intent1 != null) {
                    intent1.addCategory("android.intent.category.BROWSABLE");
                    intent1.setComponent(null);
                }
                intent0.addFlags(0x10000000);
                return activity0.startActivityIfNeeded(intent0, -1);
            }
            catch(ActivityNotFoundException unused_ex) {
                String s1 = intent0.getStringExtra("browser_fallback_url");
                if(s1 != null && s1.length() != 0 && h.WEB_URL.matcher(s1).matches()) {
                    webView0.loadUrl(s1);
                    return true;
                }
                String s2 = intent0.getPackage();
                return s2 != null && g.INSTANCE.startMarketAsOverlay(activity0, s2);
            }
        }
        if(activity0.getPackageManager().resolveActivity(intent0, 0) == null) {
            String s3 = intent0.getStringExtra("browser_fallback_url");
            if(s3 != null && s3.length() != 0 && h.WEB_URL.matcher(s3).matches()) {
                webView0.loadUrl(s3);
                return true;
            }
            String s4 = intent0.getPackage();
            if(s4 != null && g.INSTANCE.startMarketAsOverlay(activity0, s4)) {
                return true;
            }
        }
        intent0.addCategory("android.intent.category.BROWSABLE");
        intent0.setComponent(null);
        Intent intent2 = intent0.getSelector();
        if(intent2 != null) {
            intent2.addCategory("android.intent.category.BROWSABLE");
            intent2.setComponent(null);
        }
        intent0.addFlags(0x10000000);
        try {
            object0 = Result.constructor-impl(Boolean.valueOf(activity0.startActivityIfNeeded(intent0, -1)));
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object0)) {
            object0 = Boolean.FALSE;
        }
        return ((Boolean)object0).booleanValue();
    }

    @Override  // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView0, WebResourceRequest webResourceRequest0) {
        if(webView0 == null) {
            return super.shouldOverrideUrlLoading(null, webResourceRequest0);
        }
        if(webResourceRequest0 == null) {
            return super.shouldOverrideUrlLoading(webView0, null);
        }
        Uri uri0 = webResourceRequest0.getUrl();
        if(uri0 != null) {
            String s = uri0.toString();
            return s == null ? super.shouldOverrideUrlLoading(webView0, webResourceRequest0) : p.a(webView0, s) || super.shouldOverrideUrlLoading(webView0, webResourceRequest0);
        }
        return super.shouldOverrideUrlLoading(webView0, webResourceRequest0);
    }

    @Override  // android.webkit.WebViewClient
    @f
    public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
        if(webView0 == null) {
            return super.shouldOverrideUrlLoading(null, s);
        }
        return s == null ? super.shouldOverrideUrlLoading(webView0, null) : p.a(webView0, s) || super.shouldOverrideUrlLoading(webView0, s);
    }
}

