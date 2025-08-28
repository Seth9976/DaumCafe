package com.kakao.keditor.plugin.pluginspec.contentsearch.webview;

import P1.n;
import P1.r;
import U7.l;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri.Builder;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.compose.animation.j0;
import com.kakao.keditor.Keditor;
import com.kakao.keditor.plugin.R.color;
import com.kakao.keditor.plugin.pluginspec.contentsearch.ContentSearchPhase;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import u0.h;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 $2\u00020\u0001:\u0001$B\u001D\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000B\u001A\u00020\n2\u0006\u0010\t\u001A\u00020\b¢\u0006\u0004\b\u000B\u0010\fJ\u001D\u0010\u0010\u001A\u00020\n2\u0006\u0010\u000E\u001A\u00020\r2\u0006\u0010\u000F\u001A\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0013\u001A\u00020\u00128\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R0\u0010\u001B\u001A\u0010\u0012\u0004\u0012\u00020\u001A\u0012\u0004\u0012\u00020\n\u0018\u00010\u00198\u0006@\u0006X\u0086\u000E¢\u0006\u0012\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u001D\u0010\u001E\"\u0004\b\u001F\u0010 R\u0014\u0010\"\u001A\u00020!8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#¨\u0006%"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebView;", "Landroid/webkit/WebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebViewJavascriptInterface$OnActionListener;", "onActionListener", "Lkotlin/L;", "initOnActionListener", "(Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebViewJavascriptInterface$OnActionListener;)V", "", "serviceType", "contentType", "loadUrlWith", "(Ljava/lang/String;Ljava/lang/String;)V", "Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchPhase;", "phase", "Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchPhase;", "getPhase", "()Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchPhase;", "setPhase", "(Lcom/kakao/keditor/plugin/pluginspec/contentsearch/ContentSearchPhase;)V", "Lkotlin/Function1;", "", "onLoadingListener", "LU7/l;", "getOnLoadingListener", "()LU7/l;", "setOnLoadingListener", "(LU7/l;)V", "Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebViewJavascriptInterface;", "javascriptInterface", "Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebViewJavascriptInterface;", "Companion", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class ContentSearchWebView extends WebView {
    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000E\u0010\u0003\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0005\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0006\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\u0007\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000E\u0010\b\u001A\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u0016\u0010\t\u001A\n \n*\u0004\u0018\u00010\u00040\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000B"}, d2 = {"Lcom/kakao/keditor/plugin/pluginspec/contentsearch/webview/ContentSearchWebView$Companion;", "", "()V", "INTERFACE_NAME", "", "QUERY_PARAM_CONTENT_TYPE", "QUERY_PARAM_DARK_COLOR10", "QUERY_PARAM_SERVICE_TYPE", "SCHEME", "TAG", "kotlin.jvm.PlatformType", "commonplugins_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
    public static final class Companion {
        private Companion() {
            super();
        }

        public Companion(s s0) {
            this();
        }
    }

    public static final Companion Companion = null;
    private static final String INTERFACE_NAME = "AndroidJavascriptInterfaces";
    private static final String QUERY_PARAM_CONTENT_TYPE = "content_type";
    private static final String QUERY_PARAM_DARK_COLOR10 = "dark_color10";
    private static final String QUERY_PARAM_SERVICE_TYPE = "service_type";
    private static final String SCHEME = "https";
    private static final String TAG;
    private final ContentSearchWebViewJavascriptInterface javascriptInterface;
    private l onLoadingListener;
    private ContentSearchPhase phase;

    static {
        ContentSearchWebView.Companion = new Companion(null);
        ContentSearchWebView.TAG = "ContentSearchWebView";
    }

    public ContentSearchWebView(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 2, null);
    }

    public ContentSearchWebView(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0);
        this.phase = ContentSearchPhase.PRODUCTION;
        ContentSearchWebViewJavascriptInterface contentSearchWebViewJavascriptInterface0 = new ContentSearchWebViewJavascriptInterface();
        this.javascriptInterface = contentSearchWebViewJavascriptInterface0;
        this.setBackgroundColor(h.getColor(context0, color.ke_color_primary_background));
        if(Build.VERSION.SDK_INT >= 29 && r.isFeatureSupported("ALGORITHMIC_DARKENING")) {
            n.setAlgorithmicDarkeningAllowed(this.getSettings(), true);
        }
        WebSettings webSettings0 = this.getSettings();
        webSettings0.setTextZoom(100);
        webSettings0.setJavaScriptEnabled(true);
        webSettings0.setDomStorageEnabled(true);
        webSettings0.setMixedContentMode(0);
        webSettings0.setUserAgentString(webSettings0.getUserAgentString() + "; aKeditor/" + Keditor.INSTANCE.version());
        this.setWebViewClient(new WebViewClient() {
            {
                ContentSearchWebView.this = contentSearchWebView0;
                super();
            }

            @Override  // android.webkit.WebViewClient
            public void onPageFinished(WebView webView0, String s) {
                l l0 = ContentSearchWebView.this.getOnLoadingListener();
                if(l0 != null) {
                    l0.invoke(Boolean.FALSE);
                }
            }

            @Override  // android.webkit.WebViewClient
            public void onPageStarted(WebView webView0, String s, Bitmap bitmap0) {
                l l0 = ContentSearchWebView.this.getOnLoadingListener();
                if(l0 != null) {
                    l0.invoke(Boolean.TRUE);
                }
            }
        });
        this.addJavascriptInterface(contentSearchWebViewJavascriptInterface0, "AndroidJavascriptInterfaces");
        WebView.setWebContentsDebuggingEnabled(Keditor.INSTANCE.isDebugMode());
    }

    public ContentSearchWebView(Context context0, AttributeSet attributeSet0, int v, s s0) {
        if((v & 2) != 0) {
            attributeSet0 = null;
        }
        this(context0, attributeSet0);
    }

    public final l getOnLoadingListener() {
        return this.onLoadingListener;
    }

    public final ContentSearchPhase getPhase() {
        return this.phase;
    }

    public final void initOnActionListener(OnActionListener contentSearchWebViewJavascriptInterface$OnActionListener0) {
        A.checkNotNullParameter(contentSearchWebViewJavascriptInterface$OnActionListener0, "onActionListener");
        this.javascriptInterface.setOnActionListener(contentSearchWebViewJavascriptInterface$OnActionListener0);
    }

    public final void loadUrlWith(String s, String s1) {
        A.checkNotNullParameter(s, "serviceType");
        A.checkNotNullParameter(s1, "contentType");
        int v = h.getColor(this.getContext(), color.ke_content_search_dark_color10);
        Uri.Builder uri$Builder0 = new Uri.Builder().scheme("https").authority(this.phase.getHost()).appendQueryParameter("dark_color10", j0.n(1, "#%06X", "format(...)", new Object[]{((int)(v & 0xFFFFFF))}));
        if(s.length() > 0) {
            uri$Builder0.appendQueryParameter("service_type", s);
        }
        if(s1.length() > 0) {
            uri$Builder0.appendQueryParameter("content_type", s1);
        }
        this.loadUrl(uri$Builder0.build().toString());
    }

    public final void setOnLoadingListener(l l0) {
        this.onLoadingListener = l0;
    }

    public final void setPhase(ContentSearchPhase contentSearchPhase0) {
        A.checkNotNullParameter(contentSearchPhase0, "<set-?>");
        this.phase = contentSearchPhase0;
    }
}

