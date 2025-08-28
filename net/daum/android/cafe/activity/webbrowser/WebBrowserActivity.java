package net.daum.android.cafe.activity.webbrowser;

import Ib.y;
import Kd.c;
import android.content.Context;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.IBinder;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.webkit.WebSettings;
import androidx.activity.ComponentActivity;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import net.daum.android.cafe.activity.a;
import net.daum.android.cafe.util.T;
import net.daum.android.cafe.widget.webview.CafeWebContentView;
import rb.b;
import rb.d;
import rb.e;
import rb.f;
import rb.g;

@Metadata(d1 = {"\u0000m\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000E\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002*\u00014\b\u0007\u0018\u0000 ;2\u00020\u0001:\u0002:;B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0012\u001A\u00020\u00132\b\u0010\u0014\u001A\u0004\u0018\u00010\u0015H\u0016J\b\u0010\u0016\u001A\u00020\u0013H\u0002J\u0010\u0010\u0017\u001A\u00020\u00132\u0006\u0010\u0018\u001A\u00020\u0019H\u0002J\b\u0010\u001A\u001A\u00020\u0013H\u0002J\b\u0010\u001B\u001A\u00020\u0013H\u0002J\u0010\u0010\u001C\u001A\u00020\u00132\u0006\u0010\u001D\u001A\u00020\u001EH\u0002J\u001A\u0010\u001F\u001A\u00020\u00132\u0006\u0010\u001D\u001A\u00020\u001E2\b\b\u0002\u0010 \u001A\u00020!H\u0002J\b\u0010\"\u001A\u00020\u0013H\u0002J\b\u0010#\u001A\u00020\u0013H\u0002J\b\u0010$\u001A\u00020\u0013H\u0002J\b\u0010%\u001A\u00020\u0013H\u0002J\u0018\u0010&\u001A\u00020\u00132\u0006\u0010\u001D\u001A\u00020\u001E2\u0006\u0010\'\u001A\u00020\u001EH\u0002J\u0010\u0010(\u001A\u00020\u00132\u0006\u0010 \u001A\u00020!H\u0002J\b\u0010)\u001A\u00020\u0013H\u0002J\b\u0010*\u001A\u00020\u0013H\u0002J\b\u0010+\u001A\u00020\u0013H\u0002J\b\u0010,\u001A\u00020\u0013H\u0002J\b\u0010-\u001A\u00020\u0013H\u0014J\b\u0010.\u001A\u00020\u0013H\u0014J\b\u0010/\u001A\u00020\u0013H\u0014J\b\u00100\u001A\u00020\u0013H\u0016J\b\u00106\u001A\u000207H\u0002J\b\u00108\u001A\u000209H\u0002R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082.\u00A2\u0006\u0002\n\u0000R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u000E\u0010\f\u001A\u00020\rX\u0082.\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u000E\u001A\u00020\u000FX\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0010\u0010\u0011R\u000E\u00101\u001A\u000202X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u00103\u001A\u000204X\u0082\u0004\u00A2\u0006\u0004\n\u0002\u00105\u00A8\u0006<\u00B2\u0006\n\u0010=\u001A\u00020>X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/activity/webbrowser/WebBrowserActivity;", "Lnet/daum/android/cafe/activity/CafeBaseAppCompatActivity;", "<init>", "()V", "binding", "Lnet/daum/android/cafe/databinding/ActivityWebBrowserBinding;", "viewModel", "Lnet/daum/android/cafe/activity/webbrowser/WebBrowserViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/webbrowser/WebBrowserViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "progressDialog", "Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "onTabBarAction", "action", "Lnet/daum/android/cafe/activity/webbrowser/composable/WebBrowserBottomTabBarAction;", "initWebView", "initObserve", "loadUrl", "url", "", "load", "pcView", "", "hideSoftKeyboard", "setCookiePcView", "removeCookiePcView", "setCookieAppVersion", "setCookie", "value", "setCookieBeforeLoad", "onCloseClicked", "onBackClicked", "onForwardClicked", "onRefreshClicked", "onResume", "onPause", "onDestroy", "finish", "webBrowserEventListener", "Lnet/daum/android/cafe/activity/webbrowser/WebBrowserWebViewClient$WebBrowserEventListener;", "urlHandler", "net/daum/android/cafe/activity/webbrowser/WebBrowserActivity$urlHandler$1", "Lnet/daum/android/cafe/activity/webbrowser/WebBrowserActivity$urlHandler$1;", "createWebViewClient", "Lnet/daum/android/cafe/activity/webbrowser/WebBrowserWebViewClient;", "createWebChromeClient", "Landroid/webkit/WebChromeClient;", "IntentBuilder", "Companion", "app_prodRelease", "tabBarState", "Lnet/daum/android/cafe/activity/webbrowser/WebBrowserBottomTabBarState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class WebBrowserActivity extends a {
    public static final int $stable;
    public static final h Companion;
    public y r;
    public final ViewModelLazy s;
    public c t;
    public final k u;
    public final n v;
    public final m w;

    static {
        WebBrowserActivity.Companion = new h(null);
        WebBrowserActivity.$stable = 8;
    }

    public WebBrowserActivity() {
        super();
        net.daum.android.cafe.activity.webbrowser.WebBrowserActivity.special..inlined.viewModels.default.1 webBrowserActivity$special$$inlined$viewModels$default$10 = new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        this.s = new ViewModelLazy(G.getOrCreateKotlinClass(WebBrowserViewModel.class), new U7.a() {
            final ComponentActivity $this_viewModels;

            {
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_viewModels.getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, webBrowserActivity$special$$inlined$viewModels$default$10, new U7.a(this) {
            final U7.a $extrasProducer;
            final ComponentActivity $this_viewModels;

            {
                this.$extrasProducer = a0;
                this.$this_viewModels = componentActivity0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final n1.c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        this.u = new k(this);
        this.v = new n(this);
        this.w = new m(this);
    }

    public static final void access$onTabBarAction(WebBrowserActivity webBrowserActivity0, g g0) {
        webBrowserActivity0.getClass();
        y y0 = null;
        if(A.areEqual(g0, rb.a.INSTANCE)) {
            y y1 = webBrowserActivity0.r;
            if(y1 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                y0 = y1;
            }
            y0.cafeWebContentView.goBack();
            return;
        }
        if(A.areEqual(g0, d.INSTANCE)) {
            y y2 = webBrowserActivity0.r;
            if(y2 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                y0 = y2;
            }
            y0.cafeWebContentView.goForward();
            return;
        }
        if(A.areEqual(g0, rb.c.INSTANCE)) {
            T t0 = new T();
            y y3 = webBrowserActivity0.r;
            if(y3 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                y0 = y3;
            }
            t0.goToExternalBrowser(webBrowserActivity0, y0.cafeWebContentView.getUrl());
            return;
        }
        if(A.areEqual(g0, e.INSTANCE)) {
            y y4 = webBrowserActivity0.r;
            if(y4 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                y0 = y4;
            }
            y0.cafeWebContentView.reload();
            return;
        }
        if(g0 instanceof f) {
            webBrowserActivity0.h().toggleDoNotOpen();
            return;
        }
        if(!A.areEqual(g0, b.INSTANCE)) {
            throw new NoWhenBranchMatchedException();
        }
        webBrowserActivity0.h().onCloseClicked();
        webBrowserActivity0.finish();
    }

    @Override  // net.daum.android.cafe.activity.a
    public void finish() {
        View view0 = this.getCurrentFocus();
        if(view0 != null) {
            IBinder iBinder0 = view0.getApplicationWindowToken();
            if(iBinder0 != null) {
                Object object0 = this.getSystemService("input_method");
                A.checkNotNull(object0, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
                ((InputMethodManager)object0).hideSoftInputFromWindow(iBinder0, 0);
            }
        }
        super.finish();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final androidx.activity.G getOnBackPressedCallback() {
        return this.u;
    }

    public final WebBrowserViewModel h() {
        return (WebBrowserViewModel)this.s.getValue();
    }

    public static final i intent(Context context0) {
        return WebBrowserActivity.Companion.intent(context0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        y y0 = y.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(y0, "inflate(...)");
        this.r = y0;
        y y1 = null;
        if(y0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            y0 = null;
        }
        this.setContentView(y0.getRoot());
        c c0 = c.Companion.getInstance(this);
        this.t = c0;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
            c0 = null;
        }
        c0.afterSetContentView();
        y y2 = this.r;
        if(y2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            y2 = null;
        }
        androidx.compose.runtime.internal.a a0 = androidx.compose.runtime.internal.b.composableLambdaInstance(-625056234, true, new net.daum.android.cafe.activity.webbrowser.f(this));
        y2.bottomTabBar.setContent(a0);
        y y3 = this.r;
        if(y3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            y1 = y3;
        }
        CafeWebContentView cafeWebContentView0 = y1.cafeWebContentView;
        WebSettings webSettings0 = cafeWebContentView0.getSettings();
        webSettings0.setLoadsImagesAutomatically(true);
        webSettings0.setSupportMultipleWindows(false);
        String s = String.format("%s aCafe/%s OS(Android %s)", Arrays.copyOf(new Object[]{webSettings0.getUserAgentString(), "6.5.1", Build.VERSION.RELEASE}, 3));
        A.checkNotNullExpressionValue(s, "format(...)");
        webSettings0.setUserAgentString(s);
        cafeWebContentView0.setPinchZoomEnabled(true);
        t t0 = new t(this.w);
        t0.setWebBrowserEventListener(this.v);
        if(this.h().getReturnUrl().length() > 0) {
            t0.setReturnUrl(this.h().getReturnUrl());
        }
        if(this.h().getCancelUrl().length() > 0) {
            t0.setCancelUrl(this.h().getCancelUrl());
        }
        cafeWebContentView0.setWebViewClient(t0);
        cafeWebContentView0.setWebChromeClient(new j(this));
        this.h().getUrlInitStatus().observe(this, new l(new net.daum.android.cafe.activity.webbrowser.g(this)));
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onDestroy() {
        c c0 = this.t;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
            c0 = null;
        }
        c0.dismiss();
        super.onDestroy();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onPause() {
        super.onPause();
        y y0 = this.r;
        if(y0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            y0 = null;
        }
        y0.cafeWebContentView.pauseWebView();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onResume() {
        super.onResume();
        y y0 = this.r;
        if(y0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            y0 = null;
        }
        y0.cafeWebContentView.resumeWebView();
    }
}

