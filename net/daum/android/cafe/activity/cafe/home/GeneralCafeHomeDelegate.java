package net.daum.android.cafe.activity.cafe.home;

import U7.a;
import Vc.u0;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.TextView;
import androidx.compose.runtime.internal.b;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlin.t;
import m3.k;
import n1.c;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeTab;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel;
import net.daum.android.cafe.activity.cafe.home.tabs.best.BestArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.ImageGridArticleFragment;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.RecentArticleFragment;
import net.daum.android.cafe.activity.myhome.K;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.P;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.extension.d0;
import net.daum.android.cafe.favorite.FavoriteState.Favorite.UnSubscribed;
import net.daum.android.cafe.favorite.FavoriteState.None;
import net.daum.android.cafe.model.CafeDataModel;
import net.daum.android.cafe.util.s;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.widget.FavoriteButton;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationButtonType;
import net.daum.android.cafe.widget.cafelayout.navigationbar.e;
import net.daum.android.cafe.widget.cafelayout.navigationbar.g;
import net.daum.android.cafe.widget.cafelayout.navigationbar.i;
import net.daum.android.cafe.widget.cafelayout.tabbar.CafeBottomTabBarComposeView;
import v9.v;

public final class GeneralCafeHomeDelegate implements d {
    public static final int $stable = 8;
    public final J a;
    public final MainTabBarController b;
    public final l c;
    public final l d;
    public CafeLayout e;
    public ViewPager2 f;
    public v g;
    public CafeBottomTabBarComposeView h;
    public U7.l i;

    public GeneralCafeHomeDelegate(J j0, MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(j0, "fragment");
        A.checkNotNullParameter(mainTabBarController0, "mainTabBarController");
        super();
        this.a = j0;
        this.b = mainTabBarController0;
        this.c = FragmentViewModelLazyKt.createViewModelLazy(j0, G.getOrCreateKotlinClass(O.class), new a() {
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
        }, new a(j0) {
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
        net.daum.android.cafe.activity.cafe.home.GeneralCafeHomeDelegate.special..inlined.viewModels.default.2 generalCafeHomeDelegate$special$$inlined$viewModels$default$20 = new a() {
            final a $ownerProducer;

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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, generalCafeHomeDelegate$special$$inlined$viewModels$default$20);
        this.d = FragmentViewModelLazyKt.createViewModelLazy(j0, G.getOrCreateKotlinClass(CafeHomeViewModel.class), new a() {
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
        }, new a(l0) {
            final a $extrasProducer;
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

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new a(l0) {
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

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.cafe.home.GeneralCafeHomeDelegate.special..inlined.viewModels.default.1 extends Lambda implements a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.cafe.home.GeneralCafeHomeDelegate.special..inlined.viewModels.default.1(J j0) {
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

    public final O a() {
        return (O)this.c.getValue();
    }

    public static final void access$bind(GeneralCafeHomeDelegate generalCafeHomeDelegate0, CafeDataModel cafeDataModel0) {
        generalCafeHomeDelegate0.getClass();
        if(cafeDataModel0 != null) {
            String s = cafeDataModel0.getCafeInfo().getName();
            A.checkNotNullExpressionValue(s, "getName(...)");
            generalCafeHomeDelegate0.setNavigationBarTitle(s);
            v v0 = generalCafeHomeDelegate0.g;
            if(v0 == null) {
                A.throwUninitializedPropertyAccessException("customHeaderView");
                v0 = null;
            }
            v0.onUpdateData(cafeDataModel0);
            generalCafeHomeDelegate0.d(cafeDataModel0.isFavorite());
            ((CafeHomeViewModel)generalCafeHomeDelegate0.d.getValue()).setBottomTabBarType(cafeDataModel0.isGuest());
        }
    }

    public static final O access$getCafeActivityViewModel(GeneralCafeHomeDelegate generalCafeHomeDelegate0) {
        return generalCafeHomeDelegate0.a();
    }

    public static final CafeHomeViewModel access$getCafeHomeViewModel(GeneralCafeHomeDelegate generalCafeHomeDelegate0) {
        return (CafeHomeViewModel)generalCafeHomeDelegate0.d.getValue();
    }

    public static final v access$getCustomHeaderView$p(GeneralCafeHomeDelegate generalCafeHomeDelegate0) {
        return generalCafeHomeDelegate0.g;
    }

    public static final J access$getFragment$p(GeneralCafeHomeDelegate generalCafeHomeDelegate0) {
        return generalCafeHomeDelegate0.a;
    }

    public final void b(boolean z) {
        CafeLayout cafeLayout0 = this.e;
        if(cafeLayout0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout0 = null;
        }
        TextView textView0 = cafeLayout0.getNavigationBarTitleTextView();
        if(textView0 != null) {
            ViewKt.setVisibleOrGone(textView0, z);
        }
    }

    public final void c(boolean z) {
        CafeLayout cafeLayout0 = this.e;
        if(cafeLayout0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout0 = null;
        }
        i i0 = cafeLayout0.getNavigationBar();
        if(i0 != null) {
            List list0 = i0.getSubButtons();
            if(list0 != null) {
                for(Object object0: list0) {
                    ViewKt.setVisibleOrInVisible(((View)object0), z);
                }
            }
        }
    }

    public final void d(boolean z) {
        CafeLayout cafeLayout0 = this.e;
        View view0 = null;
        if(cafeLayout0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout0 = null;
        }
        i i0 = cafeLayout0.getNavigationBar();
        View view1 = i0 == null ? null : i0.findButtonByType(NavigationButtonType.FAVORITE);
        if(view1 instanceof FavoriteButton) {
            view0 = view1;
        }
        if(((FavoriteButton)view0) != null) {
            UnSubscribed favoriteState$Favorite$UnSubscribed0 = z ? UnSubscribed.INSTANCE : None.INSTANCE;
            ((FavoriteButton)view0).setState(favoriteState$Favorite$UnSubscribed0);
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.d
    public boolean isCollapsed() {
        CafeLayout cafeLayout0 = this.e;
        if(cafeLayout0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout0 = null;
        }
        return cafeLayout0.isCollapsed();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.d
    public View onCreateView(LayoutInflater layoutInflater0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        View view0 = layoutInflater0.inflate(V0.view_general_cafe_home, null);
        A.checkNotNullExpressionValue(view0, "inflate(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.d
    public void onViewCreated(View view0) {
        A.checkNotNullParameter(view0, "view");
        View view1 = view0.findViewById(T0.cafe_layout);
        A.checkNotNull(view1, "null cannot be cast to non-null type net.daum.android.cafe.widget.cafelayout.CafeLayout");
        this.e = (CafeLayout)view1;
        View view2 = view0.findViewById(T0.activity_cafe_home_viewpager);
        A.checkNotNull(view2, "null cannot be cast to non-null type androidx.viewpager2.widget.ViewPager2");
        this.f = (ViewPager2)view2;
        J j0 = this.a;
        Context context0 = j0.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        this.g = new v(context0, new net.daum.android.cafe.activity.cafe.home.G(this));
        View view3 = view0.findViewById(T0.bottom_tab_bar);
        A.checkNotNullExpressionValue(view3, "findViewById(...)");
        this.h = (CafeBottomTabBarComposeView)view3;
        CafeLayout cafeLayout0 = this.e;
        CafeBottomTabBarComposeView cafeBottomTabBarComposeView0 = null;
        if(cafeLayout0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout0 = null;
        }
        v v0 = this.g;
        if(v0 == null) {
            A.throwUninitializedPropertyAccessException("customHeaderView");
            v0 = null;
        }
        cafeLayout0.setFoldableHeader(v0, true);
        CafeLayout cafeLayout1 = this.e;
        if(cafeLayout1 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout1 = null;
        }
        cafeLayout1.addFoldableHeaderOffsetChangedListener(new x(this, 1));
        CafeLayout cafeLayout2 = this.e;
        if(cafeLayout2 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout2 = null;
        }
        cafeLayout2.addFoldableHeaderOffsetChangedListener(new C(this, 0), new C(this, 1));
        this.b(false);
        this.c(false);
        TabLayout tabLayout0 = (TabLayout)view0.findViewById(T0.activity_cafe_home_tabwidget);
        ViewPager2 viewPager20 = this.f;
        if(viewPager20 == null) {
            A.throwUninitializedPropertyAccessException("viewPager");
            viewPager20 = null;
        }
        viewPager20.setAdapter(new s(j0, h0.listOf(new Class[]{RecentArticleFragment.class, BestArticleFragment.class, ImageGridArticleFragment.class}), new Pair[]{t.to("GRPCODE", this.a().getGrpCode())}));
        ViewPager2 viewPager21 = this.f;
        if(viewPager21 == null) {
            A.throwUninitializedPropertyAccessException("viewPager");
            viewPager21 = null;
        }
        P.enforceSingleScrollDirection(d0.getRecyclerView(viewPager21));
        ViewPager2 viewPager22 = this.f;
        if(viewPager22 == null) {
            A.throwUninitializedPropertyAccessException("viewPager");
            viewPager22 = null;
        }
        viewPager22.setOffscreenPageLimit(2);
        ViewPager2 viewPager23 = this.f;
        if(viewPager23 == null) {
            A.throwUninitializedPropertyAccessException("viewPager");
            viewPager23 = null;
        }
        new u5.s(tabLayout0, viewPager23, new k(this, 6)).attach();
        CafeHomeTab cafeHomeTab0 = this.a().getCafeHomeStartTab();
        if(cafeHomeTab0 != null) {
            ViewPager2 viewPager24 = this.f;
            if(viewPager24 == null) {
                A.throwUninitializedPropertyAccessException("viewPager");
                viewPager24 = null;
            }
            viewPager24.setCurrentItem(cafeHomeTab0.ordinal(), false);
        }
        tabLayout0.addOnTabSelectedListener(new H(this));
        CafeLayout cafeLayout3 = this.e;
        if(cafeLayout3 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout3 = null;
        }
        cafeLayout3.addAppbarTopPadding(z0.getStatusBarHeight(), false);
        CafeLayout cafeLayout4 = this.e;
        if(cafeLayout4 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout4 = null;
        }
        i i0 = cafeLayout4.getNavigationBar();
        View view4 = i0 == null ? null : i0.findButtonByType(NavigationButtonType.FAVORITE);
        if(view4 == null) {
            view4 = null;
        }
        if(view4 != null) {
            view4.setOnClickListener(new E(this, 0));
        }
        CafeLayout cafeLayout5 = this.e;
        if(cafeLayout5 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout5 = null;
        }
        i i1 = cafeLayout5.getNavigationBar();
        View view5 = i1 == null ? null : i1.findButtonByType(NavigationButtonType.NOTICE);
        if(view5 == null) {
            view5 = null;
        }
        if(view5 != null) {
            view5.setOnClickListener(new E(this, 1));
        }
        CafeLayout cafeLayout6 = this.e;
        if(cafeLayout6 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout6 = null;
        }
        i i2 = cafeLayout6.getNavigationBar();
        View view6 = i2 == null ? null : i2.findButtonByType(NavigationButtonType.INFO);
        if(view6 == null) {
            view6 = null;
        }
        if(view6 != null) {
            view6.setOnClickListener(new E(this, 2));
        }
        net.daum.android.cafe.v5.presentation.base.t t0 = this.a().getCafeInfoFlow();
        GeneralCafeHomeDelegate.initObserveViewModel.1 generalCafeHomeDelegate$initObserveViewModel$10 = new GeneralCafeHomeDelegate.initObserveViewModel.1(this, null);
        FlowKt.launchWithLifecycle$default(t0, this.a, null, generalCafeHomeDelegate$initObserveViewModel$10, 2, null);
        this.a().getFavoriteChangedEvent().observe(j0.getViewLifecycleOwner(), new I(new D(this, 0)));
        CafeBottomTabBarComposeView cafeBottomTabBarComposeView1 = this.h;
        if(cafeBottomTabBarComposeView1 == null) {
            A.throwUninitializedPropertyAccessException("bottomTabBar");
        }
        else {
            cafeBottomTabBarComposeView0 = cafeBottomTabBarComposeView1;
        }
        androidx.compose.runtime.internal.a a0 = b.composableLambdaInstance(0x74514AEC, true, new u0(this, 2));
        cafeBottomTabBarComposeView0.setContent(this.b, a0);
        j0.getParentFragmentManager().registerFragmentLifecycleCallbacks(new F(this), true);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.d
    public void refresh() {
        this.setExpand(true, false);
        this.refreshBannerAd();
        List list0 = this.a.getChildFragmentManager().getFragments();
        A.checkNotNullExpressionValue(list0, "getFragments(...)");
        ArrayList arrayList0 = new ArrayList();
        for(Object object0: list0) {
            if(object0 instanceof K) {
                arrayList0.add(object0);
            }
        }
        for(Object object1: arrayList0) {
            K k0 = (K)object1;
            if(k0 instanceof L) {
                ((L)k0).stopScroll();
            }
            k0.refresh();
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.d
    public void refreshBannerAd() {
        v v0 = this.g;
        if(v0 == null) {
            A.throwUninitializedPropertyAccessException("customHeaderView");
            v0 = null;
        }
        v0.refreshBannerAd();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.d
    public void setExpand(boolean z) {
        CafeLayout cafeLayout0 = this.e;
        if(cafeLayout0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout0 = null;
        }
        cafeLayout0.setExpandAppBar(z);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.d
    public void setExpand(boolean z, boolean z1) {
        CafeLayout cafeLayout0 = this.e;
        if(cafeLayout0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout0 = null;
        }
        cafeLayout0.setExpandAppBar(z, z1);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.d
    public void setNavigationBarTitle(String s) {
        A.checkNotNullParameter(s, "cafeName");
        CafeLayout cafeLayout0 = this.e;
        if(cafeLayout0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout0 = null;
        }
        i i0 = cafeLayout0.getNavigationBar();
        if(i0 != null) {
            TextView textView0 = i0.getTitleTextView();
            if(textView0 != null) {
                textView0.setText(s);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.d
    public void setOnClickNavigationBarMenuListener(e e0) {
        A.checkNotNullParameter(e0, "onClickNavigationBarButtonListener");
        CafeLayout cafeLayout0 = this.e;
        if(cafeLayout0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout0 = null;
        }
        cafeLayout0.setOnClickNavigationBarMenuListener(e0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.d
    public void setOnClickNavigationBarTitleListener(g g0) {
        A.checkNotNullParameter(g0, "onClickNavigationBarTitleListener");
        CafeLayout cafeLayout0 = this.e;
        if(cafeLayout0 == null) {
            A.throwUninitializedPropertyAccessException("cafeLayout");
            cafeLayout0 = null;
        }
        cafeLayout0.setOnClickNavigationBarTitleListener(g0);
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.d
    public void setOnClickTabBarButtonListener(U7.l l0) {
        A.checkNotNullParameter(l0, "onTabAction");
        this.i = l0;
    }
}

