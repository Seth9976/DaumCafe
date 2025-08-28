package net.daum.android.cafe.activity.cafe.home.base;

import Fa.W;
import U7.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.Y;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import m3.k;
import n1.c;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.home.FanCafeHomeDelegate;
import net.daum.android.cafe.activity.cafe.home.GeneralCafeHomeDelegate;
import net.daum.android.cafe.activity.cafe.home.d;
import net.daum.android.cafe.activity.webbrowser.WebBrowserActivity;
import net.daum.android.cafe.activity.webbrowser.WebBrowserType;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.model.CafeInfo;
import net.daum.android.cafe.model.PromotionWebview;
import net.daum.android.cafe.util.S;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.domain.model.CafeAsyncState;
import net.daum.android.cafe.v5.presentation.base.StatusBarType;
import net.daum.android.cafe.v5.presentation.base.i;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000E\n\u0002\b\u0006\b\u0007\u0018\u0000 =2\u00020\u0001:\u0001=B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\"\u001A\u00020#2\b\u0010$\u001A\u0004\u0018\u00010%H\u0016J$\u0010&\u001A\u00020\'2\u0006\u0010(\u001A\u00020)2\b\u0010*\u001A\u0004\u0018\u00010+2\b\u0010$\u001A\u0004\u0018\u00010%H\u0016J\u001A\u0010,\u001A\u00020#2\u0006\u0010-\u001A\u00020\'2\b\u0010$\u001A\u0004\u0018\u00010%H\u0016J\b\u0010.\u001A\u00020#H\u0002J\b\u0010/\u001A\u00020#H\u0002J\u0010\u00100\u001A\u00020#2\u0006\u00101\u001A\u00020\u001FH\u0002J\b\u00102\u001A\u00020#H\u0002J\b\u00103\u001A\u00020#H\u0002J\b\u00104\u001A\u00020#H\u0002J\b\u00105\u001A\u00020#H\u0002J\u001A\u00106\u001A\u00020#2\u0006\u00107\u001A\u0002082\b\u00109\u001A\u0004\u0018\u000108H\u0002J\b\u0010:\u001A\u00020#H\u0002J\b\u0010;\u001A\u00020#H\u0016J\b\u0010<\u001A\u00020#H\u0016R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u001A\u0010\u0010\u001A\u00020\u0011X\u0096\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082.\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u0018\u001A\u00020\u00198\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001A\u0010\u001B\"\u0004\b\u001C\u0010\u001DR\u0016\u0010\u001E\u001A\u0004\u0018\u00010\u001F8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b \u0010!\u00A8\u0006>"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "statusBarType", "Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;", "getStatusBarType", "()Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;", "setStatusBarType", "(Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;)V", "cafeHomeDelegate", "Lnet/daum/android/cafe/activity/cafe/home/CafeHomeDelegate;", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "cafeInfoModel", "Lnet/daum/android/cafe/model/CafeDataModel;", "getCafeInfoModel", "()Lnet/daum/android/cafe/model/CafeDataModel;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "checkFromSchemeAndStartActivity", "initCafeHomeDelegate", "checkPromotionAndLaunchWebView", "cafeDataModel", "initFragmentResultListener", "initOnClickListener", "initObserve", "onReachLimitedHeartCount", "onBoardChanged", "grpCode", "", "fldId", "requestRefresh", "onStart", "onStop", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class CafeHomeFragment extends o {
    public static final int $stable = 0;
    public static final String CAFE_HOME_START_TAB = "CAFE_HOME_START_TAB";
    public static final e Companion;
    public static final String TAG;
    public MainTabBarController mainTabBarController;
    public final l q;
    public final CafeHomeFragment.special..inlined.cafeViewModels.default.1 r;
    public StatusBarType s;
    public d t;
    public static final z[] u;

    static {
        CafeHomeFragment.u = new z[]{com.google.common.base.z.t(CafeHomeFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", 0)};
        CafeHomeFragment.Companion = new e(null);
        CafeHomeFragment.$stable = 8;
        String s = CafeHomeFragment.class.getName();
        A.checkNotNullExpressionValue(s, "getName(...)");
        CafeHomeFragment.TAG = s;
    }

    public CafeHomeFragment() {
        super();
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(O.class), new a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final O0 invoke() {
                return this.$this_activityViewModels.requireActivity().getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new a(this) {
            final a $extrasProducer;
            final J $this_activityViewModels;

            {
                this.$extrasProducer = a0;
                this.$this_activityViewModels = j0;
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
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new a() {
            final J $this_activityViewModels;

            {
                this.$this_activityViewModels = j0;
                super(0);
            }

            public final J0 invoke() {
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        net.daum.android.cafe.v5.presentation.base.O o0 = new net.daum.android.cafe.v5.presentation.base.O(this);
        this.r = new CafeHomeFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.s = StatusBarType.DARK_THEME_LIGHT_ICONS;
    }

    public static final void access$checkPromotionAndLaunchWebView(CafeHomeFragment cafeHomeFragment0, CafeDataModel cafeDataModel0) {
        cafeHomeFragment0.getClass();
        PromotionWebview promotionWebview0 = cafeDataModel0.getPromotionWebview();
        if(promotionWebview0 != null) {
            String s = promotionWebview0.getPermlink();
            WebBrowserType webBrowserType0 = promotionWebview0.getTypeForWebBrowser();
            if(S.Companion.getInstance().isEventOpenAllowed(s)) {
                androidx.fragment.app.O o0 = cafeHomeFragment0.requireActivity();
                A.checkNotNullExpressionValue(o0, "requireActivity(...)");
                WebBrowserActivity.Companion.intent(o0).url(s).type(webBrowserType0).start();
            }
        }
    }

    public static final d access$getCafeHomeDelegate$p(CafeHomeFragment cafeHomeFragment0) {
        return cafeHomeFragment0.t;
    }

    public static final void access$onReachLimitedHeartCount(CafeHomeFragment cafeHomeFragment0) {
        CafeDataModel cafeDataModel0 = (CafeDataModel)((CafeAsyncState)((i)cafeHomeFragment0.m().getCafeInfoFlow()).getValue()).invoke();
        if(cafeDataModel0 != null && cafeDataModel0.isGuest()) {
            x0.showToast(cafeHomeFragment0.getContext(), Z0.CafeHomeView_fancafe_cheerup_reach_limited_guest_toast);
        }
    }

    public final MainTabBarController getMainTabBarController() {
        MainTabBarController mainTabBarController0 = this.mainTabBarController;
        if(mainTabBarController0 != null) {
            return mainTabBarController0;
        }
        A.throwUninitializedPropertyAccessException("mainTabBarController");
        return null;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public StatusBarType getStatusBarType() {
        return this.s;
    }

    public final O m() {
        return (O)this.q.getValue();
    }

    public final CafeHomeViewModel n() {
        return (CafeHomeViewModel)this.r.getValue(this, CafeHomeFragment.u[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        GeneralCafeHomeDelegate generalCafeHomeDelegate0;
        super.onCreate(bundle0);
        CafeDataModel cafeDataModel0 = (CafeDataModel)((CafeAsyncState)((i)this.m().getCafeInfoFlow()).getValue()).invoke();
        if(cafeDataModel0 == null) {
            generalCafeHomeDelegate0 = new GeneralCafeHomeDelegate(this, this.getMainTabBarController());
        }
        else {
            CafeInfo cafeInfo0 = cafeDataModel0.getCafeInfo();
            generalCafeHomeDelegate0 = cafeInfo0 == null || !cafeInfo0.useCheerWidget() ? new GeneralCafeHomeDelegate(this, this.getMainTabBarController()) : new FanCafeHomeDelegate(this, this.getMainTabBarController());
        }
        this.t = generalCafeHomeDelegate0;
        Bundle bundle1 = this.getArguments();
        boolean z = false;
        if((bundle1 == null ? false : bundle1.getBoolean("WRITEFROMSCHEME"))) {
            this.m().onRequestWriteFromScheme();
        }
        else {
            Bundle bundle2 = this.getArguments();
            if(bundle2 != null) {
                z = bundle2.getBoolean("JOINFROMSCHEME");
            }
            if(z) {
                this.m().onRequestJoinFromScheme();
            }
        }
        String s = this.m().getGrpCode();
        if(s != null) {
            this.n().visitHome(s);
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        d d0 = this.t;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("cafeHomeDelegate");
            d0 = null;
        }
        return d0.onCreateView(layoutInflater0);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public void onStart() {
        super.onStart();
        androidx.fragment.app.O o0 = this.getActivity();
        CafeActivity cafeActivity0 = o0 instanceof CafeActivity ? ((CafeActivity)o0) : null;
        if(cafeActivity0 != null) {
            cafeActivity0.setStatusBarFullScreen();
        }
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public void onStop() {
        androidx.fragment.app.O o0 = this.getActivity();
        CafeActivity cafeActivity0 = o0 instanceof CafeActivity ? ((CafeActivity)o0) : null;
        if(cafeActivity0 != null) {
            cafeActivity0.clearStatusBarFullScreen();
        }
        super.onStop();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        d d0 = this.t;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("cafeHomeDelegate");
            d0 = null;
        }
        d0.onViewCreated(view0);
        Y.setFragmentResultListener(this, "CAFE_ARTICLE_VIEW_REQUEST_KEY", new W(this, 4));
        d d1 = this.t;
        if(d1 == null) {
            A.throwUninitializedPropertyAccessException("cafeHomeDelegate");
            d1 = null;
        }
        d1.setOnClickNavigationBarMenuListener(new Bb.c(this, 15));
        d1.setOnClickNavigationBarTitleListener(new k(this, 7));
        d1.setOnClickTabBarButtonListener(new net.daum.android.cafe.activity.cafe.home.base.d(this, 0));
        FlowKt.launchWithLifecycle$default(this.m().getCheckPromotionAndLaunchWebViewEvent(), this, null, new CafeHomeFragment.initObserve.1(this, null), 2, null);
        this.m().getCafeHomeBoardChangedEvent().observe(this.getViewLifecycleOwner(), new h(new net.daum.android.cafe.activity.cafe.home.base.d(this, 1)));
        this.m().getRequestRefreshListEvent().observe(this.getViewLifecycleOwner(), new h(new net.daum.android.cafe.activity.cafe.home.base.d(this, 2)));
        FlowKt.launchWithLifecycle$default(this.n().getCafeHomeEvent(), this, null, new CafeHomeFragment.initObserve.4(this, null), 2, null);
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public void setStatusBarType(StatusBarType statusBarType0) {
        A.checkNotNullParameter(statusBarType0, "<set-?>");
        this.s = statusBarType0;
    }
}

