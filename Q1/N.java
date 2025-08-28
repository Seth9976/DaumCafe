package Q1;

import P1.k;
import P1.l;
import P1.o;
import android.net.Uri;
import android.os.Handler;
import android.webkit.WebMessage;
import android.webkit.WebMessagePort;
import android.webkit.WebResourceError;
import android.webkit.WebSettings;
import android.webkit.WebView;

public abstract class n {
    public static void close(WebMessagePort webMessagePort0) {
        webMessagePort0.close();
    }

    public static WebMessage createWebMessage(k k0) {
        return new WebMessage(k0.getData(), M.compatToPorts(k0.getPorts()));
    }

    public static WebMessagePort[] createWebMessageChannel(WebView webView0) {
        return webView0.createWebMessageChannel();
    }

    public static k createWebMessageCompat(WebMessage webMessage0) {
        return new k(webMessage0.getData(), M.portsToCompat(webMessage0.getPorts()));
    }

    public static CharSequence getDescription(WebResourceError webResourceError0) {
        return webResourceError0.getDescription();
    }

    public static int getErrorCode(WebResourceError webResourceError0) {
        return webResourceError0.getErrorCode();
    }

    public static boolean getOffscreenPreRaster(WebSettings webSettings0) {
        return webSettings0.getOffscreenPreRaster();
    }

    public static void postMessage(WebMessagePort webMessagePort0, WebMessage webMessage0) {
        webMessagePort0.postMessage(webMessage0);
    }

    public static void postVisualStateCallback(WebView webView0, long v, o o0) {
        webView0.postVisualStateCallback(v, new m());  // 初始化器: Landroid/webkit/WebView$VisualStateCallback;-><init>()V
    }

    public static void postWebMessage(WebView webView0, WebMessage webMessage0, Uri uri0) {
        webView0.postWebMessage(webMessage0, uri0);
    }

    public static void setOffscreenPreRaster(WebSettings webSettings0, boolean z) {
        webSettings0.setOffscreenPreRaster(z);
    }

    public static void setWebMessageCallback(WebMessagePort webMessagePort0, l l0) {
        webMessagePort0.setWebMessageCallback(new Q1.k(l0));
    }

    public static void setWebMessageCallback(WebMessagePort webMessagePort0, l l0, Handler handler0) {
        webMessagePort0.setWebMessageCallback(new Q1.l(l0), handler0);
    }
}

