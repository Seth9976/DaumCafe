package com.kakao.adfit.common.inappbrowser.widget;

import Bb.h;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebChromeClient.CustomViewCallback;
import android.webkit.WebChromeClient;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.Toast;
import androidx.compose.animation.j0;
import com.kakao.adfit.ads.R.dimen;
import com.kakao.adfit.ads.R.id;
import com.kakao.adfit.ads.R.layout;
import com.kakao.adfit.ads.R.string;
import com.kakao.adfit.n.b0;
import com.kakao.adfit.n.c;
import com.kakao.adfit.n.f;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.text.N;

@Metadata(d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u00002\u00020\u0001:\u0001\u0015B\'\b\u0007\u0012\u0006\u0010\u0003\u001A\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001A\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001A\u00020\u0006\u00A2\u0006\u0004\b\b\u0010\tJ\r\u0010\u000B\u001A\u00020\n\u00A2\u0006\u0004\b\u000B\u0010\fJ\r\u0010\r\u001A\u00020\n\u00A2\u0006\u0004\b\r\u0010\fJ\r\u0010\u000E\u001A\u00020\n\u00A2\u0006\u0004\b\u000E\u0010\fJ\r\u0010\u000F\u001A\u00020\n\u00A2\u0006\u0004\b\u000F\u0010\fJ\r\u0010\u0010\u001A\u00020\n\u00A2\u0006\u0004\b\u0010\u0010\fJ\r\u0010\u0011\u001A\u00020\n\u00A2\u0006\u0004\b\u0011\u0010\fJ\r\u0010\u0012\u001A\u00020\n\u00A2\u0006\u0004\b\u0012\u0010\fJ\r\u0010\u0013\u001A\u00020\n\u00A2\u0006\u0004\b\u0013\u0010\fJ\r\u0010\u0015\u001A\u00020\u0014\u00A2\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0010\u001A\u00020\n2\b\u0010\u0018\u001A\u0004\u0018\u00010\u0017\u00A2\u0006\u0004\b\u0010\u0010\u0019J\r\u0010\u001A\u001A\u00020\n\u00A2\u0006\u0004\b\u001A\u0010\fJ\u0017\u0010\u000F\u001A\u00020\n2\u0006\u0010\u001C\u001A\u00020\u001BH\u0002\u00A2\u0006\u0004\b\u000F\u0010\u001DJ\u0017\u0010\u000F\u001A\u00020\u00142\u0006\u0010\u0018\u001A\u00020\u0017H\u0002\u00A2\u0006\u0004\b\u000F\u0010\u001EJ\u0017\u0010\u001A\u001A\u00020\u00142\u0006\u0010\u0018\u001A\u00020\u0017H\u0002\u00A2\u0006\u0004\b\u001A\u0010\u001EJ\u0017\u0010\u0015\u001A\u00020\u00142\u0006\u0010 \u001A\u00020\u001FH\u0002\u00A2\u0006\u0004\b\u0015\u0010!J\u0019\u0010\u000F\u001A\u0004\u0018\u00010\u00172\u0006\u0010 \u001A\u00020\u001FH\u0002\u00A2\u0006\u0004\b\u000F\u0010\"J\u0019\u0010\u001A\u001A\u0004\u0018\u00010\u00172\u0006\u0010 \u001A\u00020\u001FH\u0002\u00A2\u0006\u0004\b\u001A\u0010\"J\u0019\u0010\u0010\u001A\u0004\u0018\u00010\u00172\u0006\u0010 \u001A\u00020\u001FH\u0002\u00A2\u0006\u0004\b\u0010\u0010\"R\u0014\u0010\u001C\u001A\u00020#8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u000F\u0010$R\u0014\u0010\'\u001A\u00020%8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u001A\u0010&R\u0014\u0010*\u001A\u00020(8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0010\u0010)R\u0014\u0010-\u001A\u00020+8\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0015\u0010,R\u0014\u0010/\u001A\u00020\u00018\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u000E\u0010.R\u0018\u00102\u001A\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\r\u00101R\u0016\u00104\u001A\u00020\u00148\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u000B\u00103R\u0016\u00105\u001A\u00020\u00148\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0013\u00103R\u0016\u00106\u001A\u00020\u00148\u0002@\u0002X\u0082\u000E\u00A2\u0006\u0006\n\u0004\b\u0011\u00103R\u001C\u0010:\u001A\n 8*\u0004\u0018\u000107078\u0002X\u0082\u0004\u00A2\u0006\u0006\n\u0004\b\u0012\u00109R$\u0010B\u001A\u0004\u0018\u00010;8\u0006@\u0006X\u0086\u000E\u00A2\u0006\u0012\n\u0004\b<\u0010=\u001A\u0004\b>\u0010?\"\u0004\b@\u0010A\u00A8\u0006C"}, d2 = {"Lcom/kakao/adfit/common/inappbrowser/widget/IABLayout;", "Landroid/widget/FrameLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "Lkotlin/L;", "g", "()V", "f", "e", "a", "c", "i", "j", "h", "", "d", "()Z", "", "url", "(Ljava/lang/String;)V", "b", "Landroid/webkit/WebView;", "webView", "(Landroid/webkit/WebView;)V", "(Ljava/lang/String;)Z", "Landroid/content/Intent;", "intent", "(Landroid/content/Intent;)Z", "(Landroid/content/Intent;)Ljava/lang/String;", "Lcom/kakao/adfit/common/inappbrowser/widget/IABWebView;", "Lcom/kakao/adfit/common/inappbrowser/widget/IABWebView;", "Lcom/kakao/adfit/common/inappbrowser/widget/IABNavigationBar;", "Lcom/kakao/adfit/common/inappbrowser/widget/IABNavigationBar;", "webNavi", "Landroid/widget/ProgressBar;", "Landroid/widget/ProgressBar;", "loadingBar", "Landroid/view/View;", "Landroid/view/View;", "errorView", "Landroid/widget/FrameLayout;", "fullScreenView", "Landroid/webkit/WebChromeClient;", "Landroid/webkit/WebChromeClient;", "webChromeClient", "Z", "isErrorState", "isFullScreenViewEnabled", "clearHistoryFlag", "Ljava/util/regex/Pattern;", "kotlin.jvm.PlatformType", "Ljava/util/regex/Pattern;", "webUrlSchemePattern", "Lcom/kakao/adfit/common/inappbrowser/widget/IABLayout$d;", "k", "Lcom/kakao/adfit/common/inappbrowser/widget/IABLayout$d;", "getOnEventListener", "()Lcom/kakao/adfit/common/inappbrowser/widget/IABLayout$d;", "setOnEventListener", "(Lcom/kakao/adfit/common/inappbrowser/widget/IABLayout$d;)V", "onEventListener", "library_kakaoRelease"}, k = 1, mv = {1, 7, 1})
public final class IABLayout extends FrameLayout {
    public interface d {
        void a();

        void b();

        void c();
    }

    private final IABWebView a;
    private final IABNavigationBar b;
    private final ProgressBar c;
    private final View d;
    private final FrameLayout e;
    private WebChromeClient f;
    private boolean g;
    private boolean h;
    private boolean i;
    private final Pattern j;
    private d k;

    public IABLayout(Context context0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, null, 0, 6, null);
    }

    public IABLayout(Context context0, AttributeSet attributeSet0) {
        A.checkNotNullParameter(context0, "context");
        this(context0, attributeSet0, 0, 4, null);
    }

    public IABLayout(Context context0, AttributeSet attributeSet0, int v) {
        public static final class a implements com.kakao.adfit.common.inappbrowser.widget.IABNavigationBar.a {
            final IABLayout a;

            public a(IABLayout iABLayout0) {
                this.a = iABLayout0;
                super();
            }

            @Override  // com.kakao.adfit.common.inappbrowser.widget.IABNavigationBar$a
            public void a() {
                this.a.h();
            }

            @Override  // com.kakao.adfit.common.inappbrowser.widget.IABNavigationBar$a
            public void b() {
                if(IABLayout.f(this.a).canGoForward()) {
                    IABLayout.f(this.a).goForward();
                }
            }

            @Override  // com.kakao.adfit.common.inappbrowser.widget.IABNavigationBar$a
            public void c() {
                this.a.c();
            }

            @Override  // com.kakao.adfit.common.inappbrowser.widget.IABNavigationBar$a
            public void d() {
                if(IABLayout.f(this.a).canGoBack()) {
                    IABLayout.f(this.a).goBack();
                }
            }

            @Override  // com.kakao.adfit.common.inappbrowser.widget.IABNavigationBar$a
            public void e() {
                this.a.i();
            }

            @Override  // com.kakao.adfit.common.inappbrowser.widget.IABNavigationBar$a
            public void f() {
                this.a.j();
            }

            @Override  // com.kakao.adfit.common.inappbrowser.widget.IABNavigationBar$a
            public void g() {
                this.a.b();
            }
        }


        public static final class b extends WebViewClient {
            final Context a;
            final IABLayout b;

            public b(Context context0, IABLayout iABLayout0) {
                this.a = context0;
                this.b = iABLayout0;
                super();
            }

            @Override  // android.webkit.WebViewClient
            public void onPageFinished(WebView webView0, String s) {
                public static final class com.kakao.adfit.common.inappbrowser.widget.IABLayout.b.a implements Runnable {
                    final WeakReference a;
                    final IABNavigationBar b;

                    public com.kakao.adfit.common.inappbrowser.widget.IABLayout.b.a(WeakReference weakReference0, IABNavigationBar iABNavigationBar0) {
                        this.a = weakReference0;
                        this.b = iABNavigationBar0;
                        super();
                    }

                    @Override
                    public final void run() {
                        WebView webView0 = (WebView)this.a.get();
                        if(webView0 != null && webView0.isAttachedToWindow()) {
                            this.b.a(webView0);
                        }
                    }
                }

                A.checkNotNullParameter(webView0, "view");
                A.checkNotNullParameter(s, "url");
                f.d(("IABLayout#onPageFinished(): url = " + s));
                if(IABLayout.a(this.b)) {
                    if(!N.equals("about:blank", s, true)) {
                        IABLayout.a(this.b, false);
                    }
                    try {
                        webView0.clearHistory();
                    }
                    catch(Throwable unused_ex) {
                    }
                }
                super.onPageFinished(webView0, s);
                if(IABLayout.g(this.b)) {
                    IABNavigationBar iABNavigationBar0 = IABLayout.e(this.b);
                    iABNavigationBar0.postDelayed(new com.kakao.adfit.common.inappbrowser.widget.IABLayout.b.a(new WeakReference(webView0), iABNavigationBar0), 300L);
                }
                else {
                    String s1 = webView0.getTitle();
                    if(s1 != null) {
                        IABLayout.e(this.b).c(s1);
                    }
                    IABLayout.e(this.b).a(webView0);
                    IABLayout.f(this.b).setVisibility(0);
                    IABLayout.b(this.b).setVisibility(8);
                }
                IABLayout.d(this.b).setVisibility(8);
                c.a.a();
            }

            @Override  // android.webkit.WebViewClient
            public void onPageStarted(WebView webView0, String s, Bitmap bitmap0) {
                A.checkNotNullParameter(webView0, "view");
                A.checkNotNullParameter(s, "url");
                f.d(("IABLayout#onPageStarted(): url = " + s));
                super.onPageStarted(webView0, s, bitmap0);
                if(IABLayout.g(this.b)) {
                    IABLayout.b(this.b, false);
                    IABLayout.f(this.b).setVisibility(0);
                    IABLayout.b(this.b).setVisibility(8);
                }
                String s1 = this.a.getString(string.adfit_iab_label_for_request_web);
                A.checkNotNullExpressionValue(s1, "context.getString(R.stri…ab_label_for_request_web)");
                IABLayout.e(this.b).c(s1);
                IABLayout.e(this.b).b(s);
                IABLayout.e(this.b).a(webView0);
                IABLayout.d(this.b).setProgress(0);
                IABLayout.d(this.b).setVisibility(0);
            }

            @Override  // android.webkit.WebViewClient
            public void onReceivedError(WebView webView0, int v, String s, String s1) {
                A.checkNotNullParameter(webView0, "view");
                A.checkNotNullParameter(s, "description");
                A.checkNotNullParameter(s1, "failingUrl");
                StringBuilder stringBuilder0 = new StringBuilder("IABLayout#onReceivedError(): error = [");
                j0.y(v, "] ", s, ", url = ", stringBuilder0);
                stringBuilder0.append(s1);
                f.a(stringBuilder0.toString());
                super.onReceivedError(webView0, v, s, s1);
                IABLayout.b(this.b, true);
                String s2 = this.b.getResources().getString(string.adfit_iab_label_error_message);
                A.checkNotNullExpressionValue(s2, "resources.getString(R.st…_iab_label_error_message)");
                IABLayout.e(this.b).c(s2);
                IABLayout.e(this.b).b();
                IABLayout.f(this.b).setVisibility(8);
                IABLayout.b(this.b).setVisibility(0);
                IABLayout.d(this.b).setVisibility(8);
                b0.a.a(this.a, v, s, s1);
            }

            @Override  // android.webkit.WebViewClient
            public boolean onRenderProcessGone(WebView webView0, RenderProcessGoneDetail renderProcessGoneDetail0) {
                A.checkNotNullParameter(webView0, "view");
                A.checkNotNullParameter(renderProcessGoneDetail0, "detail");
                f.a("IABLayout#onRenderProcessGone()");
                this.b.b();
                return true;
            }

            @Override  // android.webkit.WebViewClient
            public boolean shouldOverrideUrlLoading(WebView webView0, String s) {
                A.checkNotNullParameter(webView0, "webView");
                A.checkNotNullParameter(s, "url");
                f.d(("IABLayout#shouldOverrideUrlLoading(): url = " + s));
                if(b0.a.c(this.a, s)) {
                    return true;
                }
                if(!IABLayout.a(this.b, s)) {
                    IABLayout.b(this.b, s);
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView0, s);
            }
        }


        public static final class com.kakao.adfit.common.inappbrowser.widget.IABLayout.c extends WebChromeClient {
            private WebChromeClient.CustomViewCallback a;
            final IABLayout b;

            public com.kakao.adfit.common.inappbrowser.widget.IABLayout.c(IABLayout iABLayout0) {
                this.b = iABLayout0;
                super();
            }

            @Override  // android.webkit.WebChromeClient
            public void onHideCustomView() {
                f.d("IABLayout#onHideCustomView()");
                if(!IABLayout.h(this.b)) {
                    return;
                }
                IABLayout.c(this.b, false);
                IABLayout.c(this.b).setVisibility(8);
                IABLayout.c(this.b).removeAllViews();
                WebChromeClient.CustomViewCallback webChromeClient$CustomViewCallback0 = this.a;
                if(webChromeClient$CustomViewCallback0 != null) {
                    try {
                        webChromeClient$CustomViewCallback0.onCustomViewHidden();
                    }
                    catch(Throwable unused_ex) {
                    }
                }
                this.a = null;
                d iABLayout$d0 = this.b.getOnEventListener();
                if(iABLayout$d0 != null) {
                    iABLayout$d0.b();
                }
            }

            @Override  // android.webkit.WebChromeClient
            public void onProgressChanged(WebView webView0, int v) {
                A.checkNotNullParameter(webView0, "view");
                IABLayout.d(this.b).setProgress(v);
            }

            @Override  // android.webkit.WebChromeClient
            public void onReceivedTitle(WebView webView0, String s) {
                A.checkNotNullParameter(webView0, "view");
                A.checkNotNullParameter(s, "title");
                f.d(("IABLayout#onReceivedTitle(): title = " + s));
                if(!IABLayout.g(this.b)) {
                    IABLayout.e(this.b).c(s);
                }
                IABLayout.e(this.b).a(webView0);
            }

            @Override  // android.webkit.WebChromeClient
            public void onShowCustomView(View view0, WebChromeClient.CustomViewCallback webChromeClient$CustomViewCallback0) {
                A.checkNotNullParameter(view0, "view");
                f.d("IABLayout#onShowCustomView()");
                IABLayout.c(this.b, true);
                IABLayout.c(this.b).addView(view0);
                IABLayout.c(this.b).setVisibility(0);
                this.a = webChromeClient$CustomViewCallback0;
                d iABLayout$d0 = this.b.getOnEventListener();
                if(iABLayout$d0 != null) {
                    iABLayout$d0.c();
                }
            }
        }

        A.checkNotNullParameter(context0, "context");
        super(context0, attributeSet0, v);
        this.j = Pattern.compile("^(https?://|about:|javascript:).*", 2);
        LayoutInflater.from(context0).inflate(layout.adfit_webview_layout, this, true);
        View view0 = this.findViewById(id.webview);
        A.checkNotNullExpressionValue(view0, "findViewById(R.id.webview)");
        this.a = (IABWebView)view0;
        View view1 = this.findViewById(id.webview_navigation);
        A.checkNotNullExpressionValue(view1, "findViewById(R.id.webview_navigation)");
        this.b = (IABNavigationBar)view1;
        View view2 = this.findViewById(id.webview_progress);
        A.checkNotNullExpressionValue(view2, "findViewById(R.id.webview_progress)");
        this.c = (ProgressBar)view2;
        View view3 = this.findViewById(id.webview_error_page);
        A.checkNotNullExpressionValue(view3, "findViewById(R.id.webview_error_page)");
        this.d = view3;
        View view4 = this.findViewById(id.fullscreen_view);
        A.checkNotNullExpressionValue(view4, "findViewById(R.id.fullscreen_view)");
        this.e = (FrameLayout)view4;
        ((IABNavigationBar)view1).setOnItemClickListener(new a(this));
        ((IABWebView)view0).setWebViewClient(new b(context0, this));
        com.kakao.adfit.common.inappbrowser.widget.IABLayout.c iABLayout$c0 = new com.kakao.adfit.common.inappbrowser.widget.IABLayout.c(this);
        this.f = iABLayout$c0;
        ((IABWebView)view0).setWebChromeClient(iABLayout$c0);
        ((IABWebView)view0).setHorizontalScrollBarEnabled(false);
        ((IABWebView)view0).setDownloadListener(new com.kakao.adfit.common.inappbrowser.widget.a(context0));
        this.findViewById(id.webview_refresh_button).setOnClickListener(new h(this, 10));
        c.a.a(((IABWebView)view0));
    }

    public IABLayout(Context context0, AttributeSet attributeSet0, int v, int v1, s s0) {
        if((v1 & 2) != 0) {
            attributeSet0 = null;
        }
        if((v1 & 4) != 0) {
            v = 0;
        }
        this(context0, attributeSet0, v);
    }

    private final String a(Intent intent0) {
        String s = intent0.getStringExtra("browser_fallback_url");
        if(s != null && s.length() > 0) {
            try {
                return URLDecoder.decode(s, "UTF-8");
            }
            catch(UnsupportedEncodingException unused_ex) {
            }
        }
        return null;
    }

    private static final void a(Context context0, String s, String s1, String s2, String s3, long v) {
        A.checkNotNullParameter(context0, "$context");
        try {
            Uri uri0 = Uri.parse(s);
            Intent intent0 = new Intent("android.intent.action.VIEW");
            intent0.setData(uri0);
            context0.startActivity(intent0);
        }
        catch(Throwable throwable0) {
            f.b(("Failed to downloaded file. [error = " + throwable0 + ']'));
        }
    }

    private final void a(WebView webView0) {
        try {
            webView0.destroyDrawingCache();
            webView0.setDownloadListener(null);
            webView0.setWebChromeClient(null);
            webView0.stopLoading();
            webView0.clearCache(true);
            webView0.removeAllViews();
            webView0.loadUrl("about:blank");
            webView0.clearHistory();
            webView0.clearFormData();
            webView0.clearSslPreferences();
            webView0.clearDisappearingChildren();
            webView0.clearFocus();
            webView0.clearMatches();
            webView0.freeMemory();
        }
        catch(Throwable unused_ex) {
        }
        try {
            webView0.destroy();
        }
        catch(Throwable unused_ex) {
        }
    }

    private static final void a(IABLayout iABLayout0, View view0) {
        A.checkNotNullParameter(iABLayout0, "this$0");
        iABLayout0.h();
    }

    public static final void a(IABLayout iABLayout0, boolean z) {
        iABLayout0.i = z;
    }

    public static final boolean a(IABLayout iABLayout0) {
        return iABLayout0.i;
    }

    public static final boolean a(IABLayout iABLayout0, String s) {
        return iABLayout0.a(s);
    }

    private final boolean a(String s) {
        return this.j.matcher(s).matches();
    }

    public final void a() {
        this.i = true;
        this.a.loadUrl("about:blank");
    }

    public static final View b(IABLayout iABLayout0) {
        return iABLayout0.d;
    }

    private final String b(Intent intent0) {
        String s = intent0.getPackage();
        if(s != null && s.length() > 0) {
            String s1 = intent0.getStringExtra("market_referrer");
            if(s1 != null && s1.length() > 0) {
                try {
                    return "market://details?id=" + s + "&referrer=" + URLEncoder.encode(s1, "UTF-8");
                }
                catch(UnsupportedEncodingException unused_ex) {
                }
            }
            return "market://details?id=" + s;
        }
        return null;
    }

    public static final void b(IABLayout iABLayout0, boolean z) {
        iABLayout0.g = z;
    }

    public static final boolean b(IABLayout iABLayout0, String s) {
        return iABLayout0.b(s);
    }

    private final boolean b(String s) {
        Intent intent0;
        f.d(("IABLayout#overrideUrlLoading(): url = " + s));
        try {
            intent0 = Intent.parseUri(s, ((int)N.startsWith$default(s, "intent:", false, 2, null)));
            A.checkNotNullExpressionValue(intent0, "{\n            Intent.par…_SCHEME else 0)\n        }");
        }
        catch(Exception exception0) {
            f.e(("Failed to parse URL: " + exception0));
            return false;
        }
        if(this.d(intent0)) {
            f.a(("In-app browser load URL by intent: intent = " + intent0));
            String s1 = this.a.getUrl();
            if(s1 == null || s1.length() <= 0) {
                this.b();
            }
            return true;
        }
        String s2 = this.a(intent0);
        if(s2 != null && s2.length() > 0 && !A.areEqual(s, s2)) {
            f.a(("In-app browser load fallback URL: URL = " + s2));
            if(this.a(s2)) {
                this.a.loadUrl(s2);
                return true;
            }
            if(this.b(s2)) {
                return true;
            }
        }
        String s3 = this.b(intent0);
        if(s3 != null && s3.length() > 0) {
            f.a(("In-app browser load market page: URL = " + s3));
            if(this.b(s3)) {
                return true;
            }
        }
        if(A.areEqual(intent0.getScheme(), "market")) {
            String s4 = this.c(intent0);
            if(s4 != null && s4.length() > 0) {
                f.a(("In-app browser load Play Store page: URL = " + s4));
                this.a.loadUrl(s4);
                return true;
            }
        }
        return false;
    }

    public final void b() {
        this.a.stopLoading();
        d iABLayout$d0 = this.k;
        if(iABLayout$d0 != null) {
            iABLayout$d0.a();
        }
    }

    public static final FrameLayout c(IABLayout iABLayout0) {
        return iABLayout0.e;
    }

    private final String c(Intent intent0) {
        Uri uri0 = intent0.getData();
        if(uri0 != null) {
            String s = uri0.toString();
            A.checkNotNullExpressionValue(s, "data.toString()");
            if(N.startsWith$default(s, "market://details?", false, 2, null)) {
                try {
                    String s1 = uri0.getQueryParameter("id");
                    return s1 == null || s1.length() <= 0 ? null : "https://play.google.com/store/apps/details?" + uri0.getEncodedQuery();
                }
                catch(UnsupportedOperationException unused_ex) {
                }
            }
        }
        return null;
    }

    public static final void c(IABLayout iABLayout0, boolean z) {
        iABLayout0.h = z;
    }

    public final void c() {
        String s = this.a.getUrl();
        if(s != null && s.length() > 0) {
            Object object0 = this.getContext().getSystemService("clipboard");
            A.checkNotNull(object0, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipData clipData0 = ClipData.newPlainText("URL", s);
            A.checkNotNullExpressionValue(clipData0, "newPlainText(\"URL\", url)");
            ((ClipboardManager)object0).setPrimaryClip(clipData0);
            Toast toast0 = Toast.makeText(this.getContext(), this.getResources().getString(string.adfit_iab_url_copy), 0);
            toast0.setGravity(0x30, 17, this.getResources().getDimensionPixelOffset(dimen.adfit_webview_url_copy_toast_y));
            toast0.show();
        }
    }

    public final void c(String s) {
        if(s != null && s.length() > 0) {
            b0 b00 = b0.a;
            if(b00.a(s)) {
                this.a.loadUrl("about:blank");
                return;
            }
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "context");
            if(b00.c(context0, s)) {
                this.b();
                return;
            }
            if(!this.a(s) && this.b(s)) {
                return;
            }
            f.a(("In-app browser load URL: URL = " + s));
            String s1 = this.getContext().getString(string.adfit_iab_label_for_request_web);
            A.checkNotNullExpressionValue(s1, "context.getString(R.stri…ab_label_for_request_web)");
            this.b.c(s1);
            this.a.loadUrl(s);
            return;
        }
        this.a.loadUrl("about:blank");
    }

    public static final ProgressBar d(IABLayout iABLayout0) {
        return iABLayout0.c;
    }

    private final boolean d(Intent intent0) {
        try {
            this.getContext().startActivity(intent0.addFlags(0x10000000));
            return true;
        }
        catch(Exception exception0) {
            f.b(("Failed to start Activity: " + exception0));
            return false;
        }
    }

    public final boolean d() {
        if(this.a.isAttachedToWindow()) {
            if(this.h) {
                WebChromeClient webChromeClient0 = this.f;
                if(webChromeClient0 != null) {
                    webChromeClient0.onHideCustomView();
                }
                return true;
            }
            if(this.a.canGoBack()) {
                this.a.goBack();
                return true;
            }
        }
        return false;
    }

    public static final IABNavigationBar e(IABLayout iABLayout0) {
        return iABLayout0.b;
    }

    public final void e() {
        this.k = null;
        this.f = null;
        this.removeAllViews();
        this.a(this.a);
        System.gc();
    }

    public static final IABWebView f(IABLayout iABLayout0) {
        return iABLayout0.a;
    }

    public final void f() {
        if(this.h) {
            WebChromeClient webChromeClient0 = this.f;
            if(webChromeClient0 != null) {
                webChromeClient0.onHideCustomView();
            }
        }
        this.a.onPause();
    }

    public static final boolean g(IABLayout iABLayout0) {
        return iABLayout0.g;
    }

    public final void g() {
        this.a.onResume();
    }

    public final d getOnEventListener() {
        return this.k;
    }

    public static final boolean h(IABLayout iABLayout0) {
        return iABLayout0.h;
    }

    public final void h() {
        this.a.stopLoading();
        this.a.reload();
    }

    public final void i() {
        String s = this.a.getUrl();
        if(s != null && s.length() > 0) {
            Intent intent0 = new Intent();
            intent0.setAction("android.intent.action.SEND");
            intent0.setType("text/plain");
            intent0.putExtra("android.intent.extra.TEXT", s);
            String s1 = this.a.getTitle();
            if(s1 != null) {
                A.checkNotNullExpressionValue(s1, "it");
                if(s1.length() <= 0) {
                    s1 = null;
                }
                if(s1 != null) {
                    intent0.putExtra("android.intent.extra.SUBJECT", s1);
                }
            }
            try {
                this.getContext().startActivity(Intent.createChooser(intent0, null));
            }
            catch(Exception unused_ex) {
            }
        }
    }

    public final void j() {
        String s = this.a.getUrl();
        if(s != null && s.length() > 0) {
            Context context0 = this.getContext();
            A.checkNotNullExpressionValue(context0, "context");
            b0.a.b(context0, s);
        }
    }

    public final void setOnEventListener(d iABLayout$d0) {
        this.k = iABLayout$d0;
    }
}

