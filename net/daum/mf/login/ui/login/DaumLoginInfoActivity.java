package net.daum.mf.login.ui.login;

import Wd.b;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.OnBackPressedDispatcher;
import androidx.core.view.G0;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.coroutines.flow.j;
import l.w;
import n1.c;
import net.daum.mf.login.util.e;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lnet/daum/mf/login/ui/login/DaumLoginInfoActivity;", "Ll/w;", "<init>", "()V", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginInfoActivity extends w {
    public b m;
    public final a n;
    public final ViewModelLazy o;

    public DaumLoginInfoActivity() {
        super();
        this.n = new a(false);  // 初始化器: Landroidx/activity/G;-><init>(Z)V
        net.daum.mf.login.ui.login.DaumLoginInfoActivity.special..inlined.viewModels.default.1 daumLoginInfoActivity$special$$inlined$viewModels$default$10 = new U7.a() {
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
        this.o = new ViewModelLazy(G.getOrCreateKotlinClass(DaumLoginInfoViewModel.class), new U7.a() {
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
        }, daumLoginInfoActivity$special$$inlined$viewModels$default$10, new U7.a(this) {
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

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
    }

    public static final b access$getBinding$p(DaumLoginInfoActivity daumLoginInfoActivity0) {
        return daumLoginInfoActivity0.m;
    }

    public static final a access$getBlockBackPressedCallback$p(DaumLoginInfoActivity daumLoginInfoActivity0) {
        return daumLoginInfoActivity0.n;
    }

    public static final DaumLoginInfoViewModel access$getViewModel(DaumLoginInfoActivity daumLoginInfoActivity0) {
        return (DaumLoginInfoViewModel)daumLoginInfoActivity0.o.getValue();
    }

    public final void g() {
        e e0 = e.INSTANCE;
        b b0 = this.m;
        if(b0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b0 = null;
        }
        A.checkNotNullExpressionValue(b0.logout, "logout");
        DaumLoginInfoActivity.setupLoginInfo.1 daumLoginInfoActivity$setupLoginInfo$10 = new DaumLoginInfoActivity.setupLoginInfo.1(this);
        e0.bindClick(b0.logout, this, daumLoginInfoActivity$setupLoginInfo$10);
        j.launchIn(j.onEach(j.distinctUntilChanged(new net.daum.mf.login.ui.login.c(FlowExtKt.flowWithLifecycle$default(((DaumLoginInfoViewModel)this.o.getValue()).getUiState(), this.getLifecycle(), null, 2, null))), new DaumLoginInfoActivity.setupLoginInfo.2(this, null)), androidx.lifecycle.G.getLifecycleScope(this));
        j.launchIn(j.onEach(j.distinctUntilChanged(new d(FlowExtKt.flowWithLifecycle$default(((DaumLoginInfoViewModel)this.o.getValue()).getUiState(), this.getLifecycle(), null, 2, null))), new DaumLoginInfoActivity.setupLoginInfo.3(this, null)), androidx.lifecycle.G.getLifecycleScope(this));
    }

    @Override  // androidx.fragment.app.O
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        net.daum.mf.login.util.b b0 = net.daum.mf.login.util.b.INSTANCE;
        b0.setupWindow(this);
        if(net.daum.mf.login.c.getDaumLoginSdkConfig().getUseWebViewTimer()) {
            b0.setupWebViewForTimer(this);
        }
        b b1 = b.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(b1, "inflate(...)");
        this.m = b1;
        if(b1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b1 = null;
        }
        this.setContentView(b1.getRoot());
        e e0 = e.INSTANCE;
        b b2 = this.m;
        if(b2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b2 = null;
        }
        A.checkNotNullExpressionValue(b2.back, "back");
        DaumLoginInfoActivity.setupScreen.1 daumLoginInfoActivity$setupScreen$10 = new DaumLoginInfoActivity.setupScreen.1(this);
        e0.bindClick(b2.back, this, daumLoginInfoActivity$setupScreen$10);
        b b3 = this.m;
        if(b3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b3 = null;
        }
        boolean z = true;
        G0.setAccessibilityHeading(b3.logo, true);
        this.g();
        OnBackPressedDispatcher onBackPressedDispatcher0 = this.getOnBackPressedDispatcher();
        a a0 = this.n;
        onBackPressedDispatcher0.addCallback(this, a0);
        b b4 = this.m;
        if(b4 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b4 = null;
        }
        A.checkNotNullExpressionValue(b4.loading, "loading");
        if(b4.loading.getVisibility() != 0) {
            z = false;
        }
        a0.setEnabled(z);
        j.launchIn(j.onEach(j.distinctUntilChanged(new net.daum.mf.login.ui.login.b(FlowExtKt.flowWithLifecycle$default(((DaumLoginInfoViewModel)this.o.getValue()).getUiState(), this.getLifecycle(), null, 2, null))), new DaumLoginInfoActivity.setupLoading.2(this, null)), androidx.lifecycle.G.getLifecycleScope(this));
        this.g();
    }
}

