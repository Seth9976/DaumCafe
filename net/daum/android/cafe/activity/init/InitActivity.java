package net.daum.android.cafe.activity.init;

import U7.a;
import android.content.Intent;
import android.os.Bundle;
import androidx.activity.ComponentActivity;
import androidx.activity.O;
import androidx.activity.result.f;
import androidx.core.splashscreen.r;
import androidx.glance.session.m;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import androidx.work.B;
import androidx.work.V;
import j.n;
import kotlin.Metadata;
import kotlin.jvm.internal.G;
import m3.k;
import n1.c;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.download.CafeDownloadManager;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.model.Event;
import net.daum.android.cafe.util.S;
import net.daum.android.cafe.util.b0;
import net.daum.android.cafe.util.k0;
import net.daum.android.cafe.util.q0;
import net.daum.android.cafe.util.t0;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\r\u001A\u00020\u000E2\b\u0010\u000F\u001A\u0004\u0018\u00010\u0010H\u0014J\b\u0010\u0015\u001A\u00020\u000EH\u0014J\b\u0010\u0016\u001A\u00020\u000EH\u0002J\b\u0010\u0017\u001A\u00020\u000EH\u0002J\u0010\u0010\u0018\u001A\u00020\u00122\u0006\u0010\u0019\u001A\u00020\u001AH\u0002J\"\u0010\u001B\u001A\u00020\u000E2\u0006\u0010\u001C\u001A\u00020\u001D2\u0006\u0010\u001E\u001A\u00020\u001D2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u0014J\b\u0010!\u001A\u00020\u000EH\u0002J\b\u0010\"\u001A\u00020\u000EH\u0002J\b\u0010#\u001A\u00020\u000EH\u0002J\b\u0010$\u001A\u00020\u000EH\u0016R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\b\u0012\u0004\u0012\u00020\f0\u000BX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001A\u00020\u0012X\u0096D¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014¨\u0006%"}, d2 = {"Lnet/daum/android/cafe/activity/init/InitActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/init/InitViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/init/InitViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "requestPermissionLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "needRequestOrientationPortrait", "", "getNeedRequestOrientationPortrait", "()Z", "onStart", "init", "initViewModel", "isEventOpenAllowed", "event", "Lnet/daum/android/cafe/model/Event;", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "requestPermissionOrStart", "startHomeActivityOrSchemeAction", "startHomeActivity", "finish", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class InitActivity extends b {
    public static final int $stable = 8;
    public final ViewModelLazy x;
    public final f y;

    public InitActivity() {
        super();
        net.daum.android.cafe.activity.init.InitActivity.special..inlined.viewModels.default.1 initActivity$special$$inlined$viewModels$default$10 = new a() {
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
        this.x = new ViewModelLazy(G.getOrCreateKotlinClass(InitViewModel.class), new a() {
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
        }, initActivity$special$$inlined$viewModels$default$10, new a(this) {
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

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    return c0 == null ? this.$this_viewModels.getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_viewModels.getDefaultViewModelCreationExtras();
            }
        });
        this.y = this.registerForActivityResult(new n(), new k(this, 16));
    }

    public static final boolean access$isEventOpenAllowed(InitActivity initActivity0, Event event0) {
        initActivity0.getClass();
        return S.Companion.getInstance().isEventOpenAllowed(event0.getPermlink());
    }

    public static final void access$requestPermissionOrStart(InitActivity initActivity0) {
        initActivity0.getClass();
        if(q0.isTiramisuOrAbove() && k0.INSTANCE.shouldShowRequestPermission(initActivity0, "android.permission.POST_NOTIFICATIONS")) {
            initActivity0.y.launch("android.permission.POST_NOTIFICATIONS");
            return;
        }
        initActivity0.h();
    }

    @Override  // net.daum.android.cafe.activity.a
    public void finish() {
        ia.k.INSTANCE.setShowLockScreenOnStartActivity();
        super.finish();
    }

    @Override  // net.daum.android.cafe.activity.a
    public boolean getNeedRequestOrientationPortrait() {
        return false;
    }

    public final void h() {
        Intent intent0 = this.getIntent();
        if(t0.isShortcut(intent0)) {
            t0.goAppHomeWithScheme(this, intent0);
        }
        else if(yc.f.isUriScheme(intent0.getData())) {
            yc.f.getCafeScheme(intent0.getData()).goAppHomeWithScheme(this);
        }
        else {
            this.getIntent().setClass(this, HomeMainActivity.class);
            this.getIntent().setFlags(0x4000000);
            this.startActivity(this.getIntent());
        }
        this.finish();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v == RequestCode.EVENT_VIEW.getCode()) {
            if(q0.isTiramisuOrAbove() && k0.INSTANCE.shouldShowRequestPermission(this, "android.permission.POST_NOTIFICATIONS")) {
                this.y.launch("android.permission.POST_NOTIFICATIONS");
                return;
            }
            this.h();
        }
    }

    @Override  // net.daum.android.cafe.activity.init.b
    public final void onCreate(Bundle bundle0) {
        r r0 = r.Companion.installSplashScreen(this);
        super.onCreate(bundle0);
        r0.setKeepOnScreenCondition(new m(18));
        FlowKt.launchWithLifecycle$default(((InitViewModel)this.x.getValue()).getStartHomeEvent(), this, null, new InitActivity.initViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(((InitViewModel)this.x.getValue()).getShowToastEvent(), this, null, new InitActivity.initViewModel.2(this, null), 2, null);
        V.getInstance(this).enqueue(new B(AppStateLogRequest.class).build());
        CafeDownloadManager.Companion.newInstance(this).migrate();
        b0.INSTANCE.migrate();
        O.addCallback$default(this.getOnBackPressedDispatcher(), this, false, new bd.a(23), 2, null);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onStart() {
        ia.k.INSTANCE.skipLockScreenOnce();
        super.onStart();
    }
}

