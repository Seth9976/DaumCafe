package net.daum.android.cafe.activity.notice;

import Ib.k0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.runtime.internal.b;
import androidx.compose.ui.contentcapture.a;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.recyclerview.widget.RecyclerView;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.l;
import kotlin.reflect.z;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionFragment;
import net.daum.android.cafe.activity.notice.chat.NoticeChatFragment;
import net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionFragment;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.util.s;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.v0;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.base.r;
import net.daum.android.cafe.widget.cafelayout.tabbar.main.MainTab;
import u5.j;

@Metadata(d1 = {"\u0000\u008E\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 M2\u00020\u0001:\u0001MB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J$\u0010%\u001A\u00020&2\u0006\u0010\'\u001A\u00020(2\b\u0010)\u001A\u0004\u0018\u00010*2\b\u0010+\u001A\u0004\u0018\u00010,H\u0016J\u001A\u0010-\u001A\u00020.2\u0006\u0010/\u001A\u00020&2\b\u0010+\u001A\u0004\u0018\u00010,H\u0016J\b\u00100\u001A\u00020.H\u0002J\u0018\u00101\u001A\u00020.2\u0006\u00102\u001A\u0002032\u0006\u0010/\u001A\u000204H\u0002J\b\u00105\u001A\u00020.H\u0002J\b\u00106\u001A\u00020.H\u0002J\u0010\u00107\u001A\u0002082\u0006\u00109\u001A\u00020:H\u0002J\u0010\u0010;\u001A\u00020:2\u0006\u00109\u001A\u00020:H\u0002J\b\u0010<\u001A\u00020.H\u0002J\b\u0010=\u001A\u00020.H\u0016J\b\u0010>\u001A\u00020?H\u0002J\b\u0010@\u001A\u00020.H\u0002J\b\u0010A\u001A\u00020.H\u0002J\u0018\u0010B\u001A\u00020.2\u0006\u0010C\u001A\u00020:2\u0006\u0010D\u001A\u00020:H\u0002J\u0018\u0010E\u001A\u00020.2\u0006\u0010C\u001A\u00020:2\u0006\u0010D\u001A\u00020:H\u0002J\b\u0010F\u001A\u00020.H\u0016J\u0006\u0010L\u001A\u00020.R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R+\u0010\f\u001A\u00020\u000B2\u0006\u0010\n\u001A\u00020\u000B8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\u0011\u0010\u0012\u001A\u0004\b\r\u0010\u000E\"\u0004\b\u000F\u0010\u0010R\u0014\u0010\u0013\u001A\u00020\u0014X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0015\u0010\u0016R\u001E\u0010\u0017\u001A\u00020\u00188\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u000E\u0010\u001D\u001A\u00020\u001EX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001C\u0010\u001F\u001A\u0004\u0018\u00010 X\u0094\u000E\u00A2\u0006\u000E\n\u0000\u001A\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001C\u0010G\u001A\n\u0012\u0004\u0012\u00020I\u0018\u00010H8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bJ\u0010K\u00A8\u0006N\u00B2\u0006\n\u0010O\u001A\u00020PX\u008A\u0084\u0002\u00B2\u0006\n\u0010Q\u001A\u00020PX\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/activity/notice/MyNoticeFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentMyNoticeBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentMyNoticeBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentMyNoticeBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "onPageChangeCallback", "Landroidx/viewpager2/widget/ViewPager2$OnPageChangeCallback;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "setOnBackPressedCallback", "(Landroidx/activity/OnBackPressedCallback;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "observeViewModel", "obtainTouchEvent", "it", "Lnet/daum/android/cafe/activity/notice/ObtainMotionEvent;", "Landroidx/recyclerview/widget/RecyclerView;", "initViewPager", "initTabLayout", "getTabTitle", "", "position", "", "getTabCount", "closeEditMode", "onPause", "isEditMode", "", "updateEditButtonState", "initNavigationBar", "updateTabCount", "tabIndex", "count", "setTabCount", "onResume", "currentMyNotiFragmentListener", "Lnet/daum/android/cafe/activity/notice/OnMyNoticeSubFragmentInterface;", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab;", "getCurrentMyNotiFragmentListener", "()Lnet/daum/android/cafe/activity/notice/OnMyNoticeSubFragmentInterface;", "requestRefresh", "Companion", "app_prodRelease", "state", "Lnet/daum/android/cafe/activity/notice/MyNoticeState;", "myNoticeState"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class MyNoticeFragment extends c {
    public static final int $stable;
    public static final v Companion;
    public MainTabBarController mainTabBarController;
    public final l q;
    public final i r;
    public final n s;
    public final y t;
    public final x u;
    public static final z[] v;
    public static String w;

    static {
        MyNoticeFragment.v = new z[]{a.z(MyNoticeFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentMyNoticeBinding;", 0)};
        MyNoticeFragment.Companion = new v(null);
        MyNoticeFragment.$stable = 8;
        MyNoticeFragment.w = "MyNoticeFragment";
    }

    public MyNoticeFragment() {
        super();
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(MyNoticeViewModel.class), new U7.a() {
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
        this.r = k.autoCleared(this);
        this.s = new n(Section.top, Page.my_noti, null, true, false, 20, null);
        this.t = new y(this);
        this.u = new x(this);
    }

    public static final MyNoticeViewModel access$getActivityViewModel(MyNoticeFragment myNoticeFragment0) {
        return myNoticeFragment0.n();
    }

    public static final k0 access$getBinding(MyNoticeFragment myNoticeFragment0) {
        return myNoticeFragment0.o();
    }

    public static final J access$getFragmentByTagInPagerAdapter(MyNoticeFragment myNoticeFragment0, int v) {
        return myNoticeFragment0.g(v);
    }

    public static final boolean access$isEditMode(MyNoticeFragment myNoticeFragment0) {
        return ((B)((net.daum.android.cafe.v5.presentation.base.i)myNoticeFragment0.n().getMyNoticeState()).getValue()).isEditMode();
    }

    public static final void access$obtainTouchEvent(MyNoticeFragment myNoticeFragment0, g0 g00, RecyclerView recyclerView0) {
        myNoticeFragment0.getClass();
        i0.INSTANCE.obtainTouchEvent(g00.getX(), g00.getY(), 0, recyclerView0);
        i0.INSTANCE.obtainTouchEvent(g00.getX(), g00.getY(), 2, recyclerView0);
    }

    public static final void access$updateEditButtonState(MyNoticeFragment myNoticeFragment0) {
        h0 h00 = myNoticeFragment0.p();
        if(h00 == null) {
            h00 = null;
        }
        if(h00 != null) {
            myNoticeFragment0.n().setEditEnabled(h00.isEditButtonEnable());
        }
    }

    public static final void access$updateTabCount(MyNoticeFragment myNoticeFragment0, int v, int v1) {
        int v2 = myNoticeFragment0.q(v);
        if(v2 != v1) {
            switch(v) {
                case 0: {
                    SettingManager.setNoticeCafeActionCount(v1);
                    break;
                }
                case 1: {
                    SettingManager.setNoticeOcafeActionCount(v1);
                    break;
                }
                case 2: {
                    SettingManager.setNoticeChatCount(v1);
                }
            }
            j j0 = myNoticeFragment0.o().tabMyNotice.getTabAt(v);
            if(j0 != null) {
                v0.updateTabLayoutCount(j0, myNoticeFragment0.q(v));
            }
        }
        if(v2 != 0 && v1 == 0 && SettingManager.getNoticeCafeActionCount() == 0 && SettingManager.getNoticeOcafeActionCount() == 0 && SettingManager.getNoticeChatCount() == 0) {
            myNoticeFragment0.n().setMainTabBadgeOn(MainTab.MY_NOTICE, false);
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

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final androidx.activity.G h() {
        return this.u;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.s;
    }

    public final void m() {
        if(!this.isAdded()) {
            return;
        }
        this.n().setEditMode(false);
        h0 h00 = this.p();
        if(h00 == null) {
            h00 = null;
        }
        if(h00 != null) {
            this.n().setEditEnabled(h00.isEditButtonEnable());
        }
        h0 h01 = this.p();
        if(h01 != null) {
            h01.closeListEditMode();
        }
    }

    public final MyNoticeViewModel n() {
        return (MyNoticeViewModel)this.q.getValue();
    }

    public final k0 o() {
        return (k0)this.r.getValue(this, MyNoticeFragment.v[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        k0 k00 = k0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(k00, "inflate(...)");
        this.r.setValue(this, MyNoticeFragment.v[0], k00);
        View view0 = this.o().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        if(((B)((net.daum.android.cafe.v5.presentation.base.i)this.n().getMyNoticeState()).getValue()).isEditMode()) {
            this.m();
        }
        this.o().vpMyNotice.unregisterOnPageChangeCallback(this.t);
        this.n().setMainTabBadgeOn(MainTab.MY_NOTICE, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.o().vpMyNotice.registerOnPageChangeCallback(this.t);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        FlowKt.launchWithLifecycle$default(this.n().getNewNotificationEvent(), this, null, new MyNoticeFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getTabReselectedEvent(), this, null, new MyNoticeFragment.observeViewModel.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getMyNoticeState(), this, null, new MyNoticeFragment.observeViewModel.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getPagerEnabled(), this, null, new MyNoticeFragment.observeViewModel.4(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getPagerMotionEvent(), this, null, new MyNoticeFragment.observeViewModel.5(this, null), 2, null);
        r r0 = this.n().getMyNoticeEvent();
        androidx.lifecycle.y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new MyNoticeFragment.observeViewModel.6(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getMyNoticeEvent(), this, null, new MyNoticeFragment.observeViewModel.7(this, null), 2, null);
        k0 k00 = this.o();
        androidx.compose.runtime.internal.a a0 = b.composableLambdaInstance(-1667461405, true, new t(this, 1));
        k00.bottomBar.setContent(a0);
        k0 k01 = this.o();
        androidx.compose.runtime.internal.a a1 = b.composableLambdaInstance(-1837800778, true, new t(this, 0));
        k01.navigationBar.setContent(a1);
        MyNoticeTab myNoticeTab0 = this.n().getStartTab();
        this.o().vpMyNotice.setOffscreenPageLimit(2);
        k0 k02 = this.o();
        s s0 = new s(this, kotlin.collections.h0.listOf(new Class[]{NoticeCafeActionFragment.class, NoticeOcafeActionFragment.class, NoticeChatFragment.class}), new Pair[0]);
        k02.vpMyNotice.setAdapter(s0);
        k0 k03 = this.o();
        Runnable runnable0 = CafeBaseFragment.runnableSafely$default(this, 0L, new MyNoticeFragment.initViewPager.1(this, myNoticeTab0, null), 1, null);
        k03.vpMyNotice.post(runnable0);
        k0 k04 = this.o();
        k0 k05 = this.o();
        m3.k k0 = new m3.k(this, 21);
        new u5.s(k04.tabMyNotice, k05.vpMyNotice, k0).attach();
    }

    public final h0 p() {
        J j0 = this.g(this.o().vpMyNotice.getCurrentItem());
        return j0 instanceof h0 ? ((h0)j0) : null;
    }

    public final int q(int v) {
        if(this.getContext() == null) {
            return 0;
        }
        switch(v) {
            case 0: {
                return SettingManager.getNoticeCafeActionCount();
            }
            case 1: {
                return SettingManager.getNoticeOcafeActionCount();
            }
            case 2: {
                return SettingManager.getNoticeChatCount();
            }
            default: {
                return 0;
            }
        }
    }

    public final void requestRefresh() {
        h0 h00 = this.p();
        if(h00 != null) {
            h00.onRefresh();
        }
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }
}

