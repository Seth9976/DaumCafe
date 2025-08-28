package net.daum.android.cafe.activity.homemain;

import Ib.f;
import U7.a;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.Window;
import androidx.activity.ComponentActivity;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.ViewModelLazy;
import androidx.navigation.NavController;
import androidx.navigation.U;
import androidx.navigation.fragment.NavHostFragment;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.t;
import kotlin.text.M;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.CafeFragmentType;
import net.daum.android.cafe.activity.notice.MyNoticeTab;
import net.daum.android.cafe.activity.notice.MyNoticeViewModel;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.K;
import net.daum.android.cafe.extension.c0;
import net.daum.android.cafe.extension.f0;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.model.AndroidVersionInfo;
import net.daum.android.cafe.model.ArticleInfo;
import net.daum.android.cafe.model.InitInfo;
import net.daum.android.cafe.model.push.NotiData;
import net.daum.android.cafe.util.UpdateUtils;
import net.daum.android.cafe.util.setting.MyCafeTab;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.t0;
import net.daum.android.cafe.v5.di.components.homemain.c;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.screen.drawer.b;
import net.daum.android.cafe.v5.presentation.screen.ocafe.OcafeViewModel;
import net.daum.android.cafe.v5.presentation.screen.ocafe.y;
import net.daum.android.cafe.v5.presentation.screen.otable.OcafeFavoriteEventHandler;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;

@Metadata(d1 = {"\u0000\u00AE\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u000B\b\u0007\u0018\u0000 q2\u00020\u00012\u00020\u0002:\u0002pqB\u0007\u00A2\u0006\u0004\b\u0003\u0010\u0004J\u0012\u0010>\u001A\u00020?2\b\u0010@\u001A\u0004\u0018\u00010AH\u0014J\b\u0010B\u001A\u00020?H\u0014J\b\u0010C\u001A\u00020?H\u0014J\u0010\u0010D\u001A\u00020?2\u0006\u0010E\u001A\u00020FH\u0016J\b\u0010G\u001A\u00020?H\u0002J\b\u0010H\u001A\u00020?H\u0002J\b\u0010I\u001A\u00020?H\u0002J\u0010\u0010J\u001A\u00020?2\u0006\u0010K\u001A\u00020LH\u0002J\b\u0010M\u001A\u00020?H\u0002J\b\u0010N\u001A\u00020?H\u0002J\b\u0010O\u001A\u00020?H\u0002J\b\u0010P\u001A\u00020?H\u0002J\"\u0010Q\u001A\u00020?2\u0006\u0010R\u001A\u00020\u001B2\u0006\u0010S\u001A\u00020\u001B2\b\u0010T\u001A\u0004\u0018\u00010UH\u0016J\u001C\u0010V\u001A\u00020?2\u0006\u0010K\u001A\u00020L2\n\b\u0002\u0010W\u001A\u0004\u0018\u00010AH\u0002J\u001C\u0010X\u001A\u00020?2\u0006\u0010Y\u001A\u00020L2\n\b\u0002\u0010W\u001A\u0004\u0018\u00010AH\u0002J\b\u0010Z\u001A\u00020?H\u0002J4\u0010[\u001A\u00020?2\u0006\u0010K\u001A\u00020L2\n\b\u0002\u0010\\\u001A\u0004\u0018\u00010]2\n\b\u0002\u0010^\u001A\u0004\u0018\u00010_2\n\b\u0002\u0010`\u001A\u0004\u0018\u00010aH\u0002J4\u0010b\u001A\u00020?2\u0006\u0010K\u001A\u00020L2\n\b\u0002\u0010\\\u001A\u0004\u0018\u00010]2\n\b\u0002\u0010^\u001A\u0004\u0018\u00010_2\n\b\u0002\u0010`\u001A\u0004\u0018\u00010aH\u0002J\u0010\u0010c\u001A\u00020?2\u0006\u0010d\u001A\u00020UH\u0014J&\u0010e\u001A\u00020?2\b\u0010f\u001A\u0004\u0018\u00010g2\b\u0010h\u001A\u0004\u0018\u00010g2\b\u0010i\u001A\u0004\u0018\u00010gH\u0002J\u001A\u0010j\u001A\u00020?2\u0006\u0010R\u001A\u00020\u001B2\b\u0010T\u001A\u0004\u0018\u00010UH\u0002J\u0010\u0010k\u001A\u00020?2\u0006\u0010l\u001A\u00020\u001BH\u0016J\u0010\u0010m\u001A\u00020?2\u0006\u0010l\u001A\u00020\u001BH\u0016J\u0010\u0010n\u001A\u00020?2\u0006\u0010o\u001A\u00020\u001BH\u0016R\u001B\u0010\u0005\u001A\u00020\u00068BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\t\u0010\n\u001A\u0004\b\u0007\u0010\bR\u001B\u0010\u000B\u001A\u00020\f8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000F\u0010\n\u001A\u0004\b\r\u0010\u000ER\u001B\u0010\u0010\u001A\u00020\u00118BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0014\u0010\n\u001A\u0004\b\u0012\u0010\u0013R\u001B\u0010\u0015\u001A\u00020\u00168BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0019\u0010\n\u001A\u0004\b\u0017\u0010\u0018R\u000E\u0010\u001A\u001A\u00020\u001BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001C\u001A\u00020\u001DX\u0082.\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u001E\u001A\u00020\u001F8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#R\u001E\u0010$\u001A\u00020%8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b&\u0010\'\"\u0004\b(\u0010)R\u001E\u0010*\u001A\u00020+8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b,\u0010-\"\u0004\b.\u0010/R\u001E\u00100\u001A\u0002018\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b2\u00103\"\u0004\b4\u00105R\u0016\u00106\u001A\u0004\u0018\u0001078BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b8\u00109R\u0011\u0010:\u001A\u00020;8F\u00A2\u0006\u0006\u001A\u0004\b<\u0010=\u00A8\u0006r"}, d2 = {"Lnet/daum/android/cafe/activity/homemain/HomeMainActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "Lnet/daum/android/cafe/v5/presentation/screen/drawer/DrawerController;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/homemain/HomeMainActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/homemain/HomeMainActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "ocafeViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeViewModel;", "getOcafeViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeViewModel;", "ocafeViewModel$delegate", "notificationViewModel", "Lnet/daum/android/cafe/activity/homemain/NotificationIntentViewModel;", "getNotificationViewModel", "()Lnet/daum/android/cafe/activity/homemain/NotificationIntentViewModel;", "notificationViewModel$delegate", "myNoticeViewModel", "Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "getMyNoticeViewModel", "()Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "myNoticeViewModel$delegate", "fragmentContainerId", "", "binding", "Lnet/daum/android/cafe/databinding/ActivityHomeMainBinding;", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "ocafeFavoriteEventHandler", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteEventHandler;", "getOcafeFavoriteEventHandler", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteEventHandler;", "setOcafeFavoriteEventHandler", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/OcafeFavoriteEventHandler;)V", "userStatusEventCollector", "Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "getUserStatusEventCollector", "()Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;", "setUserStatusEventCollector", "(Lnet/daum/android/cafe/v5/presentation/screen/ocafe/OcafeUserStatusEventCollector;)V", "homeMainComponentManager", "Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainComponentManager;", "getHomeMainComponentManager", "()Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainComponentManager;", "setHomeMainComponentManager", "(Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainComponentManager;)V", "navController", "Landroidx/navigation/NavController;", "getNavController", "()Landroidx/navigation/NavController;", "drawerLayout", "Landroidx/drawerlayout/widget/DrawerLayout;", "getDrawerLayout", "()Landroidx/drawerlayout/widget/DrawerLayout;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onStart", "onReceiveNotification", "notiData", "Lnet/daum/android/cafe/model/push/NotiData;", "observeViewModel", "initNavigation", "initUserStatusEventCollector", "onTabChanged", "tab", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/main/MainTab;", "initTabBadge", "initDrawer", "lockPopularDrawer", "lockOcafeDrawer", "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "navigateToTab", "bundle", "navigateToStartTab", "targetTab", "startHome", "changeStartTab", "uri", "Landroid/net/Uri;", "myCafeTab", "Lnet/daum/android/cafe/util/setting/MyCafeTab;", "noticeTab", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab;", "changeTab", "onNewIntent", "intent", "startCafeActivity", "grpcode", "", "fldId", "dataId", "legacyOnActivityResult", "closeDrawer", "drawerGravity", "openDrawer", "updateDrawer", "containerViewId", "IntentBuilder", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class HomeMainActivity extends h implements b {
    public static final int $stable = 0;
    public final ViewModelLazy A;
    public final int B;
    public f C;
    public static final m Companion = null;
    public static final String START_TYPE = "START_TYPE";
    public c homeMainComponentManager;
    public MainTabBarController mainTabBarController;
    public OcafeFavoriteEventHandler ocafeFavoriteEventHandler;
    public y userStatusEventCollector;
    public final ViewModelLazy x;
    public final ViewModelLazy y;
    public final ViewModelLazy z;

    static {
        HomeMainActivity.Companion = new m(null);
        HomeMainActivity.$stable = 8;
    }

    public HomeMainActivity() {
        super();
        net.daum.android.cafe.activity.homemain.HomeMainActivity.special..inlined.viewModels.default.1 homeMainActivity$special$$inlined$viewModels$default$10 = new a() {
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
        this.x = new ViewModelLazy(G.getOrCreateKotlinClass(HomeMainActivityViewModel.class), new a() {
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
        }, homeMainActivity$special$$inlined$viewModels$default$10, new a(this) {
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
        net.daum.android.cafe.activity.homemain.HomeMainActivity.special..inlined.viewModels.default.4 homeMainActivity$special$$inlined$viewModels$default$40 = new a() {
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
        this.y = new ViewModelLazy(G.getOrCreateKotlinClass(OcafeViewModel.class), new a() {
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
        }, homeMainActivity$special$$inlined$viewModels$default$40, new a(this) {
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
        net.daum.android.cafe.activity.homemain.HomeMainActivity.special..inlined.viewModels.default.7 homeMainActivity$special$$inlined$viewModels$default$70 = new a() {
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
        this.z = new ViewModelLazy(G.getOrCreateKotlinClass(F.class), new a() {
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
        }, homeMainActivity$special$$inlined$viewModels$default$70, new a(this) {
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
        net.daum.android.cafe.activity.homemain.HomeMainActivity.special..inlined.viewModels.default.10 homeMainActivity$special$$inlined$viewModels$default$100 = new a() {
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
        this.A = new ViewModelLazy(G.getOrCreateKotlinClass(MyNoticeViewModel.class), new a() {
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
        }, homeMainActivity$special$$inlined$viewModels$default$100, new a(this) {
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
        this.B = T0.content_view;
    }

    public static final OcafeViewModel access$getOcafeViewModel(HomeMainActivity homeMainActivity0) {
        return (OcafeViewModel)homeMainActivity0.y.getValue();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.drawer.b
    public void closeDrawer(int v) {
        f f0 = this.C;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f0 = null;
        }
        f0.drawerLayout.closeDrawer(v);
    }

    public final DrawerLayout getDrawerLayout() {
        f f0 = this.C;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f0 = null;
        }
        A.checkNotNullExpressionValue(f0.drawerLayout, "drawerLayout");
        return f0.drawerLayout;
    }

    public final c getHomeMainComponentManager() {
        c c0 = this.homeMainComponentManager;
        if(c0 != null) {
            return c0;
        }
        A.throwUninitializedPropertyAccessException("homeMainComponentManager");
        return null;
    }

    public final MainTabBarController getMainTabBarController() {
        MainTabBarController mainTabBarController0 = this.mainTabBarController;
        if(mainTabBarController0 != null) {
            return mainTabBarController0;
        }
        A.throwUninitializedPropertyAccessException("mainTabBarController");
        return null;
    }

    public final OcafeFavoriteEventHandler getOcafeFavoriteEventHandler() {
        OcafeFavoriteEventHandler ocafeFavoriteEventHandler0 = this.ocafeFavoriteEventHandler;
        if(ocafeFavoriteEventHandler0 != null) {
            return ocafeFavoriteEventHandler0;
        }
        A.throwUninitializedPropertyAccessException("ocafeFavoriteEventHandler");
        return null;
    }

    public final y getUserStatusEventCollector() {
        y y0 = this.userStatusEventCollector;
        if(y0 != null) {
            return y0;
        }
        A.throwUninitializedPropertyAccessException("userStatusEventCollector");
        return null;
    }

    public static void h(HomeMainActivity homeMainActivity0, MainTab mainTab0, Uri uri0, MyNoticeTab myNoticeTab0, int v) {
        homeMainActivity0.getClass();
        switch(o.$EnumSwitchMapping$0[mainTab0.ordinal()]) {
            case 1: 
            case 2: {
                homeMainActivity0.k(mainTab0, null);
                return;
            }
            case 3: {
                i i0 = new i(homeMainActivity0, mainTab0, null, 1);
                LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, homeMainActivity0, i0, null, 4, null);
                return;
            }
            case 4: {
                homeMainActivity0.k(mainTab0, androidx.core.os.f.bundleOf(new Pair[]{t.to("URI", ((v & 2) == 0 ? uri0 : null))}));
                return;
            }
            case 5: {
                j j0 = new j(homeMainActivity0, mainTab0, 1);
                LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, homeMainActivity0, j0, null, 4, null);
                return;
            }
            case 6: {
                k k0 = new k(homeMainActivity0, mainTab0, ((v & 8) == 0 ? myNoticeTab0 : null), 1);
                LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, homeMainActivity0, k0, null, 4, null);
                return;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final HomeMainActivityViewModel i() {
        return (HomeMainActivityViewModel)this.x.getValue();
    }

    public static final n intent(Context context0) {
        return HomeMainActivity.Companion.intent(context0);
    }

    public final NavController j() {
        J j0 = this.getSupportFragmentManager().findFragmentById(this.B);
        NavHostFragment navHostFragment0 = j0 instanceof NavHostFragment ? ((NavHostFragment)j0) : null;
        return navHostFragment0 == null ? null : navHostFragment0.getNavController();
    }

    public final void k(MainTab mainTab0, Bundle bundle0) {
        NavController navController0 = this.j();
        if(navController0 != null) {
            U u0 = new U();
            u0.setLaunchSingleTop(true);
            u0.setRestoreState(true);
            u0.setPopUpTo(navController0.getGraph().getStartDestinationId(), true, true);
            K.navigateSafely(navController0, mainTab0.getNavId(), bundle0, u0.build());
        }
    }

    public final void l(MainTab mainTab0, Bundle bundle0) {
        NavController navController0 = this.j();
        if(navController0 != null) {
            U u0 = new U();
            u0.setLaunchSingleTop(true);
            u0.setRestoreState(true);
            u0.setPopUpTo(this.i().getStartTab().getNavId(), false, true);
            K.navigateSafely(navController0, mainTab0.getNavId(), bundle0, u0.build());
        }
    }

    public final void m() {
        MainTab mainTab0 = this.i().getStartTab();
        B b0 = this.i().getStartType();
        if(b0 instanceof HomeMainStartType.UserSelectedTab) {
            MainTab mainTab1 = ((HomeMainStartType.UserSelectedTab)b0).getMainTab();
            MyCafeTab myCafeTab0 = ((HomeMainStartType.UserSelectedTab)b0).getMyCafeTab();
            Uri uri0 = ((HomeMainStartType.UserSelectedTab)b0).getUri();
            switch(o.$EnumSwitchMapping$0[mainTab1.ordinal()]) {
                case 1: 
                case 2: {
                    this.l(mainTab1, null);
                    return;
                }
                case 3: {
                    i i0 = new i(this, mainTab1, myCafeTab0, 0);
                    net.daum.android.cafe.activity.cafe.menu.view.a a0 = new net.daum.android.cafe.activity.cafe.menu.view.a(this, 3);
                    LoginFacade.INSTANCE.startLoginWithShowDialogWhenError(this, i0, a0);
                    return;
                }
                case 4: {
                    this.l(mainTab1, androidx.core.os.f.bundleOf(new Pair[]{t.to("URI", uri0)}));
                    return;
                }
                case 5: {
                    j j0 = new j(this, mainTab1, 0);
                    LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, this, j0, null, 4, null);
                    return;
                }
                case 6: {
                    k k0 = new k(this, mainTab1, null, 0);
                    LoginFacade.startLoginWithShowDialogWhenError$default(LoginFacade.INSTANCE, this, k0, null, 4, null);
                    return;
                }
                default: {
                    throw new NoWhenBranchMatchedException();
                }
            }
        }
        if(b0 instanceof HomeMainStartType.Shortcut) {
            t0.takeShortcut(this, ((HomeMainStartType.Shortcut)b0).getGrpCode());
            HomeMainActivity.h(this, mainTab0, null, null, 14);
            return;
        }
        if(b0 instanceof HomeMainStartType.Scheme) {
            yc.f f0 = yc.f.getCafeScheme(((HomeMainStartType.Scheme)b0).getUri());
            A.checkNotNullExpressionValue(f0, "getCafeScheme(...)");
            if(f0 instanceof yc.B) {
                mainTab0 = ((yc.B)f0).getStartTab();
            }
            HomeMainActivity.h(this, mainTab0, ((HomeMainStartType.Scheme)b0).getUri(), null, 12);
            f0.startActivityByScheme(this);
            return;
        }
        ViewModelLazy viewModelLazy0 = this.z;
        if(((F)viewModelLazy0.getValue()).getFromNotification()) {
            HomeMainActivity.h(this, ((F)viewModelLazy0.getValue()).getMainTab(), null, ((F)viewModelLazy0.getValue()).getNoticeTab(), 6);
            D.invoke$default(new D(), this, ((F)viewModelLazy0.getValue()), null, 4, null);
            return;
        }
        HomeMainActivity.h(this, mainTab0, null, null, 14);
    }

    public static final Intent newIntentForScheme(Context context0, Uri uri0) {
        return HomeMainActivity.Companion.newIntentForScheme(context0, uri0);
    }

    public static final Intent newIntentForShortcut(Context context0, String s, int v) {
        return HomeMainActivity.Companion.newIntentForShortcut(context0, s, v);
    }

    public static final Intent newIntentForUserSelectedTab(Context context0, MainTab mainTab0, MyCafeTab myCafeTab0, Uri uri0) {
        return HomeMainActivity.Companion.newIntentForUserSelectedTab(context0, mainTab0, myCafeTab0, uri0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public void onActivityResult(int v, int v1, Intent intent0) {
        super.onActivityResult(v, v1, intent0);
        if(v1 == -1 && v == RequestCode.COMMENT_ACTIVITY.getCode()) {
            ArticleInfo articleInfo0 = intent0 == null ? null : ((ArticleInfo)net.daum.android.cafe.extension.y.getSerializableExtraCompat(intent0, "return_article_info", ArticleInfo.class));
            if(articleInfo0 != null) {
                CafeActivity.Companion.intent(this).flags(0x10000000).startFragment(CafeFragmentType.ARTICLE).grpCode(articleInfo0.getGrpcode()).fldId(articleInfo0.getFldid()).dataId(articleInfo0.getDataid()).start();
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.homemain.h
    public final void onCreate(Bundle bundle0) {
        Window window0 = this.getWindow();
        A.checkNotNullExpressionValue(window0, "getWindow(...)");
        f0.setStatusBarFullScreen(window0, true);
        super.onCreate(bundle0);
        f f0 = f.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(f0, "inflate(...)");
        this.C = f0;
        this.getHomeMainComponentManager().rebuildComponent();
        f f1 = this.C;
        if(f1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f1 = null;
        }
        this.setContentView(f1.getRoot());
        InitInfo initInfo0 = SettingManager.getInitInfoObjectSync();
        if(initInfo0 != null) {
            AndroidVersionInfo androidVersionInfo0 = initInfo0.getAndroidVersionInfo();
            if(androidVersionInfo0 != null) {
                String s = androidVersionInfo0.getLastestVersionCode();
                if(s != null) {
                    Integer integer0 = M.toIntOrNull(s);
                    if(integer0 != null) {
                        int v = integer0.intValue();
                        if(UpdateUtils.INSTANCE.isNeedUpdate(v) && SettingManager.getAppLatestVersionCode() < v) {
                            this.getMainTabBarController().setBadgeOn(MainTab.HOME, true);
                            SettingManager.setSettingBadgeOn(true);
                            SettingManager.setAppLatestVersionCode(v);
                        }
                    }
                }
            }
        }
        f f2 = this.C;
        if(f2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f2 = null;
        }
        f2.drawerLayout.setDrawerLockMode(1, 0x800003);
        f f3 = this.C;
        if(f3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f3 = null;
        }
        f3.drawerLayout.setDrawerLockMode(1, 0x800005);
        f f4 = this.C;
        if(f4 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f4 = null;
        }
        p p0 = new p(this);
        f4.drawerLayout.addDrawerListener(p0);
        NavController navController0 = this.j();
        if(navController0 != null) {
            navController0.addOnDestinationChangedListener(new l(this));
        }
        f f5 = this.C;
        if(f5 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f5 = null;
        }
        m3.k k0 = new m3.k(this, 15);
        f5.mainTabBar.setButtonClickHandler(k0);
        this.getUserStatusEventCollector().setListener(new q(this));
        FlowKt.launchWithLifecycle$default(this.getMainTabBarController().getStateFlow(), this, null, new HomeMainActivity.observeViewModel.1(this, null), 2, null);
        kotlinx.coroutines.l.launch$default(androidx.lifecycle.G.getLifecycleScope(this), null, null, new HomeMainActivity.observeViewModel.2(this, null), 3, null);
        FlowKt.launchWithLifecycle$default(this.i().getPopularEvent(), this, null, new HomeMainActivity.observeViewModel.3(this, null), 2, null);
        if(bundle0 == null) {
            this.m();
        }
    }

    @Override  // net.daum.android.cafe.activity.homemain.h
    public final void onDestroy() {
        super.onDestroy();
        this.getHomeMainComponentManager().clear();
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onNewIntent(Intent intent0) {
        A.checkNotNullParameter(intent0, "intent");
        super.onNewIntent(intent0);
        c0.updateHandleToBundle(this.i(), intent0.getExtras());
        c0.updateHandleToBundle(((F)this.z.getValue()), intent0.getExtras());
        this.m();
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity
    public void onReceiveNotification(NotiData notiData0) {
        A.checkNotNullParameter(notiData0, "notiData");
        ((MyNoticeViewModel)this.A.getValue()).onNotificationReceived(notiData0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onStart() {
        super.onStart();
        this.i().myFeedEvent(net.daum.android.cafe.activity.myfeed.l.INSTANCE);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.drawer.b
    public void openDrawer(int v) {
        f f0 = this.C;
        if(f0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            f0 = null;
        }
        f0.drawerLayout.openDrawer(v);
    }

    public final void setHomeMainComponentManager(c c0) {
        A.checkNotNullParameter(c0, "<set-?>");
        this.homeMainComponentManager = c0;
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }

    public final void setOcafeFavoriteEventHandler(OcafeFavoriteEventHandler ocafeFavoriteEventHandler0) {
        A.checkNotNullParameter(ocafeFavoriteEventHandler0, "<set-?>");
        this.ocafeFavoriteEventHandler = ocafeFavoriteEventHandler0;
    }

    public final void setUserStatusEventCollector(y y0) {
        A.checkNotNullParameter(y0, "<set-?>");
        this.userStatusEventCollector = y0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.drawer.b
    public void updateDrawer(int v) {
        if(v == T0.drawer_right_ocafe) {
            this.i().event(e.INSTANCE);
        }
    }
}

