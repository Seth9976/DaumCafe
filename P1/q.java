package P1;

import Q1.I;
import Q1.M;
import Q1.S;
import Q1.V;
import Q1.W;
import Q1.c0;
import Q1.e0;
import Q1.h;
import Q1.n;
import Q1.t;
import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.net.Uri;
import android.webkit.ValueCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.webkit.WebViewRenderProcess;
import android.webkit.WebViewRenderProcessClient;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

public abstract class q {
    public static final Uri a;
    public static final Uri b;

    static {
        q.a = Uri.parse("*");
        q.b = Uri.parse("");
    }

    public static W a(WebView webView0) {
        return new W(V.getFactory().createWebView(webView0));
    }

    public static c addDocumentStartJavaScript(WebView webView0, String s, Set set0) {
        if(!S.DOCUMENT_START_SCRIPT.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return q.a(webView0).addDocumentStartJavaScript(s, ((String[])set0.toArray(new String[0])));
    }

    public static void addWebMessageListener(WebView webView0, String s, Set set0, p p0) {
        if(!S.WEB_MESSAGE_LISTENER.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        q.a(webView0).addWebMessageListener(s, ((String[])set0.toArray(new String[0])), p0);
    }

    public static m[] createWebMessageChannel(WebView webView0) {
        return M.portsToCompat(n.createWebMessageChannel(webView0));
    }

    public static PackageInfo getCurrentLoadedWebViewPackage() {
        return Q1.p.getCurrentWebViewPackage();
    }

    public static PackageInfo getCurrentWebViewPackage(Context context0) {
        String s;
        PackageInfo packageInfo0 = q.getCurrentLoadedWebViewPackage();
        if(packageInfo0 != null) {
            return packageInfo0;
        }
        try {
            s = (String)Class.forName("android.webkit.WebViewUpdateService").getMethod("getCurrentWebViewPackageName", null).invoke(null, null);
            if(s != null) {
                goto label_5;
            }
        }
        catch(ClassNotFoundException | IllegalAccessException | InvocationTargetException | NoSuchMethodException unused_ex) {
        }
        return null;
    label_5:
        PackageManager packageManager0 = context0.getPackageManager();
        try {
            return packageManager0.getPackageInfo(s, 0);
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
            return null;
        }
    }

    public static b getProfile(WebView webView0) {
        if(!S.MULTI_PROFILE.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return q.a(webView0).getProfile();
    }

    public static Uri getSafeBrowsingPrivacyPolicyUrl() {
        return Q1.q.getSafeBrowsingPrivacyPolicyUrl();
    }

    public static String getVariationsHeader() {
        if(!S.GET_VARIATIONS_HEADER.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return V.getFactory().getStatics().getVariationsHeader();
    }

    public static WebChromeClient getWebChromeClient(WebView webView0) {
        return Q1.p.getWebChromeClient(webView0);
    }

    public static WebViewClient getWebViewClient(WebView webView0) {
        return Q1.p.getWebViewClient(webView0);
    }

    public static u getWebViewRenderProcess(WebView webView0) {
        h h0 = S.GET_WEB_VIEW_RENDERER;
        if(h0.isSupportedByFramework()) {
            WebViewRenderProcess webViewRenderProcess0 = t.getWebViewRenderProcess(webView0);
            return webViewRenderProcess0 != null ? e0.forFrameworkObject(webViewRenderProcess0) : null;
        }
        if(!h0.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return q.a(webView0).getWebViewRenderProcess();
    }

    public static v getWebViewRenderProcessClient(WebView webView0) {
        h h0 = S.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE;
        if(h0.isSupportedByFramework()) {
            WebViewRenderProcessClient webViewRenderProcessClient0 = t.getWebViewRenderProcessClient(webView0);
            return webViewRenderProcessClient0 == null || !(webViewRenderProcessClient0 instanceof c0) ? null : ((c0)webViewRenderProcessClient0).getFrameworkRenderProcessClient();
        }
        if(!h0.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return q.a(webView0).getWebViewRenderProcessClient();
    }

    public static boolean isMultiProcessEnabled() {
        if(!S.MULTI_PROCESS.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        return V.getFactory().getStatics().isMultiProcessEnabled();
    }

    public static void postVisualStateCallback(WebView webView0, long v, o o0) {
        n.postVisualStateCallback(webView0, v, o0);
    }

    public static void postWebMessage(WebView webView0, k k0, Uri uri0) {
        if(q.a.equals(uri0)) {
            uri0 = q.b;
        }
        Q1.b b0 = S.POST_WEB_MESSAGE;
        if(k0.getType() == 0) {
            n.postWebMessage(webView0, M.compatToFrameworkMessage(k0), uri0);
            return;
        }
        if(!b0.isSupportedByWebView() || !I.isMessagePayloadTypeSupportedByWebView(k0.getType())) {
            throw S.getUnsupportedOperationException();
        }
        q.a(webView0).postWebMessage(k0, uri0);
    }

    public static void removeWebMessageListener(WebView webView0, String s) {
        if(!S.WEB_MESSAGE_LISTENER.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        q.a(webView0).removeWebMessageListener(s);
    }

    public static void setProfile(WebView webView0, String s) {
        if(!S.MULTI_PROFILE.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        q.a(webView0).setProfileWithName(s);
    }

    public static void setSafeBrowsingAllowlist(Set set0, ValueCallback valueCallback0) {
        if(S.SAFE_BROWSING_ALLOWLIST_PREFERRED_TO_PREFERRED.isSupportedByWebView()) {
            V.getFactory().getStatics().setSafeBrowsingAllowlist(set0, valueCallback0);
            return;
        }
        Q1.q.setSafeBrowsingWhitelist(new ArrayList(set0), valueCallback0);
    }

    @Deprecated
    public static void setSafeBrowsingWhitelist(List list0, ValueCallback valueCallback0) {
        q.setSafeBrowsingAllowlist(new HashSet(list0), valueCallback0);
    }

    public static void setWebViewRenderProcessClient(WebView webView0, v v0) {
        h h0 = S.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE;
        if(h0.isSupportedByFramework()) {
            t.setWebViewRenderProcessClient(webView0, v0);
            return;
        }
        if(!h0.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        q.a(webView0).setWebViewRenderProcessClient(null, v0);
    }

    @SuppressLint({"LambdaLast"})
    public static void setWebViewRenderProcessClient(WebView webView0, Executor executor0, v v0) {
        h h0 = S.WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE;
        if(h0.isSupportedByFramework()) {
            t.setWebViewRenderProcessClient(webView0, executor0, v0);
            return;
        }
        if(!h0.isSupportedByWebView()) {
            throw S.getUnsupportedOperationException();
        }
        q.a(webView0).setWebViewRenderProcessClient(executor0, v0);
    }

    public static void startSafeBrowsing(Context context0, ValueCallback valueCallback0) {
        Q1.q.startSafeBrowsing(context0, valueCallback0);
    }
}

