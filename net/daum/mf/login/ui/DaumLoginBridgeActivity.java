package net.daum.mf.login.ui;

import Wd.a;
import android.content.Intent;
import android.os.Bundle;
import android.os.ResultReceiver;
import androidx.activity.ComponentActivity;
import androidx.activity.result.f;
import androidx.lifecycle.FlowExtKt;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import j.p;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlinx.coroutines.flow.j;
import l.w;
import n1.c;
import net.daum.android.cafe.v5.presentation.screen.ocafe.profile.d;
import u0.m;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000 \u00042\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lnet/daum/mf/login/ui/DaumLoginBridgeActivity;", "Ll/w;", "<init>", "()V", "Companion", "daum-login-sdk_release"}, k = 1, mv = {1, 9, 0}, xi = 0x30)
public final class DaumLoginBridgeActivity extends w {
    public static final DaumLoginBridgeActivity.Companion Companion;
    public final b m;
    public final f n;
    public a o;
    public final ViewModelLazy p;
    public ResultReceiver q;

    static {
        DaumLoginBridgeActivity.Companion = new DaumLoginBridgeActivity.Companion(null);
    }

    public DaumLoginBridgeActivity() {
        super();
        this.m = new b(false);  // 初始化器: Landroidx/activity/G;-><init>(Z)V
        this.n = this.registerForActivityResult(new p(), new d(this, 3));
        net.daum.mf.login.ui.DaumLoginBridgeActivity.special..inlined.viewModels.default.1 daumLoginBridgeActivity$special$$inlined$viewModels$default$10 = new U7.a() {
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
        this.p = new ViewModelLazy(G.getOrCreateKotlinClass(DaumLoginBridgeViewModel.class), new U7.a() {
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
        }, daumLoginBridgeActivity$special$$inlined$viewModels$default$10, new U7.a(this) {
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

    public static final a access$getBinding$p(DaumLoginBridgeActivity daumLoginBridgeActivity0) {
        return daumLoginBridgeActivity0.o;
    }

    public static final b access$getBlockBackPressedCallback$p(DaumLoginBridgeActivity daumLoginBridgeActivity0) {
        return daumLoginBridgeActivity0.m;
    }

    public static final f access$getLauncher$p(DaumLoginBridgeActivity daumLoginBridgeActivity0) {
        return daumLoginBridgeActivity0.n;
    }

    public static final DaumLoginBridgeViewModel access$getViewModel(DaumLoginBridgeActivity daumLoginBridgeActivity0) {
        return (DaumLoginBridgeViewModel)daumLoginBridgeActivity0.p.getValue();
    }

    public static final void access$onFailure(DaumLoginBridgeActivity daumLoginBridgeActivity0) {
        ResultReceiver resultReceiver0 = daumLoginBridgeActivity0.q;
        L l0 = null;
        if(resultReceiver0 != null) {
            resultReceiver0.send(0, null);
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            daumLoginBridgeActivity0.setResult(0);
        }
        daumLoginBridgeActivity0.finish();
    }

    public static final void access$onSuccess(DaumLoginBridgeActivity daumLoginBridgeActivity0) {
        ResultReceiver resultReceiver0 = daumLoginBridgeActivity0.q;
        L l0 = null;
        if(resultReceiver0 != null) {
            resultReceiver0.send(-1, null);
            l0 = L.INSTANCE;
        }
        if(l0 == null) {
            daumLoginBridgeActivity0.setResult(-1);
        }
        daumLoginBridgeActivity0.finish();
    }

    @Override  // androidx.fragment.app.O
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        net.daum.mf.login.util.b b0 = net.daum.mf.login.util.b.INSTANCE;
        b0.setupWindow(this);
        if(net.daum.mf.login.c.getDaumLoginSdkConfig().getUseWebViewTimer()) {
            b0.setupWebViewForTimer(this);
        }
        a a0 = a.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(a0, "inflate(...)");
        this.o = a0;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            a0 = null;
        }
        this.setContentView(a0.getRoot());
        this.q = (ResultReceiver)m.getParcelableExtra(this.getIntent(), "result_receiver", ResultReceiver.class);
        j.launchIn(j.onEach(j.filterNotNull(j.distinctUntilChanged(new net.daum.mf.login.ui.c(((DaumLoginBridgeViewModel)this.p.getValue()).getUiState()))), new DaumLoginBridgeActivity.performBridge.2(this, bundle0, null)), androidx.lifecycle.G.getLifecycleScope(this));
        this.getOnBackPressedDispatcher().addCallback(this, this.m);
        j.launchIn(j.onEach(j.distinctUntilChanged(FlowExtKt.flowWithLifecycle$default(new net.daum.mf.login.ui.d(((DaumLoginBridgeViewModel)this.p.getValue()).getUiState()), this.getLifecycle(), null, 2, null)), new DaumLoginBridgeActivity.setupLoading.2(this, null)), androidx.lifecycle.G.getLifecycleScope(this));
        j.launchIn(j.onEach(j.distinctUntilChanged(j.filterNotNull(FlowExtKt.flowWithLifecycle$default(new e(((DaumLoginBridgeViewModel)this.p.getValue()).getUiState()), this.getLifecycle(), null, 2, null))), new DaumLoginBridgeActivity.setupResult.2(this, null)), androidx.lifecycle.G.getLifecycleScope(this));
    }

    @Override  // l.w
    public final void onDestroy() {
        super.onDestroy();
        this.q = null;
    }

    @Override  // androidx.activity.ComponentActivity
    public final void onNewIntent(Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        super.onNewIntent(intent0);
        ResultReceiver resultReceiver0 = (ResultReceiver)m.getParcelableExtra(intent0, "result_receiver", ResultReceiver.class);
        if(resultReceiver0 != null) {
            resultReceiver0.send(0, null);
        }
        intent0.putExtra("result_receiver", this.q);
        this.setIntent(intent0);
        ((DaumLoginBridgeViewModel)this.p.getValue()).execute(DaumLoginBridgeRequest.Companion.parse(intent0));
    }
}

