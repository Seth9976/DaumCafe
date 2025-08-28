package net.daum.mf.login.ui.web;

import U7.a;
import Wd.c;
import android.os.Bundle;
import android.webkit.WebView;
import androidx.activity.ComponentActivity;
import androidx.activity.result.f;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import j.p;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.coroutines.flow.j;
import l.w;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d;
import net.daum.mf.login.model.DaumLoginPhase;
import net.daum.mf.login.util.DaumLoginWebViewUtils;
import net.daum.mf.login.util.u;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0005B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0006"}, d2 = {"Lnet/daum/mf/login/ui/web/DaumLoginMailCreationActivity;", "Ll/w;", "<init>", "()V", "Companion", "net/daum/mf/login/ui/web/b", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginMailCreationActivity extends w {
    public static final b Companion;
    public c m;
    public final ViewModelLazy n;
    public WebView o;
    public g p;
    public final f q;
    public final net.daum.mf.login.ui.web.f r;

    static {
        DaumLoginMailCreationActivity.Companion = new b(null);
    }

    public DaumLoginMailCreationActivity() {
        super();
        net.daum.mf.login.ui.web.DaumLoginMailCreationActivity.special..inlined.viewModels.default.1 daumLoginMailCreationActivity$special$$inlined$viewModels$default$10 = new a() {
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
        this.n = new ViewModelLazy(G.getOrCreateKotlinClass(DaumLoginMailCreationViewModel.class), new a() {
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
        }, daumLoginMailCreationActivity$special$$inlined$viewModels$default$10, new a(this) {
            final a $extrasProducer;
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
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        this.q = this.registerForActivityResult(new p(), new d(this, 4));
        this.r = new net.daum.mf.login.ui.web.f(this);
    }

    public static final c access$getBinding$p(DaumLoginMailCreationActivity daumLoginMailCreationActivity0) {
        return daumLoginMailCreationActivity0.m;
    }

    public static final DaumLoginMailCreationViewModel access$getViewModel(DaumLoginMailCreationActivity daumLoginMailCreationActivity0) {
        return (DaumLoginMailCreationViewModel)daumLoginMailCreationActivity0.n.getValue();
    }

    @Override  // androidx.fragment.app.O
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        net.daum.mf.login.util.b.INSTANCE.setupWindow(this);
        c c0 = c.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(c0, "inflate(...)");
        this.m = c0;
        if(c0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            c0 = null;
        }
        this.setContentView(c0.getRoot());
        WebView webView0 = new WebView(this);
        DaumLoginWebViewUtils.INSTANCE.init(webView0);
        webView0.setWebViewClient(new h(this));
        g g0 = new g(webView0, this, this.q);
        this.p = g0;
        webView0.setWebChromeClient(g0);
        c c1 = this.m;
        if(c1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            c1 = null;
        }
        c1.webViewContainer.addView(webView0, -1, -1);
        this.o = webView0;
        ViewModelLazy viewModelLazy0 = this.n;
        j.launchIn(j.onEach(FlowExtKt.flowWithLifecycle$default(j.distinctUntilChanged(new net.daum.mf.login.ui.web.c(((DaumLoginMailCreationViewModel)viewModelLazy0.getValue()).getUiState())), this.getLifecycle(), null, 2, null), new DaumLoginMailCreationActivity.observeUiState.1(this, null)), androidx.lifecycle.G.getLifecycleScope(this));
        j.launchIn(j.onEach(FlowExtKt.flowWithLifecycle$default(j.distinctUntilChanged(FlowExtKt.flowWithLifecycle$default(new net.daum.mf.login.ui.web.d(((DaumLoginMailCreationViewModel)viewModelLazy0.getValue()).getUiState()), this.getLifecycle(), null, 2, null)), this.getLifecycle(), null, 2, null), new DaumLoginMailCreationActivity.observeUiState.2(this, null)), androidx.lifecycle.G.getLifecycleScope(this));
        j.launchIn(j.onEach(FlowExtKt.flowWithLifecycle$default(j.distinctUntilChanged(new e(((DaumLoginMailCreationViewModel)viewModelLazy0.getValue()).getUiState())), this.getLifecycle(), null, 2, null), new DaumLoginMailCreationActivity.observeUiState.4(this, null)), androidx.lifecycle.G.getLifecycleScope(this));
        WebView webView1 = this.o;
        if(webView1 != null) {
            DaumLoginPhase daumLoginPhase0 = net.daum.mf.login.c.getDaumLoginSdkConfig().getPhase();
            webView1.loadUrl(u.Companion.getMailCreationUrl(daumLoginPhase0));
        }
        this.getOnBackPressedDispatcher().addCallback(this, this.r);
        boolean z = n.isLoadingUiVisible(((m)((DaumLoginMailCreationViewModel)viewModelLazy0.getValue()).getUiState().getValue())) || this.o != null && this.o.canGoBack();
        this.r.setEnabled(z);
    }

    @Override  // androidx.fragment.app.O
    public final void onPause() {
        super.onPause();
        WebView webView0 = this.o;
        if(webView0 != null) {
            webView0.onPause();
        }
        if(net.daum.mf.login.c.getDaumLoginSdkConfig().getUseWebViewTimer()) {
            WebView webView1 = this.o;
            if(webView1 != null) {
                webView1.pauseTimers();
            }
        }
    }

    @Override  // androidx.fragment.app.O
    public final void onResume() {
        super.onResume();
        WebView webView0 = this.o;
        if(webView0 != null) {
            webView0.onResume();
        }
        if(net.daum.mf.login.c.getDaumLoginSdkConfig().getUseWebViewTimer()) {
            WebView webView1 = this.o;
            if(webView1 != null) {
                webView1.resumeTimers();
            }
        }
    }
}

