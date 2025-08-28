package net.daum.android.cafe.activity.myhome;

import Fa.W;
import Ib.j0;
import U7.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.fragment.app.A0;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import gb.m;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import n1.c;
import net.daum.android.cafe.activity.homemain.HomeMainActivityViewModel;
import net.daum.android.cafe.activity.homemain.HomeMainTooltip;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.s;
import yd.e;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020&2\b\u0010\'\u001A\u0004\u0018\u00010(2\b\u0010)\u001A\u0004\u0018\u00010*H\u0016J\u001A\u0010+\u001A\u00020,2\u0006\u0010-\u001A\u00020$2\b\u0010)\u001A\u0004\u0018\u00010*H\u0016J\b\u0010.\u001A\u00020,H\u0002J\b\u0010/\u001A\u00020,H\u0002J\u0010\u00100\u001A\u00020,2\u0006\u00101\u001A\u000202H\u0002J\b\u00103\u001A\u00020,H\u0002J\b\u00104\u001A\u00020,H\u0016J\b\u00105\u001A\u00020,H\u0016J\b\u00106\u001A\u00020,H\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000E\u0010\t\u001A\u0004\b\f\u0010\rR\u000E\u0010\u000F\u001A\u00020\u0010X\u0082.¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001A\u00020\u0012X\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R+\u0010\u0017\u001A\u00020\u00162\u0006\u0010\u0015\u001A\u00020\u00168B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001AR\u001E\u0010\u001D\u001A\u00020\u001E8\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u001F\u0010 \"\u0004\b!\u0010\"¨\u00067"}, d2 = {"Lnet/daum/android/cafe/activity/myhome/MyHomeFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/homemain/HomeMainActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/homemain/HomeMainActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/myhome/MyHomeViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/myhome/MyHomeViewModel;", "viewModel$delegate", "binding", "Lnet/daum/android/cafe/databinding/FragmentMyHomeBinding;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "<set-?>", "", "isBadgeOn", "()Z", "setBadgeOn", "(Z)V", "isBadgeOn$delegate", "Landroidx/compose/runtime/MutableState;", "tooltip", "Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;", "getTooltip", "()Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;", "setTooltip", "(Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initNavigationBar", "observeLiveData", "initViewPager", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "scrollTopCurrentPage", "onResume", "onPause", "startCreateActivity", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyHomeFragment extends h {
    public static final int $stable = 8;
    public final l q;
    public final l r;
    public j0 s;
    public final n t;
    public HomeMainTooltip tooltip;
    public final D0 u;

    public MyHomeFragment() {
        super();
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(HomeMainActivityViewModel.class), new a() {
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
        net.daum.android.cafe.activity.myhome.MyHomeFragment.special..inlined.viewModels.default.2 myHomeFragment$special$$inlined$viewModels$default$20 = new a() {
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
        l l0 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, myHomeFragment$special$$inlined$viewModels$default$20);
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(net.daum.android.cafe.activity.myhome.J.class), new a() {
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
        this.t = new n(Section.top, Page.my_cafe, null, true, false, 20, null);
        this.u = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.myhome.MyHomeFragment.special..inlined.viewModels.default.1 extends Lambda implements a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.myhome.MyHomeFragment.special..inlined.viewModels.default.1(J j0) {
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

    public static final net.daum.android.cafe.activity.myhome.J access$getViewModel(MyHomeFragment myHomeFragment0) {
        return (net.daum.android.cafe.activity.myhome.J)myHomeFragment0.r.getValue();
    }

    public static final void access$scrollTopCurrentPage(MyHomeFragment myHomeFragment0) {
        A0 a00 = myHomeFragment0.getChildFragmentManager();
        j0 j00 = myHomeFragment0.s;
        if(j00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j00 = null;
        }
        J j0 = a00.findFragmentByTag("f" + j00.activityMyHomeViewpager.getCurrentItem());
        if(j0 instanceof e) {
            ((e)j0).scrollTop();
        }
    }

    public final HomeMainTooltip getTooltip() {
        HomeMainTooltip homeMainTooltip0 = this.tooltip;
        if(homeMainTooltip0 != null) {
            return homeMainTooltip0;
        }
        A.throwUninitializedPropertyAccessException("tooltip");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.t;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        j0 j00 = j0.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(j00, "inflate(...)");
        this.s = j00;
        if(j00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j00 = null;
        }
        View view0 = j00.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        this.u.setValue(Boolean.FALSE);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.getTooltip().showEmphasizedSearchIconIfNeeded(new m(this, 13));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        j0 j00 = this.s;
        if(j00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j00 = null;
        }
        androidx.compose.runtime.internal.a a0 = b.composableLambdaInstance(-350410411, true, new W(this, 7));
        j00.navigationBar.setContent(a0);
        j0 j01 = this.s;
        if(j01 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j01 = null;
        }
        TabLayout tabLayout0 = j01.activityMyHomeTabwidget;
        A.checkNotNullExpressionValue(tabLayout0, "activityMyHomeTabwidget");
        s s0 = new s(this, h0.listOf(new Class[]{u.class, net.daum.android.cafe.activity.myhome.l.class, E.class}), new Pair[0]);
        j0 j02 = this.s;
        if(j02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j02 = null;
        }
        ViewPager2 viewPager20 = j02.activityMyHomeViewpager;
        viewPager20.setOffscreenPageLimit(2);
        viewPager20.setAdapter(s0);
        j0 j03 = this.s;
        if(j03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j03 = null;
        }
        F f0 = new F(this, viewPager20);
        j03.activityMyHomeViewpager.post(f0);
        new u5.s(tabLayout0, viewPager20, new androidx.glance.session.m(19)).attach();
        FlowKt.launchWithLifecycle$default(((HomeMainActivityViewModel)this.q.getValue()).getReselectMainTabEvent(), this, null, new MyHomeFragment.observeLiveData.1(this, null), 2, null);
    }

    public final void setTooltip(HomeMainTooltip homeMainTooltip0) {
        A.checkNotNullParameter(homeMainTooltip0, "<set-?>");
        this.tooltip = homeMainTooltip0;
    }
}

