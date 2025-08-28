package net.daum.android.cafe.activity.notice.cafeaction;

import Ib.n0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import n1.c;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.notice.MyNoticeCafeActionSubTab;
import net.daum.android.cafe.activity.notice.MyNoticeTab.CafeAction;
import net.daum.android.cafe.activity.notice.MyNoticeTab;
import net.daum.android.cafe.activity.notice.MyNoticeViewModel;
import net.daum.android.cafe.activity.notice.Y;
import net.daum.android.cafe.activity.notice.h0;
import net.daum.android.cafe.activity.notice.p;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.d0;
import net.daum.android.cafe.util.s;
import yd.e;

@Metadata(d1 = {"\u0000\u0085\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000E*\u0001 \b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0007\u00A2\u0006\u0004\b\u0005\u0010\u0006J\b\u0010$\u001A\u00020%H\u0016J\u001A\u0010&\u001A\n\u0012\u0004\u0012\u00020\'\u0018\u00010\u00022\b\b\u0002\u0010(\u001A\u00020\bH\u0002J$\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020,2\b\u0010-\u001A\u0004\u0018\u00010.2\b\u0010/\u001A\u0004\u0018\u000100H\u0016J\b\u00101\u001A\u00020%H\u0016J\b\u00102\u001A\u00020%H\u0016J\u001A\u00103\u001A\u00020%2\u0006\u00104\u001A\u00020*2\b\u0010/\u001A\u0004\u0018\u000100H\u0016J\b\u00105\u001A\u00020%H\u0002J\b\u00106\u001A\u00020%H\u0002J\b\u00107\u001A\u00020%H\u0002J\u0010\u00108\u001A\u00020%2\u0006\u00109\u001A\u00020:H\u0002J\u0010\u0010;\u001A\u00020%2\u0006\u0010<\u001A\u00020=H\u0002J\b\u0010>\u001A\u00020%H\u0002J\n\u0010?\u001A\u0004\u0018\u00010=H\u0002J\b\u0010@\u001A\u00020%H\u0016J\b\u0010A\u001A\u00020%H\u0016J\u0010\u0010B\u001A\u00020%2\u0006\u0010C\u001A\u00020\u001DH\u0002J\u0018\u0010D\u001A\u00020%2\u0006\u0010E\u001A\u00020\u001D2\u0006\u0010<\u001A\u00020\u0003H\u0016J\b\u0010F\u001A\u00020%H\u0016J\u0010\u0010G\u001A\u00020%2\u0006\u0010H\u001A\u00020\u001DH\u0016J\b\u0010I\u001A\u00020%H\u0016J\b\u0010J\u001A\u00020%H\u0016R\u000E\u0010\u0007\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\t\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\n\u001A\u00020\bX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001B\u0010\u000B\u001A\u00020\f8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000F\u0010\u0010\u001A\u0004\b\r\u0010\u000ER\u001B\u0010\u0011\u001A\u00020\u00128BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0015\u0010\u0010\u001A\u0004\b\u0013\u0010\u0014R\u001A\u0010\u0016\u001A\u00020\u0017X\u0086.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0018\u0010\u0019\"\u0004\b\u001A\u0010\u001BR\u0014\u0010\u001C\u001A\u00020\u001D8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001C\u0010\u001ER\u0010\u0010\u001F\u001A\u00020 X\u0082\u0004\u00A2\u0006\u0004\n\u0002\u0010!R\u000E\u0010\"\u001A\u00020#X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006K"}, d2 = {"Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/notice/OnMyNoticeSubFragmentInterface;", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab$CafeAction;", "Lnet/daum/android/cafe/widget/cafelayout/ScrollTop;", "<init>", "()V", "actionIndex", "", "newCommentIndex", "indexForParentViewPager", "activityViewModel", "Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionViewModel;", "viewModel$delegate", "binding", "Lnet/daum/android/cafe/databinding/FragmentNoticeCafeActionBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentNoticeCafeActionBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentNoticeCafeActionBinding;)V", "isEditButtonEnable", "", "()Z", "onPageChangeCallback", "net/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionFragment$onPageChangeCallback$1", "Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionFragment$onPageChangeCallback$1;", "swipeInteractionTouchEvent", "Lnet/daum/android/cafe/activity/notice/NoticeSwipeInteractionTouchEvent;", "onSelect", "", "getCurrentNoticeActionFragment", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab;", "position", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onPause", "onResume", "onViewCreated", "view", "initObserve", "updateCafeTabCount", "initView", "initViewPager", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "switchTab", "tab", "Lnet/daum/android/cafe/activity/notice/MyNoticeCafeActionSubTab;", "initSubTab", "findViewModeByStartTab", "onClickDelete", "closeListEditMode", "changePagerEnable", "parentEnable", "forceLoading", "forceLoad", "onRefresh", "onClickEdit", "isEdit", "onClickSelectAll", "scrollTop", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeCafeActionFragment extends a implements h0, e {
    public static final int $stable = 8;
    public n0 binding;
    public final int q;
    public final int r;
    public final int s;
    public final l t;
    public final l u;
    public final d v;
    public final Y w;

    public NoticeCafeActionFragment() {
        super();
        this.q = MyNoticeCafeActionSubTab.Action.ordinal();
        int v = MyNoticeCafeActionSubTab.NewComment.ordinal();
        this.r = v;
        this.s = v;
        this.t = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(MyNoticeViewModel.class), new U7.a() {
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

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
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
        net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionFragment.special..inlined.viewModels.default.2 noticeCafeActionFragment$special$$inlined$viewModels$default$20 = new U7.a() {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, noticeCafeActionFragment$special$$inlined$viewModels$default$20);
        this.u = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(NoticeCafeActionViewModel.class), new U7.a() {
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

            public final c invoke() {
                U7.a a0 = this.$extrasProducer;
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
        this.v = new d(this);
        this.w = new Y(new net.daum.android.cafe.activity.notice.cafeaction.e(this));

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionFragment.special..inlined.viewModels.default.1 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionFragment.special..inlined.viewModels.default.1(J j0) {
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

    public static final int access$getActionIndex$p(NoticeCafeActionFragment noticeCafeActionFragment0) {
        return noticeCafeActionFragment0.q;
    }

    public static final MyNoticeViewModel access$getActivityViewModel(NoticeCafeActionFragment noticeCafeActionFragment0) {
        return (MyNoticeViewModel)noticeCafeActionFragment0.t.getValue();
    }

    public static final int access$getNewCommentIndex$p(NoticeCafeActionFragment noticeCafeActionFragment0) {
        return noticeCafeActionFragment0.r;
    }

    public static final void access$updateCafeTabCount(NoticeCafeActionFragment noticeCafeActionFragment0) {
        int v = noticeCafeActionFragment0.getBinding().noticeCafeActionTab2DepthLayout.getCount(noticeCafeActionFragment0.q);
        int v1 = noticeCafeActionFragment0.getBinding().noticeCafeActionTab2DepthLayout.getCount(noticeCafeActionFragment0.r);
        ((MyNoticeViewModel)noticeCafeActionFragment0.t.getValue()).onMyNoticeEvent(new p(new CafeAction(null, 1, null).getTabIndex(), v1 + v));
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void closeListEditMode() {
        h0 h00 = NoticeCafeActionFragment.n(this);
        if(h00 != null) {
            h00.closeListEditMode();
        }
        this.m(false);
    }

    public void forceLoading(boolean z, CafeAction myNoticeTab$CafeAction0) {
        A.checkNotNullParameter(myNoticeTab$CafeAction0, "tab");
        J j0 = this.g(myNoticeTab$CafeAction0.getSubTab().ordinal());
        h0 h00 = j0 instanceof h0 ? ((h0)j0) : null;
        if(h00 != null) {
            h00.forceLoading(z, myNoticeTab$CafeAction0);
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void forceLoading(boolean z, MyNoticeTab myNoticeTab0) {
        this.forceLoading(z, ((CafeAction)myNoticeTab0));
    }

    public final n0 getBinding() {
        n0 n00 = this.binding;
        if(n00 != null) {
            return n00;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public boolean isEditButtonEnable() {
        h0 h00 = NoticeCafeActionFragment.n(this);
        return h00 == null ? false : h00.isEditButtonEnable();
    }

    public final void m(boolean z) {
        ((MyNoticeViewModel)this.t.getValue()).setPagerEnabled(z);
        this.getBinding().viewPager.setUserInputEnabled(!z);
    }

    public static h0 n(NoticeCafeActionFragment noticeCafeActionFragment0) {
        J j0 = noticeCafeActionFragment0.g(noticeCafeActionFragment0.o().getSubTab().ordinal());
        return j0 instanceof h0 ? ((h0)j0) : null;
    }

    public final NoticeCafeActionViewModel o() {
        return (NoticeCafeActionViewModel)this.u.getValue();
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickDelete() {
        h0 h00 = NoticeCafeActionFragment.n(this);
        if(h00 != null) {
            h00.onClickDelete();
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickEdit(boolean z) {
        h0 h00 = NoticeCafeActionFragment.n(this);
        if(h00 != null) {
            h00.onClickEdit(z);
        }
        this.m(true);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickSelectAll() {
        h0 h00 = NoticeCafeActionFragment.n(this);
        if(h00 != null) {
            h00.onClickSelectAll();
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        n0 n00 = n0.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(n00, "inflate(...)");
        this.setBinding(n00);
        View view0 = this.getBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        this.getBinding().viewPager.unregisterOnPageChangeCallback(this.v);
        this.o().setVisibleState(false);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onRefresh() {
        h0 h00 = NoticeCafeActionFragment.n(this);
        if(h00 != null) {
            h00.onRefresh();
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.m(false);
        this.getBinding().viewPager.registerOnPageChangeCallback(this.v);
        this.w.initValue();
        this.o().setVisibleState(true);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onSelect() {
        this.w.initValue();
        this.m(false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        n0 n00 = this.getBinding();
        A.checkNotNullExpressionValue(n00.viewPager, "viewPager");
        n00.viewPager.setOffscreenPageLimit(1);
        s s0 = new s(this, kotlin.collections.h0.listOf(new Class[]{NoticeCafeActionSubTabFragment.class, NoticeCafeActionSubTabFragment.class}), new Pair[0]);
        n00.viewPager.setAdapter(s0);
        n0 n01 = this.getBinding();
        A.checkNotNullExpressionValue(n01.viewPager, "viewPager");
        d0.getRecyclerView(n01.viewPager).addOnItemTouchListener(this.w);
        n0 n02 = this.getBinding();
        A.checkNotNullExpressionValue(n02.viewPager, "viewPager");
        d0.getRecyclerView(n02.viewPager).addOnScrollListener(this.w);
        n0 n03 = this.getBinding();
        o o0 = new o(this, 3);
        n03.noticeCafeActionTab2DepthLayout.setOnSelectedTabChange(o0);
        MyNoticeTab myNoticeTab0 = ((MyNoticeViewModel)this.t.getValue()).getStartTab();
        CafeAction myNoticeTab$CafeAction0 = myNoticeTab0 instanceof CafeAction ? ((CafeAction)myNoticeTab0) : null;
        MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0 = myNoticeTab$CafeAction0 == null ? null : myNoticeTab$CafeAction0.getSubTab();
        if(myNoticeCafeActionSubTab0 != null) {
            this.p(myNoticeCafeActionSubTab0);
        }
        FlowKt.launchWithLifecycle$default(this.o().getSelectedSubTab(), this, null, new NoticeCafeActionFragment.initObserve.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getCafeActionCount(), this, null, new NoticeCafeActionFragment.initObserve.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getNewCommentCount(), this, null, new NoticeCafeActionFragment.initObserve.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getCafeActionBadgeOn(), this, null, new NoticeCafeActionFragment.initObserve.4(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getNewCommentBadgeOn(), this, null, new NoticeCafeActionFragment.initObserve.5(this, null), 2, null);
    }

    public final void p(MyNoticeCafeActionSubTab myNoticeCafeActionSubTab0) {
        this.w.initValue();
        this.o().setLastAccessTime(myNoticeCafeActionSubTab0);
        if(myNoticeCafeActionSubTab0 != this.o().getSubTab() || this.getBinding().viewPager.getCurrentItem() != myNoticeCafeActionSubTab0.ordinal()) {
            this.o().setSubTab(myNoticeCafeActionSubTab0);
            n0 n00 = this.getBinding();
            com.kakao.keditor.widget.extention.a a0 = new com.kakao.keditor.widget.extention.a(13, this, myNoticeCafeActionSubTab0);
            n00.viewPager.post(a0);
        }
    }

    @Override  // yd.e
    public void scrollTop() {
        J j0 = this.g(this.o().getSubTab().ordinal());
        e e0 = j0 instanceof e ? ((e)j0) : null;
        if(e0 != null) {
            e0.scrollTop();
        }
    }

    public final void setBinding(n0 n00) {
        A.checkNotNullParameter(n00, "<set-?>");
        this.binding = n00;
    }
}

