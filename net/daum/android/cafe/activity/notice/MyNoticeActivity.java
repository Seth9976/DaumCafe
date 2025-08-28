package net.daum.android.cafe.activity.notice;

import Ib.i;
import U7.a;
import android.content.Intent;
import android.os.Bundle;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.fragment.app.A0;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import m3.k;
import n1.c;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.f0;
import net.daum.android.cafe.extension.y;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.model.push.NotiData;
import net.daum.android.cafe.util.p;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;

@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \"2\u00020\u0001:\u0001\"B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0012\u001A\u00020\u00132\u0006\u0010\u0014\u001A\u00020\u0015H\u0016J\u0012\u0010\u0016\u001A\u00020\u00132\b\u0010\u0017\u001A\u0004\u0018\u00010\u0018H\u0014J\b\u0010\u0019\u001A\u00020\u0013H\u0002J\"\u0010\u001A\u001A\u00020\u00132\u0006\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001C2\b\u0010\u001E\u001A\u0004\u0018\u00010\u001FH\u0014J\u0010\u0010 \u001A\u00020\u00132\u0006\u0010\u001E\u001A\u00020\u001FH\u0002J\b\u0010!\u001A\u00020\u0013H\u0002R\u000E\u0010\u0004\u001A\u00020\u0005X\u0082.¢\u0006\u0002\n\u0000R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u001E\u0010\f\u001A\u00020\r8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u000E\u0010\u000F\"\u0004\b\u0010\u0010\u0011¨\u0006#"}, d2 = {"Lnet/daum/android/cafe/activity/notice/MyNoticeActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "<init>", "()V", "binding", "Lnet/daum/android/cafe/databinding/ActivityMyNoticeBinding;", "viewModel", "Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "onReceiveNotification", "", "notiData", "Lnet/daum/android/cafe/model/push/NotiData;", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "initView", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "startCafeActivity", "reloadCurrentList", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyNoticeActivity extends b {
    public static final int $stable;
    public static final g Companion;
    public MainTabBarController mainTabBarController;
    public i x;
    public final ViewModelLazy y;

    static {
        MyNoticeActivity.Companion = new g(null);
        MyNoticeActivity.$stable = 8;
    }

    public MyNoticeActivity() {
        super();
        net.daum.android.cafe.activity.notice.MyNoticeActivity.special..inlined.viewModels.default.1 myNoticeActivity$special$$inlined$viewModels$default$10 = new a() {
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
        this.y = new ViewModelLazy(G.getOrCreateKotlinClass(MyNoticeViewModel.class), new a() {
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
        }, myNoticeActivity$special$$inlined$viewModels$default$10, new a(this) {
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
    }

    public static final i access$getBinding$p(MyNoticeActivity myNoticeActivity0) {
        return myNoticeActivity0.x;
    }

    public final MainTabBarController getMainTabBarController() {
        MainTabBarController mainTabBarController0 = this.mainTabBarController;
        if(mainTabBarController0 != null) {
            return mainTabBarController0;
        }
        A.throwUninitializedPropertyAccessException("mainTabBarController");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        J j0;
        super.onActivityResult(v, v1, intent0);
        switch(v1) {
            case -1: {
                if(v == RequestCode.COMMENT_ACTIVITY.getCode() && intent0 != null) {
                    ArticleInfo articleInfo0 = (ArticleInfo)y.getSerializableExtraCompat(intent0, "return_article_info", ArticleInfo.class);
                    if(articleInfo0 != null) {
                        if(p.isMemo(articleInfo0.getMode())) {
                            CafeActivity.Companion.startCafeActivityForMemo(this, articleInfo0);
                            return;
                        }
                        CafeActivity.Companion.startCafeActivity(this, articleInfo0.getGrpcode(), articleInfo0.getFldid(), articleInfo0.getDataid());
                        return;
                    }
                }
                break;
            }
            case 0: {
                if(intent0 != null && intent0.getBooleanExtra("RELOAD_ARTICLE_LIST", false)) {
                    A0 a00 = this.getSupportFragmentManager();
                    A.checkNotNullExpressionValue(a00, "getSupportFragmentManager(...)");
                    int v2 = a00.getBackStackEntryCount();
                    if(v2 > 0) {
                        j0 = a00.findFragmentByTag(((androidx.fragment.app.a)a00.getBackStackEntryAt(v2 - 1)).getName());
                    }
                    else {
                        if(a00.getFragments().size() > 0) {
                            List list0 = a00.getFragments();
                            A.checkNotNullExpressionValue(list0, "getFragments(...)");
                            int v3 = list0.size() - 1;
                            if(v3 >= 0) {
                                while(true) {
                                    if(list0.get(v3) != null) {
                                        j0 = (J)list0.get(v3);
                                        goto label_30;
                                    }
                                    if(v3 - 1 < 0) {
                                        break;
                                    }
                                    --v3;
                                }
                            }
                        }
                        j0 = null;
                    }
                label_30:
                    if(j0 instanceof MyNoticeFragment) {
                        ((MyNoticeFragment)j0).requestRefresh();
                        return;
                    }
                }
                break;
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.b
    public final void onCreate(Bundle bundle0) {
        Window window0 = this.getWindow();
        A.checkNotNullExpressionValue(window0, "getWindow(...)");
        f0.setStatusBarFullScreen(window0, true);
        super.onCreate(bundle0);
        i i0 = i.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(i0, "inflate(...)");
        this.x = i0;
        if(i0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i0 = null;
        }
        this.setContentView(i0.getRoot());
        i i1 = this.x;
        if(i1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            i1 = null;
        }
        k k0 = new k(this, 20);
        i1.mainTabBar.setButtonClickHandler(k0);
        FlowKt.launchWithLifecycle$default(this.getMainTabBarController().getStateFlow(), this, null, new MyNoticeActivity.initView.2(this, null), 2, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity
    public void onReceiveNotification(NotiData notiData0) {
        A.checkNotNullParameter(notiData0, "notiData");
        ((MyNoticeViewModel)this.y.getValue()).onNotificationReceived(notiData0);
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }
}

