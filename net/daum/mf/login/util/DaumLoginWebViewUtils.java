package net.daum.mf.login.util;

import U7.p;
import android.annotation.SuppressLint;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.webkit.CookieManager;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings.LayoutAlgorithm;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.BooleanRef;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.l;
import net.daum.mf.login.a;

public final class DaumLoginWebViewUtils {
    public static final DaumLoginWebViewUtils INSTANCE;

    static {
        DaumLoginWebViewUtils.INSTANCE = new DaumLoginWebViewUtils();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void dispose(WebView webView0) {
        if(webView0 == null) {
            return;
        }
        ViewParent viewParent0 = webView0.getParent();
        ViewGroup viewGroup0 = viewParent0 instanceof ViewGroup ? ((ViewGroup)viewParent0) : null;
        if(viewGroup0 != null) {
            viewGroup0.removeView(webView0);
        }
        webView0.setOnLongClickListener(null);
        webView0.setOnCreateContextMenuListener(null);
        webView0.setFindListener(null);
        webView0.setDownloadListener(null);
        Ref.BooleanRef ref$BooleanRef0 = new Ref.BooleanRef();
        webView0.setWebChromeClient(new WebChromeClient());
        if(webView0.copyBackForwardList().getSize() > 0) {
            webView0.setWebViewClient(new w(ref$BooleanRef0, webView0));
            webView0.loadUrl("about:blank");
        }
        else {
            webView0.setWebViewClient(new WebViewClient());
        }
        l.launch$default(a.INSTANCE.getMain(), null, null, new p(webView0, null) {
            final Ref.BooleanRef $needDestroy;
            final WebView $this_with;
            int label;

            {
                this.$needDestroy = ref$BooleanRef0;
                this.$this_with = webView0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.mf.login.util.DaumLoginWebViewUtils.dispose.1.2(this.$needDestroy, this.$this_with, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((net.daum.mf.login.util.DaumLoginWebViewUtils.dispose.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        if(DelayKt.delay(1000L, this) == object1) {
                            return object1;
                        }
                        break;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(this.$needDestroy.element) {
                    this.$this_with.destroy();
                    this.$needDestroy.element = false;
                }
                return L.INSTANCE;
            }
        }, 3, null).invokeOnCompletion(new U7.l(webView0) {
            final Ref.BooleanRef $needDestroy;
            final WebView $this_with;

            {
                this.$needDestroy = ref$BooleanRef0;
                this.$this_with = webView0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                if(this.$needDestroy.element) {
                    this.$this_with.destroy();
                    this.$needDestroy.element = false;
                }
            }
        });
    }

    @SuppressLint({"SetJavaScriptEnabled"})
    public final void init(WebView webView0) {
        A.checkNotNullParameter(webView0, "webView");
        WebSettings webSettings0 = webView0.getSettings();
        webSettings0.setJavaScriptEnabled(true);
        webSettings0.setDefaultTextEncodingName("EUC-KR");
        webSettings0.setAllowFileAccess(false);
        webSettings0.setAllowContentAccess(false);
        webSettings0.setSupportMultipleWindows(false);
        webSettings0.setNeedInitialFocus(false);
        webSettings0.setUseWideViewPort(true);
        webSettings0.setLoadWithOverviewMode(true);
        webSettings0.setLoadsImagesAutomatically(true);
        webSettings0.setLayoutAlgorithm(WebSettings.LayoutAlgorithm.TEXT_AUTOSIZING);
        webSettings0.setCacheMode(2);
        webSettings0.setMixedContentMode(0);
        webSettings0.setUserAgentString(webSettings0.getUserAgentString() + " DLSDKA/5.0.2");
        CookieManager.getInstance().setAcceptThirdPartyCookies(webView0, true);
    }
}

