package net.daum.android.cafe.activity.notice.chat;

import Ib.p0;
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
import kotlin.reflect.z;
import n1.c;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.notice.MyNoticeChatSubTab;
import net.daum.android.cafe.activity.notice.MyNoticeTab.Chat;
import net.daum.android.cafe.activity.notice.MyNoticeTab;
import net.daum.android.cafe.activity.notice.MyNoticeViewModel;
import net.daum.android.cafe.activity.notice.Y;
import net.daum.android.cafe.activity.notice.h0;
import net.daum.android.cafe.activity.notice.p;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.d0;
import net.daum.android.cafe.model.mynotice.NoticeChatCount;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.util.s;
import yd.e;

@Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013*\u0001#\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u0004B\u0007\u00A2\u0006\u0004\b\u0005\u0010\u0006J\b\u0010%\u001A\u00020&H\u0016J\u001A\u0010\'\u001A\n\u0012\u0004\u0012\u00020(\u0018\u00010\u00022\b\b\u0002\u0010)\u001A\u00020\u0013H\u0002J$\u0010*\u001A\u00020+2\u0006\u0010,\u001A\u00020-2\b\u0010.\u001A\u0004\u0018\u00010/2\b\u00100\u001A\u0004\u0018\u000101H\u0016J\u001A\u00102\u001A\u00020&2\u0006\u00103\u001A\u00020+2\b\u00100\u001A\u0004\u0018\u000101H\u0016J\b\u00104\u001A\u00020&H\u0002J\b\u00105\u001A\u00020&H\u0016J\b\u00106\u001A\u00020&H\u0016J\u0006\u00107\u001A\u00020&J\b\u00108\u001A\u00020&H\u0002J\u0010\u00109\u001A\u00020&2\u0006\u0010:\u001A\u00020;H\u0002J\n\u0010<\u001A\u0004\u0018\u00010=H\u0002J\u0010\u0010>\u001A\u00020&2\u0006\u0010?\u001A\u00020@H\u0002J\b\u0010A\u001A\u00020&H\u0002J\u0018\u0010B\u001A\u00020&2\u0006\u0010C\u001A\u00020\u001E2\u0006\u0010D\u001A\u00020\u0003H\u0016J\u0010\u0010E\u001A\u00020&2\u0006\u0010D\u001A\u00020=H\u0002J \u0010F\u001A\u00020&2\u0006\u0010G\u001A\u00020\u00132\u0006\u0010H\u001A\u00020\u00132\u0006\u0010I\u001A\u00020\u0013H\u0002J\b\u0010J\u001A\u00020&H\u0016J\u0010\u0010K\u001A\u00020&2\u0006\u0010L\u001A\u00020\u001EH\u0016J\b\u0010M\u001A\u00020&H\u0016J\b\u0010N\u001A\u00020&H\u0016J\b\u0010O\u001A\u00020&H\u0016J\u0010\u0010P\u001A\u00020&2\u0006\u0010Q\u001A\u00020\u001EH\u0002J\b\u0010R\u001A\u00020&H\u0016R\u001B\u0010\u0007\u001A\u00020\b8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000B\u0010\f\u001A\u0004\b\t\u0010\nR\u001B\u0010\r\u001A\u00020\u000E8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0011\u0010\f\u001A\u0004\b\u000F\u0010\u0010R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082\u0004\u00A2\u0006\u0002\n\u0000R+\u0010\u0016\u001A\u00020\u00152\u0006\u0010\u0014\u001A\u00020\u00158B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\u001B\u0010\u001C\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001AR\u0014\u0010\u001D\u001A\u00020\u001E8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001D\u0010\u001FR\u000E\u0010 \u001A\u00020!X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010\"\u001A\u00020#X\u0082\u0004\u00A2\u0006\u0004\n\u0002\u0010$\u00A8\u0006S"}, d2 = {"Lnet/daum/android/cafe/activity/notice/chat/NoticeChatFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/notice/OnMyNoticeSubFragmentInterface;", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab$Chat;", "Lnet/daum/android/cafe/widget/cafelayout/ScrollTop;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/notice/chat/NoticeChatViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/notice/chat/NoticeChatViewModel;", "viewModel$delegate", "indexForParentViewPager", "", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentNoticeChatBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentNoticeChatBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentNoticeChatBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "isEditButtonEnable", "", "()Z", "swipeInteractionTouchEvent", "Lnet/daum/android/cafe/activity/notice/NoticeSwipeInteractionTouchEvent;", "onPageChangeCallback", "net/daum/android/cafe/activity/notice/chat/NoticeChatFragment$onPageChangeCallback$1", "Lnet/daum/android/cafe/activity/notice/chat/NoticeChatFragment$onPageChangeCallback$1;", "onSelect", "", "getCurrentNoticeActionFragment", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab;", "position", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "view", "initObserve", "onResume", "onPause", "initView", "intSubTab", "initViewPager", "viewPager", "Landroidx/viewpager2/widget/ViewPager2;", "findViewModeByStartTab", "Lnet/daum/android/cafe/activity/notice/MyNoticeChatSubTab;", "renderUnreadChatCount", "noticeChatCount", "Lnet/daum/android/cafe/model/mynotice/NoticeChatCount;", "loadUnreadChatCount", "forceLoading", "forceLoad", "tab", "switchTab", "updateChatTabCount", "personalCount", "groupCount", "totalCount", "onRefresh", "onClickEdit", "isEdit", "onClickSelectAll", "onClickDelete", "closeListEditMode", "changePagerEnable", "parentEnable", "scrollTop", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeChatFragment extends a implements h0, e {
    public static final int $stable;
    public final l q;
    public final l r;
    public final int s;
    public final i t;
    public final Y u;
    public final net.daum.android.cafe.activity.notice.chat.e v;
    public static final z[] w;

    static {
        NoticeChatFragment.w = new z[]{androidx.compose.ui.contentcapture.a.z(NoticeChatFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentNoticeChatBinding;", 0)};
        NoticeChatFragment.$stable = 8;
    }

    public NoticeChatFragment() {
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
        net.daum.android.cafe.activity.notice.chat.NoticeChatFragment.special..inlined.viewModels.default.2 noticeChatFragment$special$$inlined$viewModels$default$20 = new U7.a() {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, noticeChatFragment$special$$inlined$viewModels$default$20);
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(NoticeChatViewModel.class), new U7.a() {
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
        this.s = MyNoticeChatSubTab.Chat.ordinal();
        this.t = k.autoCleared(this);
        this.u = new Y(new f(this));
        this.v = new net.daum.android.cafe.activity.notice.chat.e(this);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.notice.chat.NoticeChatFragment.special..inlined.viewModels.default.1 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.notice.chat.NoticeChatFragment.special..inlined.viewModels.default.1(J j0) {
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

    public static final MyNoticeViewModel access$getActivityViewModel(NoticeChatFragment noticeChatFragment0) {
        return (MyNoticeViewModel)noticeChatFragment0.q.getValue();
    }

    public static final void access$renderUnreadChatCount(NoticeChatFragment noticeChatFragment0, NoticeChatCount noticeChatCount0) {
        noticeChatFragment0.getClass();
        if(noticeChatCount0.isResultOk()) {
            int v = noticeChatCount0.getPersonalCount();
            int v1 = noticeChatCount0.getGroupCount();
            int v2 = noticeChatCount0.getTotalCount();
            if(v <= 0) {
                v = 0;
            }
            if(v1 <= 0) {
                v1 = 0;
            }
            if(v2 <= 0) {
                v2 = 0;
            }
            noticeChatFragment0.n().noticeChatTab2DepthLayout.setCount(MyNoticeChatSubTab.Chat.ordinal(), v);
            noticeChatFragment0.n().noticeChatTab2DepthLayout.setCount(MyNoticeChatSubTab.CafeChat.ordinal(), v1);
            ((MyNoticeViewModel)noticeChatFragment0.q.getValue()).onMyNoticeEvent(new p(new Chat(null, 1, null).getTabIndex(), v2));
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void closeListEditMode() {
        h0 h00 = NoticeChatFragment.o(this);
        if(h00 != null) {
            h00.closeListEditMode();
        }
        this.m(false);
    }

    public void forceLoading(boolean z, Chat myNoticeTab$Chat0) {
        A.checkNotNullParameter(myNoticeTab$Chat0, "tab");
        if(z) {
            this.p().loadUnReadCount();
            J j0 = this.g(myNoticeTab$Chat0.getSubTab().ordinal());
            h0 h00 = j0 instanceof h0 ? ((h0)j0) : null;
            if(h00 != null) {
                h00.forceLoading(true, myNoticeTab$Chat0);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void forceLoading(boolean z, MyNoticeTab myNoticeTab0) {
        this.forceLoading(z, ((Chat)myNoticeTab0));
    }

    public final void initView() {
        p0 p00 = this.n();
        A.checkNotNullExpressionValue(p00.viewPager, "viewPager");
        p00.viewPager.setOffscreenPageLimit(1);
        s s0 = new s(this, kotlin.collections.h0.listOf(new Class[]{NoticeChatSubTabFragment.class, NoticeChatSubTabFragment.class}), new Pair[0]);
        p00.viewPager.setAdapter(s0);
        p0 p01 = this.n();
        A.checkNotNullExpressionValue(p01.viewPager, "viewPager");
        d0.getRecyclerView(p01.viewPager).addOnItemTouchListener(this.u);
        p0 p02 = this.n();
        A.checkNotNullExpressionValue(p02.viewPager, "viewPager");
        d0.getRecyclerView(p02.viewPager).addOnScrollListener(this.u);
        this.n().noticeChatTab2DepthLayout.setCount(MyNoticeChatSubTab.Chat.ordinal(), 0);
        this.n().noticeChatTab2DepthLayout.setCount(MyNoticeChatSubTab.CafeChat.ordinal(), 0);
        p0 p03 = this.n();
        d d0 = new d(this, 0);
        p03.noticeChatTab2DepthLayout.setOnSelectedTabChange(d0);
        MyNoticeTab myNoticeTab0 = ((MyNoticeViewModel)this.q.getValue()).getStartTab();
        Chat myNoticeTab$Chat0 = myNoticeTab0 instanceof Chat ? ((Chat)myNoticeTab0) : null;
        MyNoticeChatSubTab myNoticeChatSubTab0 = myNoticeTab$Chat0 == null ? null : myNoticeTab$Chat0.getSubTab();
        if(myNoticeChatSubTab0 != null) {
            CafeBaseFragment.runSafely$default(this, 0L, new NoticeChatFragment.switchTab.1(this, myNoticeChatSubTab0, null), 1, null);
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public boolean isEditButtonEnable() {
        h0 h00 = NoticeChatFragment.o(this);
        return h00 == null ? false : h00.isEditButtonEnable();
    }

    public final void m(boolean z) {
        ((MyNoticeViewModel)this.q.getValue()).setPagerEnabled(z);
        this.n().viewPager.setUserInputEnabled(!z);
    }

    public final p0 n() {
        return (p0)this.t.getValue(this, NoticeChatFragment.w[0]);
    }

    public static h0 o(NoticeChatFragment noticeChatFragment0) {
        J j0 = noticeChatFragment0.g(noticeChatFragment0.p().getSubTab().ordinal());
        return j0 instanceof h0 ? ((h0)j0) : null;
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickDelete() {
        h0 h00 = NoticeChatFragment.o(this);
        if(h00 != null) {
            h00.onClickDelete();
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickEdit(boolean z) {
        h0 h00 = NoticeChatFragment.o(this);
        if(h00 != null) {
            h00.onClickEdit(z);
        }
        this.m(true);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickSelectAll() {
        h0 h00 = NoticeChatFragment.o(this);
        if(h00 != null) {
            h00.onClickSelectAll();
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        p0 p00 = p0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(p00, "inflate(...)");
        this.t.setValue(this, NoticeChatFragment.w[0], p00);
        View view0 = this.n().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        this.n().viewPager.unregisterOnPageChangeCallback(this.v);
        this.p().setVisibleState(false);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onRefresh() {
        h0 h00 = NoticeChatFragment.o(this);
        if(h00 != null) {
            h00.onRefresh();
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.m(false);
        this.p().loadUnReadCount();
        this.n().viewPager.registerOnPageChangeCallback(this.v);
        this.u.initValue();
        this.p().setVisibleState(true);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onSelect() {
        this.u.initValue();
        this.m(false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.initView();
        FlowKt.launchWithLifecycle$default(this.p().getSelectedSubTab(), this, null, new NoticeChatFragment.initObserve.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getNoticeChatCountEvent(), this, null, new NoticeChatFragment.initObserve.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getUserChatBadgeOn(), this, null, new NoticeChatFragment.initObserve.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.p().getCafeChatBadgeOn(), this, null, new NoticeChatFragment.initObserve.4(this, null), 2, null);
    }

    public final NoticeChatViewModel p() {
        return (NoticeChatViewModel)this.r.getValue();
    }

    @Override  // yd.e
    public void scrollTop() {
        J j0 = this.g(this.p().getSubTab().ordinal());
        e e0 = j0 instanceof e ? ((e)j0) : null;
        if(e0 != null) {
            e0.scrollTop();
        }
    }
}

