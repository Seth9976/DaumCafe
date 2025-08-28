package net.daum.android.cafe.activity.notice.chat;

import Ba.a;
import Ib.q0;
import J7.o;
import Kd.c;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Toast;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.lifecycle.y;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.z;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.notice.MyNoticeTab.Chat;
import net.daum.android.cafe.activity.notice.MyNoticeTab;
import net.daum.android.cafe.activity.notice.MyNoticeViewModel;
import net.daum.android.cafe.activity.notice.W;
import net.daum.android.cafe.activity.notice.X;
import net.daum.android.cafe.activity.notice.h0;
import net.daum.android.cafe.activity.notice.i0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.chat.ChatInfo;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.util.o0;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import yd.e;

@Metadata(d1 = {"\u0000\u00CA\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000B\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000B\n\u0002\u0010\u0007\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\u00020\u0005:\u0002\u0085\u0001B\u0007\u00A2\u0006\u0004\b\u0006\u0010\u0007J$\u00106\u001A\u0002072\u0006\u00108\u001A\u0002092\b\u0010:\u001A\u0004\u0018\u00010;2\b\u0010<\u001A\u0004\u0018\u00010=H\u0016J\u000E\u0010>\u001A\u00020?2\u0006\u0010@\u001A\u00020AJ\u000E\u0010B\u001A\u00020?2\u0006\u0010@\u001A\u00020AJ\u001A\u0010C\u001A\u00020?2\u0006\u0010D\u001A\u0002072\b\u0010<\u001A\u0004\u0018\u00010=H\u0016J\b\u0010E\u001A\u00020?H\u0002J\u0010\u0010F\u001A\u00020?2\u0006\u0010G\u001A\u00020HH\u0002J\b\u0010I\u001A\u00020?H\u0002J\b\u0010J\u001A\u00020?H\u0002J\u0012\u0010K\u001A\u00020?2\b\u0010<\u001A\u0004\u0018\u00010=H\u0016J\u0006\u0010L\u001A\u00020?J\b\u0010M\u001A\u00020?H\u0002J\u000E\u0010N\u001A\u00020?2\u0006\u0010O\u001A\u00020+J \u0010P\u001A\u00020?2\u0016\u0010Q\u001A\u0012\u0012\u0004\u0012\u00020A0Rj\b\u0012\u0004\u0012\u00020A`SH\u0002J\u0018\u0010T\u001A\u00020?2\u0006\u0010U\u001A\u00020+2\u0006\u0010V\u001A\u00020\u0003H\u0016J\b\u0010W\u001A\u00020?H\u0016J\b\u0010X\u001A\u00020?H\u0016J\b\u0010Y\u001A\u00020?H\u0016J\u0010\u0010Z\u001A\u00020?2\u0006\u0010[\u001A\u00020AH\u0002J\b\u0010\\\u001A\u00020?H\u0002J\b\u0010]\u001A\u00020?H\u0002J\b\u0010^\u001A\u00020?H\u0002J\u0012\u0010_\u001A\u00020?2\b\u0010[\u001A\u0004\u0018\u00010AH\u0002J\u0010\u0010`\u001A\u00020?2\u0006\u0010a\u001A\u00020AH\u0002J\u000E\u0010b\u001A\u00020?2\u0006\u0010c\u001A\u00020dJ\u0006\u0010e\u001A\u00020?J\u000E\u0010f\u001A\u00020?2\u0006\u0010g\u001A\u00020+J\u0016\u0010h\u001A\u00020?2\u000E\u0010i\u001A\n\u0018\u00010jj\u0004\u0018\u0001`kJ\u001C\u0010l\u001A\u00020?2\f\u0010m\u001A\b\u0012\u0004\u0012\u00020A0n2\u0006\u0010O\u001A\u00020+J\u0010\u0010o\u001A\u00020?2\u0006\u0010*\u001A\u00020+H\u0016J\b\u0010p\u001A\u00020?H\u0016J\u0010\u0010q\u001A\u00020?2\u0006\u0010r\u001A\u00020+H\u0002J\b\u0010s\u001A\u00020?H\u0016J\b\u0010t\u001A\u00020?H\u0016J\u0010\u0010z\u001A\u00020?2\u0006\u0010{\u001A\u00020wH\u0002J\u000E\u0010|\u001A\u00020?2\u0006\u0010}\u001A\u00020+J$\u0010~\u001A\b\u0012\u0004\u0012\u00020A0n2\u0006\u0010*\u001A\u00020+2\f\u0010\u007F\u001A\b\u0012\u0004\u0012\u00020A0nH\u0002J\t\u0010\u0080\u0001\u001A\u00020?H\u0016J\u001D\u0010\u0081\u0001\u001A\u00020?2\b\u0010\u0082\u0001\u001A\u00030\u0083\u00012\b\u0010\u0084\u0001\u001A\u00030\u0083\u0001H\u0016R\u001B\u0010\b\u001A\u00020\t8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\f\u0010\r\u001A\u0004\b\n\u0010\u000BR\u001B\u0010\u000E\u001A\u00020\u000F8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001A\u0004\b\u0010\u0010\u0011R\u001B\u0010\u0014\u001A\u00020\u00158BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0018\u0010\u0013\u001A\u0004\b\u0016\u0010\u0017R\u000E\u0010\u0019\u001A\u00020\u001AX\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001B\u001A\u00020\u001CX\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001D\u001A\u00020\u001EX\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001F\u001A\u00020 X\u0082.\u00A2\u0006\u0002\n\u0000R+\u0010#\u001A\u00020\"2\u0006\u0010!\u001A\u00020\"8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b(\u0010)\u001A\u0004\b$\u0010%\"\u0004\b&\u0010\'R\u000E\u0010*\u001A\u00020+X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0012\u0010,\u001A\u0004\u0018\u00010+X\u0082\u000E\u00A2\u0006\u0004\n\u0002\u0010-R\u0014\u0010.\u001A\u00020+8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b.\u0010/R\u001E\u00100\u001A\u0002018\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b2\u00103\"\u0004\b4\u00105R\u0014\u0010u\u001A\u00020+8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\bu\u0010/R\u0014\u0010v\u001A\u00020w8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bx\u0010y\u00A8\u0006\u0086\u0001"}, d2 = {"Lnet/daum/android/cafe/activity/notice/chat/NoticeChatSubTabFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/notice/OnMyNoticeSubFragmentInterface;", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab$Chat;", "Lnet/daum/android/cafe/widget/cafelayout/ScrollTop;", "Lnet/daum/android/cafe/activity/notice/NoticeChildViewPagerEvent;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/notice/chat/NoticeChatSubTabViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/notice/chat/NoticeChatSubTabViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "parentViewModel", "Lnet/daum/android/cafe/activity/notice/chat/NoticeChatViewModel;", "getParentViewModel", "()Lnet/daum/android/cafe/activity/notice/chat/NoticeChatViewModel;", "parentViewModel$delegate", "Lkotlin/Lazy;", "activityViewModel", "Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "activityViewModel$delegate", "layoutManager", "Landroidx/recyclerview/widget/LinearLayoutManager;", "progressDialog", "Lnet/daum/android/cafe/widget/progressdialog/CafeProgressDialog;", "loader", "Lnet/daum/android/cafe/activity/notice/chat/NoticeChatSubTabFragment$ChatLoader;", "adapter", "Lnet/daum/android/cafe/activity/notice/chat/adapter/NoticeChatAdapter;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentNoticeChatSubtabBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentNoticeChatSubtabBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentNoticeChatSubtabBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "isEdit", "", "onPageVisible", "Ljava/lang/Boolean;", "isErrorLayoutVisible", "()Z", "chatEventBus", "Lnet/daum/android/cafe/activity/chat/ChatEventBus;", "getChatEventBus", "()Lnet/daum/android/cafe/activity/chat/ChatEventBus;", "setChatEventBus", "(Lnet/daum/android/cafe/activity/chat/ChatEventBus;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onClickItem", "", "item", "Lnet/daum/android/cafe/model/chat/ChatInfo;", "onEditClickItem", "onViewCreated", "view", "initObserve", "renderSuccessData", "event", "Lnet/daum/android/cafe/activity/notice/NoticeChatUIEvent;", "processAfterCompletion", "postEditTopButtonStatus", "onActivityCreated", "afterSetContentView", "initProgressBar", "loadData", "isReload", "deleteList", "selectedList", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", "forceLoading", "forceLoad", "tab", "onResume", "onPause", "onRefresh", "goToChatRoom", "chatInfo", "initErrorLayout", "initRecyclerView", "initRefreshWrapper", "changeEditButtonStatus", "toggleSelect", "noticeCafeAction", "showErrorLayout", "type", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "hideErrorLayout", "showDialog", "isShow", "showErrorToast", "exception", "Ljava/lang/Exception;", "Lkotlin/Exception;", "renderData", "chatInfoList", "", "onClickEdit", "onClickSelectAll", "postBottomDeletedButtonEnabled", "enabled", "onClickDelete", "closeListEditMode", "isEditButtonEnable", "deleteTitle", "", "getDeleteTitle", "()I", "showToastForDeleted", "deletedCount", "setRefresh", "b", "setChatEditMode", "chatInfos", "scrollTop", "cancelTouchEvent", "x", "", "y", "ChatLoader", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeChatSubTabFragment extends b implements X, h0, e {
    public static final int $stable;
    public static final z[] A;
    public I9.e chatEventBus;
    public final NoticeChatSubTabFragment.special..inlined.cafeViewModels.default.1 q;
    public final l r;
    public final l s;
    public LinearLayoutManager t;
    public c u;
    public m v;
    public a w;
    public final i x;
    public boolean y;
    public Boolean z;

    static {
        NoticeChatSubTabFragment.A = new z[]{com.google.common.base.z.t(NoticeChatSubTabFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/notice/chat/NoticeChatSubTabViewModel;", 0), androidx.compose.ui.contentcapture.a.z(NoticeChatSubTabFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentNoticeChatSubtabBinding;", 0)};
        NoticeChatSubTabFragment.$stable = 8;
    }

    public NoticeChatSubTabFragment() {
        super();
        d d0 = new d(this, 4);
        P p0 = new P(this);
        this.q = new NoticeChatSubTabFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, d0, null);
        net.daum.android.cafe.activity.notice.chat.NoticeChatSubTabFragment.special..inlined.viewModels.default.1 noticeChatSubTabFragment$special$$inlined$viewModels$default$10 = new U7.a() {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, noticeChatSubTabFragment$special$$inlined$viewModels$default$10);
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
        this.s = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(MyNoticeViewModel.class), new U7.a() {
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
        this.x = k.autoCleared(this);
    }

    public static final a access$getAdapter$p(NoticeChatSubTabFragment noticeChatSubTabFragment0) {
        return noticeChatSubTabFragment0.w;
    }

    public static final NoticeChatViewModel access$getParentViewModel(NoticeChatSubTabFragment noticeChatSubTabFragment0) {
        return (NoticeChatViewModel)noticeChatSubTabFragment0.r.getValue();
    }

    public static final NoticeChatSubTabViewModel access$getViewModel(NoticeChatSubTabFragment noticeChatSubTabFragment0) {
        return noticeChatSubTabFragment0.n();
    }

    public static final void access$postBottomDeletedButtonEnabled(NoticeChatSubTabFragment noticeChatSubTabFragment0, boolean z) {
        ((MyNoticeViewModel)noticeChatSubTabFragment0.s.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.n(z));
    }

    public static final void access$processAfterCompletion(NoticeChatSubTabFragment noticeChatSubTabFragment0) {
        noticeChatSubTabFragment0.m().noticeChatProgressBar.setVisibility(8);
        noticeChatSubTabFragment0.setRefresh(false);
        if(A.areEqual(noticeChatSubTabFragment0.z, Boolean.TRUE)) {
            ((MyNoticeViewModel)noticeChatSubTabFragment0.s.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.l(noticeChatSubTabFragment0.isEditButtonEnable()));
        }
    }

    public static final void access$renderSuccessData(NoticeChatSubTabFragment noticeChatSubTabFragment0, W w0) {
        noticeChatSubTabFragment0.getClass();
        if(w0.getChatInfoList().isEmpty()) {
            noticeChatSubTabFragment0.showErrorLayout(ErrorLayoutType.EMPTY_NOTICE_CHAT);
            return;
        }
        noticeChatSubTabFragment0.hideErrorLayout();
        Boolean boolean0 = (Boolean)w0.getState().getData();
        noticeChatSubTabFragment0.renderData(w0.getChatInfoList(), (boolean0 == null ? true : boolean0.booleanValue()));
    }

    public static final void access$showToastForDeleted(NoticeChatSubTabFragment noticeChatSubTabFragment0, int v) {
        a a0 = noticeChatSubTabFragment0.w;
        String s = null;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            a0 = null;
        }
        ArrayList arrayList0 = a0.getSelectedList();
        if(arrayList0.size() == v) {
            Toast.makeText(noticeChatSubTabFragment0.getContext(), Z0.MyNoticeChat_toast_delete_item, 0).show();
            return;
        }
        Context context0 = noticeChatSubTabFragment0.getContext();
        Context context1 = noticeChatSubTabFragment0.getContext();
        if(context1 != null) {
            s = context1.getString(Z0.MyNoticeView_delete_result_fail, new Object[]{arrayList0.size(), v});
        }
        Toast.makeText(context0, s, 0).show();
    }

    public final void afterSetContentView() {
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        c c0 = c.Companion.getInstance(context0);
        c0.afterSetContentView();
        this.u = c0;
        q0 q00 = this.m();
        net.daum.android.cafe.activity.notice.chat.i i0 = new net.daum.android.cafe.activity.notice.chat.i(this, 0);
        q00.noticeChatErrorLayout.setOnButtonClickListener(i0);
        this.y = false;
        this.w = new a(new net.daum.android.cafe.activity.notice.chat.n(this));
        q0 q01 = this.m();
        o o0 = new o(new AccelerateDecelerateInterpolator());
        q01.noticeChatList.setItemAnimator(o0);
        this.t = new LinearLayoutManager(this.getContext(), 1, false);
        RecyclerView recyclerView0 = this.m().noticeChatList;
        a a0 = this.w;
        LinearLayoutManager linearLayoutManager0 = null;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            a0 = null;
        }
        recyclerView0.setAdapter(a0);
        this.v = new m(new net.daum.android.cafe.activity.notice.chat.o(this));
        RecyclerView recyclerView1 = this.m().noticeChatList;
        m m0 = this.v;
        if(m0 == null) {
            A.throwUninitializedPropertyAccessException("loader");
            m0 = null;
        }
        recyclerView1.addOnItemTouchListener(m0);
        RecyclerView recyclerView2 = this.m().noticeChatList;
        m m1 = this.v;
        if(m1 == null) {
            A.throwUninitializedPropertyAccessException("loader");
            m1 = null;
        }
        recyclerView2.addOnScrollListener(m1);
        RecyclerView recyclerView3 = this.m().noticeChatList;
        LinearLayoutManager linearLayoutManager1 = this.t;
        if(linearLayoutManager1 == null) {
            A.throwUninitializedPropertyAccessException("layoutManager");
        }
        else {
            linearLayoutManager0 = linearLayoutManager1;
        }
        recyclerView3.setLayoutManager(linearLayoutManager0);
        this.m().noticeChatList.clearOnScrollListeners();
        q0 q02 = this.m();
        net.daum.android.cafe.activity.notice.chat.l l0 = new net.daum.android.cafe.activity.notice.chat.l(this);
        q02.noticeChatRefreshList.setOnRefreshListener(l0);
        q0 q03 = this.m();
        net.daum.android.cafe.activity.notice.chat.i i1 = new net.daum.android.cafe.activity.notice.chat.i(this, 1);
        q03.noticeChatErrorLayout.setOnButtonClickListener(i1);
        z0.changeProgressColor(this.m().noticeChatProgressBar, Q0.line_red);
        this.m().noticeChatProgressBar.setVisibility(0);
    }

    @Override  // net.daum.android.cafe.activity.notice.X
    public void cancelTouchEvent(float f, float f1) {
        q0 q00 = this.m();
        A.checkNotNullExpressionValue(q00.noticeChatRefreshList, "noticeChatRefreshList");
        i0.INSTANCE.obtainTouchEvent(f, f1, 0, q00.noticeChatRefreshList);
        q0 q01 = this.m();
        A.checkNotNullExpressionValue(q01.noticeChatRefreshList, "noticeChatRefreshList");
        i0.INSTANCE.obtainTouchEvent(f, f1, 1, q01.noticeChatRefreshList);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void closeListEditMode() {
        this.y = false;
        a a0 = this.w;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            a0 = null;
        }
        a0.setEditMode(false);
        this.m().noticeChatRefreshList.setEnabled(true);
    }

    public void forceLoading(boolean z, Chat myNoticeTab$Chat0) {
        A.checkNotNullParameter(myNoticeTab$Chat0, "tab");
        this.loadData(true);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void forceLoading(boolean z, MyNoticeTab myNoticeTab0) {
        this.forceLoading(z, ((Chat)myNoticeTab0));
    }

    public final I9.e getChatEventBus() {
        I9.e e0 = this.chatEventBus;
        if(e0 != null) {
            return e0;
        }
        A.throwUninitializedPropertyAccessException("chatEventBus");
        return null;
    }

    public final void hideErrorLayout() {
        this.m().noticeChatErrorLayout.hide();
        this.m().noticeChatRefreshList.setEnabled(!this.y);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public boolean isEditButtonEnable() {
        return !ViewKt.isVisible(this.m().noticeChatErrorLayout);
    }

    public final void loadData(boolean z) {
        this.n().loadChatInfo(z);
    }

    public final q0 m() {
        return (q0)this.x.getValue(this, NoticeChatSubTabFragment.A[1]);
    }

    public final NoticeChatSubTabViewModel n() {
        return (NoticeChatSubTabViewModel)this.q.getValue(this, NoticeChatSubTabFragment.A[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onActivityCreated(Bundle bundle0) {
        super.onActivityCreated(bundle0);
        this.loadData(true);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickDelete() {
        int v1;
        if(this.n().isUserChat()) {
            a a0 = this.w;
            if(a0 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
                a0 = null;
            }
            int v = a0.getSelectedList().size();
            a a1 = this.w;
            if(a1 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
                a1 = null;
            }
            v1 = v == a1.getItemCount() ? Z0.chat_message_delete_all_user_chat_room_title : Z0.chat_message_delete_chat_room_title;
        }
        else {
            a a2 = this.w;
            if(a2 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
                a2 = null;
            }
            int v2 = a2.getSelectedList().size();
            a a3 = this.w;
            if(a3 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
                a3 = null;
            }
            v1 = v2 == a3.getItemCount() ? Z0.chat_message_delete_all_cafe_chat_room_title : Z0.chat_message_delete_chat_room_title;
        }
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        new xd.m(context0, 0, 2, null).setTitle(v1).setMessage(Z0.chat_message_delete_chat_room_message).setPositiveButton(Z0.delete, new j(this)).setNegativeButton(Z0.cancel, new g9.e(26)).setCancelable(true).show();
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickEdit(boolean z) {
        this.y = z;
        a a0 = this.w;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            a0 = null;
        }
        a0.setEditMode(z);
        this.m().noticeChatRefreshList.setEnabled(!z);
    }

    public final void onClickItem(ChatInfo chatInfo0) {
        A.checkNotNullParameter(chatInfo0, "item");
        Layer layer0 = this.n().isUserChat() ? Layer.personal_message_noti : Layer.group_message_noti;
        t.click$default(Section.top, Page.my_noti, layer0, null, null, null, 56, null);
        O o0 = this.getActivity();
        if(o0 != null) {
            O9.a.goToChatRoom(o0, chatInfo0);
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickSelectAll() {
        a a0 = this.w;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            a0 = null;
        }
        boolean z = a0.changeAllEditCheckBoxStatus();
        ((MyNoticeViewModel)this.s.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.n(z));
        ((MyNoticeViewModel)this.s.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.o(z));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        q0 q00 = q0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(q00, "inflate(...)");
        this.x.setValue(this, NoticeChatSubTabFragment.A[1], q00);
        View view0 = this.m().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    public final void onEditClickItem(ChatInfo chatInfo0) {
        A.checkNotNullParameter(chatInfo0, "item");
        if(chatInfo0 != null) {
            a a0 = this.w;
            a a1 = null;
            if(a0 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
                a0 = null;
            }
            Object object0 = null;
            for(Object object1: a0.getAllItems()) {
                if(A.areEqual(((ChatInfo)object1), chatInfo0)) {
                    object0 = object1;
                    break;
                }
            }
            if(((ChatInfo)object0) != null) {
                ((ChatInfo)object0).setChecked(Boolean.valueOf(!((ChatInfo)object0).getChecked()));
            }
            l l0 = this.s;
            MyNoticeViewModel myNoticeViewModel0 = (MyNoticeViewModel)l0.getValue();
            a a2 = this.w;
            if(a2 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
                a2 = null;
            }
            myNoticeViewModel0.onMyNoticeEvent(new net.daum.android.cafe.activity.notice.o(a2.isSelectedAll()));
            a a3 = this.w;
            if(a3 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
            }
            else {
                a1 = a3;
            }
            boolean z = a1.changeDeleteButtonStatus();
            ((MyNoticeViewModel)l0.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.n(z));
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        this.z = Boolean.FALSE;
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onRefresh() {
        this.loadData(true);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.z = Boolean.TRUE;
        if(A.areEqual(Boolean.TRUE, Boolean.TRUE)) {
            ((MyNoticeViewModel)this.s.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.l(this.isEditButtonEnable()));
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onSelect() {
        h0.super.onSelect();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.afterSetContentView();
        FlowKt.launchWithLifecycle$default(this.n().getNoticeChatEvent(), this, null, new NoticeChatSubTabFragment.initObserve.1(this, null), 2, null);
        net.daum.android.cafe.v5.presentation.base.r r0 = this.getChatEventBus().getEvents();
        y y0 = this.getLifecycle();
        A.checkNotNullExpressionValue(y0, "<get-lifecycle>(...)");
        FlowKt.launchWithLifecycle$default(r0, y0, null, new NoticeChatSubTabFragment.initObserve.2(this, null), 2, null);
    }

    public final void renderData(List list0, boolean z) {
        A.checkNotNullParameter(list0, "chatInfoList");
        a a0 = null;
        if(z) {
            a a1 = this.w;
            if(a1 == null) {
                A.throwUninitializedPropertyAccessException("adapter");
            }
            else {
                a0 = a1;
            }
            boolean z1 = this.y;
            for(Object object0: list0) {
                ((ChatInfo)object0).setEditCheckBoxVisible(Boolean.valueOf(z1));
            }
            a0.setDataList(list0);
            return;
        }
        a a2 = this.w;
        if(a2 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        else {
            a0 = a2;
        }
        boolean z2 = this.y;
        for(Object object1: list0) {
            ((ChatInfo)object1).setEditCheckBoxVisible(Boolean.valueOf(z2));
        }
        a0.addDataList(list0);
    }

    @Override  // yd.e
    public void scrollTop() {
        o0.jumpScroll(this.m().noticeChatList);
    }

    public final void setChatEventBus(I9.e e0) {
        A.checkNotNullParameter(e0, "<set-?>");
        this.chatEventBus = e0;
    }

    public final void setRefresh(boolean z) {
        this.m().noticeChatRefreshList.setRefreshing(z);
    }

    public final void showDialog(boolean z) {
        c c0 = null;
        if(z) {
            c c1 = this.u;
            if(c1 == null) {
                A.throwUninitializedPropertyAccessException("progressDialog");
            }
            else {
                c0 = c1;
            }
            c0.show();
            return;
        }
        c c2 = this.u;
        if(c2 == null) {
            A.throwUninitializedPropertyAccessException("progressDialog");
        }
        else {
            c0 = c2;
        }
        c0.dismiss();
    }

    public final void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        A.checkNotNullParameter(errorLayoutType0, "type");
        this.m().noticeChatErrorLayout.setVisibility(0);
        this.m().noticeChatErrorLayout.show(errorLayoutType0);
        this.m().noticeChatProgressBar.setVisibility(8);
        this.m().noticeChatRefreshList.setEnabled(false);
        ((MyNoticeViewModel)this.s.getValue()).onMyNoticeEvent(net.daum.android.cafe.activity.notice.m.INSTANCE);
    }

    public final void showErrorToast(Exception exception0) {
        x0.showErrorToast(this.getContext(), exception0);
    }
}

