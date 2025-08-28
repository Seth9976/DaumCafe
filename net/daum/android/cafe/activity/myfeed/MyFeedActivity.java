package net.daum.android.cafe.activity.myfeed;

import Ib.h;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import m3.k;
import net.daum.android.cafe.activity.cafe.menu.view.a;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.f0;
import net.daum.android.cafe.v5.di.components.homemain.d;
import net.daum.android.cafe.v5.di.components.homemain.f;
import net.daum.android.cafe.v5.di.components.homemain.g;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001CH\u0014J\b\u0010\u001D\u001A\u00020\u001AH\u0002J\b\u0010\u001E\u001A\u00020\u001AH\u0014J\u0010\u0010\u001F\u001A\u00020\u001A2\u0006\u0010 \u001A\u00020!H\u0014R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R$\u0010\u0006\u001A\u00020\u00078\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b\b\u0010\u0003\u001A\u0004\b\t\u0010\n\"\u0004\b\u000B\u0010\fR\u001B\u0010\r\u001A\u00020\u000E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\u000F\u0010\u0010R\u001E\u0010\u0013\u001A\u00020\u00148\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/MyFeedActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "binding", "Lnet/daum/android/cafe/databinding/ActivityMyFeedBinding;", "viewModelStoreOwner", "Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;", "getViewModelStoreOwner$annotations", "getViewModelStoreOwner", "()Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;", "setViewModelStoreOwner", "(Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;)V", "viewModel", "Lnet/daum/android/cafe/activity/myfeed/MyFeedViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/myfeed/MyFeedViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "onStart", "onNewIntent", "intent", "Landroid/content/Intent;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyFeedActivity extends c {
    public static final int $stable;
    public static final e Companion;
    public MainTabBarController mainTabBarController;
    public d viewModelStoreOwner;
    public h x;
    public final net.daum.android.cafe.activity.myfeed.h y;
    public static final z[] z;

    static {
        MyFeedActivity.z = new z[]{com.google.common.base.z.t(MyFeedActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/myfeed/MyFeedViewModel;", 0)};
        MyFeedActivity.Companion = new e(null);
        MyFeedActivity.$stable = 8;
    }

    public MyFeedActivity() {
        super();
        a a0 = new a(this, 4);
        f f0 = new f(this);
        g g0 = new g(a0);
        this.y = new net.daum.android.cafe.activity.myfeed.h(new Ref.ObjectRef(), g0, null, f0, null, this);
    }

    public static final h access$getBinding$p(MyFeedActivity myFeedActivity0) {
        return myFeedActivity0.x;
    }

    public final MainTabBarController getMainTabBarController() {
        MainTabBarController mainTabBarController0 = this.mainTabBarController;
        if(mainTabBarController0 != null) {
            return mainTabBarController0;
        }
        A.throwUninitializedPropertyAccessException("mainTabBarController");
        return null;
    }

    public final d getViewModelStoreOwner() {
        d d0 = this.viewModelStoreOwner;
        if(d0 != null) {
            return d0;
        }
        A.throwUninitializedPropertyAccessException("viewModelStoreOwner");
        return null;
    }

    public static void getViewModelStoreOwner$annotations() {
    }

    @Override  // net.daum.android.cafe.activity.myfeed.c
    public final void onCreate(Bundle bundle0) {
        Window window0 = this.getWindow();
        A.checkNotNullExpressionValue(window0, "getWindow(...)");
        f0.setStatusBarFullScreen(window0, true);
        super.onCreate(bundle0);
        h h0 = h.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(h0, "inflate(...)");
        this.x = h0;
        if(h0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            h0 = null;
        }
        this.setContentView(h0.getRoot());
        h h1 = this.x;
        if(h1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            h1 = null;
        }
        k k0 = new k(this, 17);
        h1.mainTabBar.setButtonClickHandler(k0);
        FlowKt.launchWithLifecycle$default(this.getMainTabBarController().getStateFlow(), this, null, new MyFeedActivity.initView.2(this, null), 2, null);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onNewIntent(Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        super.onNewIntent(intent0);
        ((MyFeedViewModel)this.y.getValue(this, MyFeedActivity.z[0])).onNewIntent(intent0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onStart() {
        super.onStart();
        ((MyFeedViewModel)this.y.getValue(this, MyFeedActivity.z[0])).onStart();
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }

    public final void setViewModelStoreOwner(d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.viewModelStoreOwner = d0;
    }
}

