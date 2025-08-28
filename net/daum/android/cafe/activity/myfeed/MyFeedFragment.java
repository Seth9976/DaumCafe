package net.daum.android.cafe.activity.myfeed;

import Fa.W;
import Ib.h0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.internal.b;
import androidx.compose.ui.contentcapture.a;
import androidx.lifecycle.y;
import gb.m;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import net.daum.android.cafe.activity.homemain.HomeMainTooltip;
import net.daum.android.cafe.activity.myfeed.bookmark.BookmarkFragment;
import net.daum.android.cafe.activity.myfeed.subscribe.w;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.P;
import net.daum.android.cafe.extension.d0;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.util.s;
import net.daum.android.cafe.v5.di.components.homemain.e;
import net.daum.android.cafe.v5.presentation.base.t;

@Metadata(d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001AB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J$\u0010+\u001A\u00020,2\u0006\u0010-\u001A\u00020.2\b\u0010/\u001A\u0004\u0018\u0001002\b\u00101\u001A\u0004\u0018\u000102H\u0016J\u001A\u00103\u001A\u0002042\u0006\u00105\u001A\u00020,2\b\u00101\u001A\u0004\u0018\u000102H\u0016J\u0010\u00106\u001A\u0002042\u0006\u0010\u001D\u001A\u00020\u001CH\u0002J\b\u00107\u001A\u000204H\u0002J\b\u00108\u001A\u000204H\u0002J\u0018\u00109\u001A\u0002042\u0006\u0010:\u001A\u00020;2\u0006\u0010<\u001A\u00020=H\u0002J\u0010\u0010>\u001A\u0002042\u0006\u0010\u001D\u001A\u00020\u001CH\u0002J\b\u0010?\u001A\u000204H\u0016J\b\u0010@\u001A\u000204H\u0016R$\u0010\u0004\u001A\u00020\u00058\u0006@\u0006X\u0087.\u00A2\u0006\u0014\n\u0000\u0012\u0004\b\u0006\u0010\u0003\u001A\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001B\u0010\u000B\u001A\u00020\f8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\r\u0010\u000ER\u0014\u0010\u0011\u001A\u00020\u0012X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0013\u0010\u0014R\u001E\u0010\u0015\u001A\u00020\u00168\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001AR+\u0010\u001D\u001A\u00020\u001C2\u0006\u0010\u001B\u001A\u00020\u001C8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\"\u0010#\u001A\u0004\b\u001E\u0010\u001F\"\u0004\b \u0010!R+\u0010%\u001A\u00020$2\u0006\u0010\u001B\u001A\u00020$8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b)\u0010*\u001A\u0004\b%\u0010&\"\u0004\b\'\u0010(\u00A8\u0006B"}, d2 = {"Lnet/daum/android/cafe/activity/myfeed/MyFeedFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "viewModelStoreOwner", "Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;", "getViewModelStoreOwner$annotations", "getViewModelStoreOwner", "()Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;", "setViewModelStoreOwner", "(Lnet/daum/android/cafe/v5/di/components/homemain/HomeMainViewModelStoreOwner;)V", "viewModel", "Lnet/daum/android/cafe/activity/myfeed/MyFeedViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/myfeed/MyFeedViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "tooltip", "Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;", "getTooltip", "()Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;", "setTooltip", "(Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;)V", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentMyFeedBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentMyFeedBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentMyFeedBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "", "isBadgeOn", "()Z", "setBadgeOn", "(Z)V", "isBadgeOn$delegate", "Landroidx/compose/runtime/MutableState;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initView", "initNavigationBar", "startSearchActivity", "initViewPager", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "tabLayout", "Lcom/google/android/material/tabs/TabLayout;", "initViewModel", "onResume", "onPause", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyFeedFragment extends d {
    public static final int $stable;
    public static final q Companion;
    public final MyFeedFragment.special..inlined.homeMainViewModel.default.1 q;
    public final n r;
    public final i s;
    public final D0 t;
    public HomeMainTooltip tooltip;
    public static final z[] u;
    public static final String v;
    public net.daum.android.cafe.v5.di.components.homemain.d viewModelStoreOwner;

    static {
        MyFeedFragment.u = new z[]{com.google.common.base.z.t(MyFeedFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/myfeed/MyFeedViewModel;", 0), a.z(MyFeedFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentMyFeedBinding;", 0)};
        MyFeedFragment.Companion = new q(null);
        MyFeedFragment.$stable = 8;
        A.checkNotNullExpressionValue("MyFeedFragment", "getSimpleName(...)");
        MyFeedFragment.v = "MyFeedFragment";
    }

    public MyFeedFragment() {
        super();
        p p0 = new p(this, 0);
        e e0 = new e(this);
        this.q = new MyFeedFragment.special..inlined.homeMainViewModel.default.1(new Ref.ObjectRef(), this, p0, e0, null, null);
        this.r = new n(Section.top, Page.my_feed, null, true, false, 20, null);
        this.s = k.autoCleared(this);
        this.t = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    public static final MyFeedViewModel access$getViewModel(MyFeedFragment myFeedFragment0) {
        myFeedFragment0.getClass();
        return (MyFeedViewModel)myFeedFragment0.q.getValue(myFeedFragment0, MyFeedFragment.u[0]);
    }

    public final HomeMainTooltip getTooltip() {
        HomeMainTooltip homeMainTooltip0 = this.tooltip;
        if(homeMainTooltip0 != null) {
            return homeMainTooltip0;
        }
        A.throwUninitializedPropertyAccessException("tooltip");
        return null;
    }

    public final net.daum.android.cafe.v5.di.components.homemain.d getViewModelStoreOwner() {
        net.daum.android.cafe.v5.di.components.homemain.d d0 = this.viewModelStoreOwner;
        if(d0 != null) {
            return d0;
        }
        A.throwUninitializedPropertyAccessException("viewModelStoreOwner");
        return null;
    }

    public static void getViewModelStoreOwner$annotations() {
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.r;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        View view0 = h0.inflate(layoutInflater0).getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        this.t.setValue(Boolean.FALSE);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.getTooltip().showEmphasizedSearchIconIfNeeded(new m(this, 12));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        h0 h00 = h0.bind(view0);
        A.checkNotNullExpressionValue(h00, "bind(...)");
        this.s.setValue(this, MyFeedFragment.u[1], h00);
        h0 h01 = (h0)this.s.getValue(this, MyFeedFragment.u[1]);
        ((h0)this.s.getValue(this, MyFeedFragment.u[1])).navigationBar.setContent(b.composableLambdaInstance(0xF7E831B8, true, new W(this, 6)));
        A.checkNotNullExpressionValue(h01.viewPager, "viewPager");
        A.checkNotNullExpressionValue(h01.tabLayout, "tabLayout");
        h01.viewPager.setOffscreenPageLimit(1);
        s s0 = new s(this, kotlin.collections.h0.listOf(new Class[]{w.class, BookmarkFragment.class}), new Pair[0]);
        h01.viewPager.setAdapter(s0);
        P.enforceSingleScrollDirection(d0.getRecyclerView(h01.viewPager));
        r r0 = new r(this);
        h01.viewPager.registerOnPageChangeCallback(r0);
        m3.k k0 = new m3.k(this, 18);
        new u5.s(h01.tabLayout, h01.viewPager, k0).attach();
        net.daum.android.cafe.activity.myfeed.s s1 = new net.daum.android.cafe.activity.myfeed.s(this);
        h01.tabLayout.addOnTabSelectedListener(s1);
        h0 h02 = (h0)this.s.getValue(this, MyFeedFragment.u[1]);
        t t0 = ((MyFeedViewModel)this.q.getValue(this, MyFeedFragment.u[0])).getStartTabIndexFlow();
        y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(t0, y0, null, new MyFeedFragment.initViewModel.1(h02, null), 2, null);
    }

    public final void setTooltip(HomeMainTooltip homeMainTooltip0) {
        A.checkNotNullParameter(homeMainTooltip0, "<set-?>");
        this.tooltip = homeMainTooltip0;
    }

    public final void setViewModelStoreOwner(net.daum.android.cafe.v5.di.components.homemain.d d0) {
        A.checkNotNullParameter(d0, "<set-?>");
        this.viewModelStoreOwner = d0;
    }
}

