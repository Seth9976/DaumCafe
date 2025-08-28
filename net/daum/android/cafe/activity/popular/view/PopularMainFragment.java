package net.daum.android.cafe.activity.popular.view;

import H5.d;
import H5.h;
import Ib.M0;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.LinkProperties;
import android.net.Network;
import android.net.NetworkCapabilities;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup;
import android.widget.FrameLayout.LayoutParams;
import android.widget.ImageView;
import android.widget.Toast;
import androidx.compose.ui.contentcapture.a;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.fragment.app.Q0;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.navigation.fragment.g;
import java.util.Map;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.z;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.articleview.article.ArticleViewFragment;
import net.daum.android.cafe.activity.homemain.HomeMainActivity;
import net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel;
import net.daum.android.cafe.activity.popular.usecase.e;
import net.daum.android.cafe.activity.popular.view.popularpageselect.PopularPageSelectFragment;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.article.ArticleMeta;
import net.daum.android.cafe.model.popular.PopularCategoryType;
import net.daum.android.cafe.util.Y;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.util.s;
import net.daum.android.cafe.util.setting.DataStoreManager;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.v5.presentation.base.StatusBarType;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import q0.f;

@Metadata(d1 = {"\u0000\u00AA\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u0003\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000E\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 `2\u00020\u0001:\u0001`B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J$\u00102\u001A\u00020\u001D2\u0006\u00103\u001A\u0002042\b\u00105\u001A\u0004\u0018\u0001062\b\u00107\u001A\u0004\u0018\u000108H\u0016J\u001A\u00109\u001A\u00020:2\u0006\u0010;\u001A\u00020\u001D2\b\u00107\u001A\u0004\u0018\u000108H\u0016J\b\u0010<\u001A\u00020:H\u0002J\u0010\u0010=\u001A\u00020:2\u0006\u0010>\u001A\u00020?H\u0002J\u0010\u0010@\u001A\u00020:2\u0006\u0010A\u001A\u00020\u001DH\u0002J\b\u0010B\u001A\u00020:H\u0016J\b\u0010C\u001A\u00020:H\u0002J\b\u0010D\u001A\u00020:H\u0002J\b\u0010E\u001A\u00020:H\u0002J\b\u0010F\u001A\u00020:H\u0002J\b\u0010G\u001A\u00020:H\u0002J\b\u0010L\u001A\u00020:H\u0002J\u0010\u0010M\u001A\u00020:2\u0006\u0010N\u001A\u00020OH\u0002J\u0010\u0010P\u001A\u00020:2\u0006\u0010Q\u001A\u00020RH\u0002J\u000E\u0010S\u001A\u00020:2\u0006\u0010T\u001A\u00020UJ\b\u0010V\u001A\u00020:H\u0002J\b\u0010W\u001A\u00020:H\u0002J\b\u0010X\u001A\u00020:H\u0002J\u0016\u0010Y\u001A\u00020:2\u0006\u0010Z\u001A\u00020[2\u0006\u0010\\\u001A\u00020]J\u0006\u0010^\u001A\u00020:J\b\u0010_\u001A\u00020!H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\t\u001A\u0004\b\f\u0010\rR+\u0010\u0011\u001A\u00020\u00102\u0006\u0010\u000F\u001A\u00020\u00108B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u001A\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u0010\u0010\u0018\u001A\u0004\u0018\u00010\u0019X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001A\u001A\u00020\u001BX\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001C\u001A\u00020\u001DX\u0082.\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u001E\u001A\u0004\u0018\u00010\u001FX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010 \u001A\u0004\u0018\u00010!X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001A\u0010\"\u001A\u00020#X\u0096\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b$\u0010%\"\u0004\b&\u0010\'R\u001E\u0010(\u001A\u00020)8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b*\u0010+\"\u0004\b,\u0010-R\u0014\u0010.\u001A\u00020/X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b0\u00101R\u0016\u0010H\u001A\u0004\u0018\u00010I8CX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bJ\u0010K\u00A8\u0006a"}, d2 = {"Lnet/daum/android/cafe/activity/popular/view/PopularMainFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/homemain/HomeMainActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/homemain/HomeMainActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/popular/view/PopularFragmentViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/popular/view/PopularFragmentViewModel;", "viewModel$delegate", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentPopularListCollapsinglayoutAndViewpagerBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentPopularListCollapsinglayoutAndViewpagerBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentPopularListCollapsinglayoutAndViewpagerBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "pagerAdapter", "Lnet/daum/android/cafe/util/CafeFragmentStateAdapter;", "pageSelectButton", "Landroid/widget/ImageView;", "toolbarBlocker", "Landroid/view/View;", "toast", "Landroid/widget/Toast;", "errorLayout", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayout;", "statusBarType", "Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;", "getStatusBarType", "()Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;", "setStatusBarType", "(Lnet/daum/android/cafe/v5/presentation/base/StatusBarType;)V", "adLoaders", "Lnet/daum/android/cafe/activity/popular/usecase/PopularAdLoader;", "getAdLoaders", "()Lnet/daum/android/cafe/activity/popular/usecase/PopularAdLoader;", "setAdLoaders", "(Lnet/daum/android/cafe/activity/popular/usecase/PopularAdLoader;)V", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreateView", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "observeViewModel", "sendNetworkDebugInfo", "e", "", "initToolbar", "root", "onResume", "refreshDailyList", "showGuideLayout", "setPageChangeEventListeners", "setOnClickEvent", "setNaviDrawer", "popularPageSelectFragment", "Lnet/daum/android/cafe/activity/popular/view/popularpageselect/PopularPageSelectFragment;", "getPopularPageSelectFragment", "()Lnet/daum/android/cafe/activity/popular/view/popularpageselect/PopularPageSelectFragment;", "popularFragmentPVwithQuery", "openArticleView", "articleMeta", "Lnet/daum/android/cafe/model/article/ArticleMeta;", "movePageTo", "pagePosition", "", "showToast", "s", "", "scrollToTop", "showPopularPageSelectFragment", "checkIntent", "showErrorLayout", "errorLayoutType", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "onClickListener", "Landroid/view/View$OnClickListener;", "hideErrorLayout", "createErrorLayout", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PopularMainFragment extends c {
    public static final int $stable = 0;
    public static final z[] A = null;
    public static final net.daum.android.cafe.activity.popular.view.z Companion = null;
    public static final String POPULAR_LIST_SHOWN = "POPULAR_LIST_SHOWN";
    public static final String TAG = "PopularFragment";
    public e adLoaders;
    public final l q;
    public final l r;
    public final i s;
    public s t;
    public ImageView u;
    public View v;
    public Toast w;
    public ErrorLayout x;
    public StatusBarType y;
    public final B z;

    static {
        PopularMainFragment.A = new z[]{a.z(PopularMainFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentPopularListCollapsinglayoutAndViewpagerBinding;", 0)};
        PopularMainFragment.Companion = new net.daum.android.cafe.activity.popular.view.z(null);
        PopularMainFragment.$stable = 8;
    }

    public PopularMainFragment() {
        super();
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(HomeMainActivityViewModel.class), new U7.a() {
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
        }, new U7.a(this) {
            final U7.a $extrasProducer;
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

            public final n1.c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    return c0 == null ? this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras() : c0;
                }
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelCreationExtras();
            }
        }, new U7.a() {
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
        net.daum.android.cafe.activity.popular.view.PopularMainFragment.special..inlined.viewModels.default.2 popularMainFragment$special$$inlined$viewModels$default$20 = new U7.a() {
            final U7.a $ownerProducer;

            {
                this.$ownerProducer = a0;
                super(0);
            }

            public final P0 invoke() {
                return (P0)this.$ownerProducer.invoke();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        };
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, popularMainFragment$special$$inlined$viewModels$default$20);
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(PopularFragmentViewModel.class), new U7.a() {
            final l $owner$delegate;

            {
                this.$owner$delegate = l0;
                super(0);
            }

            public final O0 invoke() {
                return FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate).getViewModelStore();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, new U7.a(l0) {
            final U7.a $extrasProducer;
            final l $owner$delegate;

            {
                this.$extrasProducer = a0;
                this.$owner$delegate = l0;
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
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new U7.a(l0) {
            final l $owner$delegate;
            final J $this_viewModels;

            {
                this.$this_viewModels = j0;
                this.$owner$delegate = l0;
                super(0);
            }

            public final J0 invoke() {
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                if(r0 != null) {
                    J0 j00 = r0.getDefaultViewModelProviderFactory();
                    return j00 == null ? this.$this_viewModels.getDefaultViewModelProviderFactory() : j00;
                }
                return this.$this_viewModels.getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.s = k.autoCleared(this);
        this.y = StatusBarType.DARK_THEME_LIGHT_ICONS;
        this.z = new B(this);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.popular.view.PopularMainFragment.special..inlined.viewModels.default.1 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.popular.view.PopularMainFragment.special..inlined.viewModels.default.1(J j0) {
                this.$this_viewModels = j0;
                super(0);
            }

            public final J invoke() {
                return this.$this_viewModels;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }

    }

    public static final void access$checkIntent(PopularMainFragment popularMainFragment0) {
        ArticleMeta articleMeta0 = (ArticleMeta)popularMainFragment0.o().getArgs().invoke();
        if(articleMeta0 != null) {
            if(net.daum.android.cafe.util.z.isNotEmpty(articleMeta0.getCategoryType())) {
                int v = PopularCategoryType.Companion.byType(articleMeta0.getCategoryType()).getIndex();
                popularMainFragment0.n().fragmentPopularViewpager.setCurrentItem(v, false);
            }
            if(net.daum.android.cafe.util.z.isNotEmpty(articleMeta0.getGrpcode()) && net.daum.android.cafe.util.z.isNotEmpty(articleMeta0.getFldid()) && net.daum.android.cafe.util.z.isNotEmpty(articleMeta0.getDataid())) {
                Bundle bundle0 = ArticleViewFragment.Companion.bundleForPopular(articleMeta0);
                g.findNavController(popularMainFragment0).navigate(T0.popularArticleViewFragment, bundle0);
            }
        }
    }

    public static final M0 access$getBinding(PopularMainFragment popularMainFragment0) {
        return popularMainFragment0.n();
    }

    public static final PopularFragmentViewModel access$getViewModel(PopularMainFragment popularMainFragment0) {
        return popularMainFragment0.o();
    }

    public static final void access$scrollToTop(PopularMainFragment popularMainFragment0) {
        popularMainFragment0.o().scrollToTop(popularMainFragment0.n().fragmentPopularViewpager.getCurrentItem());
    }

    public static final void access$sendNetworkDebugInfo(PopularMainFragment popularMainFragment0, Throwable throwable0) {
        ConnectivityManager connectivityManager0 = (ConnectivityManager)popularMainFragment0.requireContext().getSystemService(ConnectivityManager.class);
        LinkProperties linkProperties0 = null;
        Network network0 = connectivityManager0 == null ? null : connectivityManager0.getActiveNetwork();
        NetworkCapabilities networkCapabilities0 = connectivityManager0 == null ? null : connectivityManager0.getNetworkCapabilities(network0);
        if(connectivityManager0 != null) {
            linkProperties0 = connectivityManager0.getLinkProperties(network0);
        }
        h.getInstance().setCustomKeys(new d().putString("type", "net").putString("net", String.valueOf(network0)).putString("net.cap", String.valueOf(networkCapabilities0)).putString("net.link", String.valueOf(linkProperties0)).build());
        h.getInstance().recordException(throwable0);
    }

    public static final void access$showGuideLayout(PopularMainFragment popularMainFragment0) {
        popularMainFragment0.getClass();
        if(!DataStoreManager.getBooleanSync("POPULAR_LIST_SHOWN", false)) {
            DataStoreManager.putSync("POPULAR_LIST_SHOWN", true);
            popularMainFragment0.n().fragmentPopularAppbarGuideBtnWrapper.setVisibility(0);
            popularMainFragment0.n().fragmentPopularAppbarLeftBtn.setVisibility(0);
            popularMainFragment0.n().fragmentPopularAppbarRightBtn.setVisibility(0);
        }
    }

    public final e getAdLoaders() {
        e e0 = this.adLoaders;
        if(e0 != null) {
            return e0;
        }
        A.throwUninitializedPropertyAccessException("adLoaders");
        return null;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public StatusBarType getStatusBarType() {
        return this.y;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final androidx.activity.G h() {
        return this.z;
    }

    public final void hideErrorLayout() {
        ErrorLayout errorLayout0 = this.x;
        if(errorLayout0 != null) {
            errorLayout0.setVisibility(8);
        }
        View view0 = this.v;
        if(view0 == null) {
            A.throwUninitializedPropertyAccessException("toolbarBlocker");
            view0 = null;
        }
        view0.setVisibility(8);
    }

    public final ErrorLayout m() {
        ErrorLayout errorLayout0 = this.x;
        View view0 = null;
        if(errorLayout0 != null) {
            errorLayout0.setVisibility(0);
            View view1 = this.v;
            if(view1 == null) {
                A.throwUninitializedPropertyAccessException("toolbarBlocker");
            }
            else {
                view0 = view1;
            }
            view0.setVisibility(0);
            return errorLayout0;
        }
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        ErrorLayout errorLayout1 = new ErrorLayout(context0, null, 0, 6, null);
        this.x = errorLayout1;
        errorLayout1.setClickable(true);
        f f0 = new f(-1, -1);
        f0.setMargins(0, z0.dp2px(54), 0, 0);
        ErrorLayout errorLayout2 = this.x;
        if(errorLayout2 != null) {
            errorLayout2.setLayoutParams(f0);
        }
        this.n().fragmentPopularDrawerMain.addView(this.x);
        View view2 = this.v;
        if(view2 == null) {
            A.throwUninitializedPropertyAccessException("toolbarBlocker");
        }
        else {
            view0 = view2;
        }
        view0.setVisibility(0);
        ErrorLayout errorLayout3 = this.x;
        A.checkNotNull(errorLayout3);
        return errorLayout3;
    }

    public final M0 n() {
        return (M0)this.s.getValue(this, PopularMainFragment.A[0]);
    }

    public final PopularFragmentViewModel o() {
        return (PopularFragmentViewModel)this.r.getValue();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        M0 m00 = M0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(m00, "inflate(...)");
        this.s.setValue(this, PopularMainFragment.A[0], m00);
        View view0 = this.n().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        Map map0 = new net.daum.android.cafe.external.tiara.a().popularViewType("thumbnail").build();
        t.pageViewWithQuery$default(Section.top, Page.hot_article, map0, null, 8, null);
        if(this.n().fragmentPopularViewpager.getCurrentItem() == PopularCategoryType.CATEGORY_DAILY.getIndex()) {
            this.o().refreshDailyList(this.getAdLoaders());
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        Y.getInstance().appHomePopularTabShowed();
        if(this.o().emptyPopularData()) {
            this.o().loadListAll(true, this.getAdLoaders());
        }
        O o0 = this.requireActivity();
        A.checkNotNull(o0, "null cannot be cast to non-null type net.daum.android.cafe.activity.homemain.HomeMainActivity");
        net.daum.android.cafe.extension.r.doOnDrawerStateChanged(((HomeMainActivity)o0).getDrawerLayout(), true, new net.daum.android.cafe.activity.popular.view.s(this, 1));
        ViewGroup.LayoutParams viewGroup$LayoutParams0 = view0.findViewById(T0.fragment_popular_toolbar).getLayoutParams();
        A.checkNotNull(viewGroup$LayoutParams0, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ((FrameLayout.LayoutParams)viewGroup$LayoutParams0).topMargin = z0.getStatusBarHeight();
        M0 m00 = this.n();
        int v = this.n().fragmentPopularViewpager.getId();
        m00.fragmentPopularToolbar.fragmentPopularToolbarBtnLeft.setAccessibilityTraversalBefore(v);
        Q0 q00 = this.requireActivity().getSupportFragmentManager().beginTransaction();
        A.checkNotNullExpressionValue(q00, "beginTransaction(...)");
        q00.replace(T0.drawer_left_popular, new PopularPageSelectFragment(), PopularPageSelectFragment.TAG).commitAllowingStateLoss();
        M0 m01 = this.n();
        A.checkNotNullExpressionValue(m01.fragmentPopularToolbar.fragmentPopularToolbarBtnLeft, "fragmentPopularToolbarBtnLeft");
        this.u = m01.fragmentPopularToolbar.fragmentPopularToolbarBtnLeft;
        M0 m02 = this.n();
        A.checkNotNullExpressionValue(m02.fragmentPopularToolbar.fragmentPopularToolbarBtnDisableArea, "fragmentPopularToolbarBtnDisableArea");
        this.v = m02.fragmentPopularToolbar.fragmentPopularToolbarBtnDisableArea;
        this.t = new s(this, h0.listOf(new Class[]{PopularListFragment.class, PopularListFragment.class, PopularListFragment.class}), new Pair[0]);
        this.n().fragmentPopularViewpager.setAdapter(this.t);
        M0 m03 = this.n();
        E e0 = new E(this);
        m03.fragmentPopularViewpager.registerOnPageChangeCallback(e0);
        M0 m04 = this.n();
        y y0 = new y(this, 0);
        m04.fragmentPopularAppbarLeftBtn.setOnClickListener(y0);
        M0 m05 = this.n();
        y y1 = new y(this, 1);
        m05.fragmentPopularAppbarRightBtn.setOnClickListener(y1);
        ImageView imageView0 = this.u;
        if(imageView0 == null) {
            A.throwUninitializedPropertyAccessException("pageSelectButton");
            imageView0 = null;
        }
        imageView0.setOnClickListener(new y(this, 2));
        FlowKt.launchWithLifecycle$default(((HomeMainActivityViewModel)this.q.getValue()).getReselectMainTabEvent(), this, null, new PopularMainFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getLoadState(), this, null, new PopularMainFragment.observeViewModel.2(this, null), 2, null);
    }

    public final void setAdLoaders(e e0) {
        A.checkNotNullParameter(e0, "<set-?>");
        this.adLoaders = e0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment
    public void setStatusBarType(StatusBarType statusBarType0) {
        A.checkNotNullParameter(statusBarType0, "<set-?>");
        this.y = statusBarType0;
    }

    public final void showErrorLayout(ErrorLayoutType errorLayoutType0, View.OnClickListener view$OnClickListener0) {
        A.checkNotNullParameter(errorLayoutType0, "errorLayoutType");
        A.checkNotNullParameter(view$OnClickListener0, "onClickListener");
        this.m().setOnButtonClickListener(view$OnClickListener0);
        this.m().show(errorLayoutType0);
    }

    public final void showToast(String s) {
        A.checkNotNullParameter(s, "s");
        Toast toast0 = this.w;
        if(toast0 != null) {
            toast0.cancel();
        }
        Toast toast1 = Toast.makeText(this.getContext(), s, 0);
        this.w = toast1;
        if(toast1 != null) {
            toast1.show();
        }
    }
}

