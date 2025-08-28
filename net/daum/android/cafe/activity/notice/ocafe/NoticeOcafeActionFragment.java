package net.daum.android.cafe.activity.notice.ocafe;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import n1.c;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.activity.notice.K;
import net.daum.android.cafe.activity.notice.MyNoticeTab.OcafeAction;
import net.daum.android.cafe.activity.notice.MyNoticeTab;
import net.daum.android.cafe.activity.notice.MyNoticeViewModel;
import net.daum.android.cafe.activity.notice.T;
import net.daum.android.cafe.activity.notice.h0;
import net.daum.android.cafe.activity.notice.q;
import net.daum.android.cafe.activity.notice.s;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.model.mynotice.NoticeOcafeAction;
import yd.e;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u000E\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\b\u0012\u0004\u0012\u00020\u00060\u00052\u00020\u0007B\u0007\u00A2\u0006\u0004\b\b\u0010\tJ\u0012\u0010\u001D\u001A\u00020\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u0016J\b\u0010!\u001A\u00020\u001EH\u0016J&\u0010\"\u001A\u0004\u0018\u00010#2\u0006\u0010$\u001A\u00020%2\b\u0010&\u001A\u0004\u0018\u00010\'2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u0016J\b\u0010(\u001A\u00020\u001EH\u0016J\u0006\u0010)\u001A\u00020\u001EJ\u0010\u0010*\u001A\u00020\u001E2\u0006\u0010+\u001A\u00020\u0006H\u0016J\u0010\u0010,\u001A\u00020\u001E2\u0006\u0010+\u001A\u00020\u0006H\u0016J\b\u0010-\u001A\u00020\u001EH\u0016J\u001A\u0010.\u001A\u00020\u001E2\u0006\u0010/\u001A\u00020#2\b\u0010\u001F\u001A\u0004\u0018\u00010 H\u0016J\b\u00100\u001A\u00020\u001EH\u0002J\u0010\u00101\u001A\u00020\u001E2\u0006\u0010/\u001A\u00020#H\u0002J\u000E\u00102\u001A\u00020\u001E2\u0006\u00103\u001A\u000204J\u0006\u00105\u001A\u00020\u001EJ\u0014\u00106\u001A\u00020\u001E2\f\u00107\u001A\b\u0012\u0004\u0012\u00020\u000608J\b\u00109\u001A\u00020\u001EH\u0016J\u0018\u0010:\u001A\u00020\u001E2\u0006\u0010;\u001A\u0002042\u0006\u0010<\u001A\u00020\u0003H\u0016J\b\u0010=\u001A\u00020\u001EH\u0016J\u0010\u0010@\u001A\u00020\u001E2\u0006\u0010A\u001A\u000204H\u0016J\b\u0010B\u001A\u00020\u001EH\u0016J\b\u0010C\u001A\u00020\u001EH\u0016J\b\u0010D\u001A\u00020\u001EH\u0016J\u0010\u0010E\u001A\u00020\u001E2\u0006\u0010F\u001A\u00020GH\u0016R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u001B\u0010\u0010\u001A\u00020\u00118BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0014\u0010\u000F\u001A\u0004\b\u0012\u0010\u0013R\u000E\u0010\u0015\u001A\u00020\u0016X\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082.\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0019\u001A\u00020\u001AX\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u001B\u0010\u001CR\u0014\u0010>\u001A\u0002048VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b>\u0010?\u00A8\u0006H"}, d2 = {"Lnet/daum/android/cafe/activity/notice/ocafe/NoticeOcafeActionFragment;", "Lnet/daum/android/cafe/activity/CafeBaseFragment;", "Lnet/daum/android/cafe/activity/notice/OnMyNoticeSubFragmentInterface;", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab$OcafeAction;", "Lnet/daum/android/cafe/widget/cafelayout/ScrollTop;", "Lnet/daum/android/cafe/activity/notice/NoticeCafeItemAdapterListener;", "Lnet/daum/android/cafe/model/mynotice/NoticeOcafeAction;", "Lnet/daum/android/cafe/activity/notice/MyNoticeEventReceiver;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/notice/ocafe/NoticeOcafeActionViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/notice/ocafe/NoticeOcafeActionViewModel;", "viewModel$delegate", "noticeOcafeActionPresenter", "Lnet/daum/android/cafe/activity/notice/ocafe/NoticeOcafeActionPresenter;", "noticeOcafeActionView", "Lnet/daum/android/cafe/activity/notice/ocafe/NoticeOcafeActionView;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onSelect", "init", "onClick", "item", "onEditClick", "onDestroyView", "onViewCreated", "view", "observeNoticeEvent", "afterSetContentView", "loadData", "isReload", "", "removeAllNotice", "removeNotices", "selectedList", "", "closeListEditMode", "forceLoading", "forceLoad", "tab", "onRefresh", "isEditButtonEnable", "()Z", "onClickEdit", "isEdit", "onClickSelectAll", "onClickDelete", "scrollTop", "onMyNoticeEvent", "event", "Lnet/daum/android/cafe/activity/notice/MyNoticeEvent;", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeOcafeActionFragment extends a implements K, h0, s, e {
    public static final int $stable = 8;
    public final l m;
    public final l n;
    public j o;
    public n p;
    public final net.daum.android.cafe.external.tiara.n q;

    public NoticeOcafeActionFragment() {
        super();
        this.m = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(MyNoticeViewModel.class), new U7.a() {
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
        net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionFragment.special..inlined.viewModels.default.2 noticeOcafeActionFragment$special$$inlined$viewModels$default$20 = new U7.a() {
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
        l l0 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, noticeOcafeActionFragment$special$$inlined$viewModels$default$20);
        this.n = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(NoticeOcafeActionViewModel.class), new U7.a() {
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
        this.q = new net.daum.android.cafe.external.tiara.n(Section.top, Page.my_noti, null, false, false, 28, null);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionFragment.special..inlined.viewModels.default.1 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.notice.ocafe.NoticeOcafeActionFragment.special..inlined.viewModels.default.1(J j0) {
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

    public static final NoticeOcafeActionViewModel access$getViewModel(NoticeOcafeActionFragment noticeOcafeActionFragment0) {
        return noticeOcafeActionFragment0.m();
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void closeListEditMode() {
        n n0 = this.p;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n0 = null;
        }
        n0.closeListEditMode();
    }

    public void forceLoading(boolean z, OcafeAction myNoticeTab$OcafeAction0) {
        A.checkNotNullParameter(myNoticeTab$OcafeAction0, "tab");
        n n0 = this.p;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n0 = null;
        }
        if(n0.getAdapter().getItemCount() == 0 || z) {
            this.loadData(false);
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void forceLoading(boolean z, MyNoticeTab myNoticeTab0) {
        this.forceLoading(z, ((OcafeAction)myNoticeTab0));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final net.daum.android.cafe.external.tiara.n i() {
        return this.q;
    }

    public final void init() {
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        n n0 = new n(context0, this);
        this.p = n0;
        n0.setOnRefreshListener(new net.daum.android.cafe.activity.notice.ocafe.c(this));
        n n1 = this.p;
        n n2 = null;
        if(n1 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n1 = null;
        }
        n1.setOnAdapterListener(this);
        n n3 = this.p;
        if(n3 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n3 = null;
        }
        n3.setFragment(this);
        n n4 = this.p;
        if(n4 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
        }
        else {
            n2 = n4;
        }
        this.o = new j(n2, v.getCafeApi());
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public boolean isEditButtonEnable() {
        n n0 = this.p;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n0 = null;
        }
        return n0.isEditButtonEnable();
    }

    public final void loadData(boolean z) {
        j j0 = this.o;
        if(j0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionPresenter");
            j0 = null;
        }
        j0.loadData(z);
    }

    public final NoticeOcafeActionViewModel m() {
        return (NoticeOcafeActionViewModel)this.n.getValue();
    }

    @Override  // net.daum.android.cafe.activity.notice.K
    public void onClick(Object object0) {
        this.onClick(((NoticeOcafeAction)object0));
    }

    public void onClick(NoticeOcafeAction noticeOcafeAction0) {
        A.checkNotNullParameter(noticeOcafeAction0, "item");
        n n0 = this.p;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n0 = null;
        }
        if(n0.isErrorLayoutVisible()) {
            return;
        }
        T t0 = T.INSTANCE;
        Context context0 = this.requireContext();
        A.checkNotNullExpressionValue(context0, "requireContext(...)");
        Intent intent0 = t0.getIntent(context0, noticeOcafeAction0);
        if(intent0 != null) {
            O o0 = this.getActivity();
            if(o0 != null) {
                o0.startActivityForResult(intent0, t0.getRequestCode(noticeOcafeAction0.type()));
            }
        }
        CafeBaseFragment.clickCode$default(this, Layer.table_activity_noti, null, null, null, 14, null);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickDelete() {
        n n0 = this.p;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n0 = null;
        }
        n0.onClickDelete();
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickEdit(boolean z) {
        n n0 = this.p;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n0 = null;
        }
        n0.onClickEdit(z);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickSelectAll() {
        n n0 = this.p;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n0 = null;
        }
        n0.onClickSelectAll();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.init();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        return layoutInflater0.inflate(V0.fragment_notice_ocafe_action, viewGroup0, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        j j0 = this.o;
        if(j0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionPresenter");
            j0 = null;
        }
        j0.onDestory();
    }

    @Override  // net.daum.android.cafe.activity.notice.K
    public void onEditClick(Object object0) {
        this.onEditClick(((NoticeOcafeAction)object0));
    }

    public void onEditClick(NoticeOcafeAction noticeOcafeAction0) {
        A.checkNotNullParameter(noticeOcafeAction0, "item");
        n n0 = this.p;
        n n1 = null;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n0 = null;
        }
        if(n0.isErrorLayoutVisible()) {
            return;
        }
        n n2 = this.p;
        if(n2 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
        }
        else {
            n1 = n2;
        }
        n1.changEditButtonStatus(noticeOcafeAction0);
    }

    @Override  // net.daum.android.cafe.activity.notice.s
    public void onMyNoticeEvent(q q0) {
        A.checkNotNullParameter(q0, "event");
        ((MyNoticeViewModel)this.m.getValue()).onMyNoticeEvent(q0);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onRefresh() {
        this.loadData(true);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        ((MyNoticeViewModel)this.m.getValue()).setPagerEnabled(true);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onSelect() {
        h0.super.onSelect();
        ((MyNoticeViewModel)this.m.getValue()).setPagerEnabled(true);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        n n0 = this.p;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n0 = null;
        }
        n0.afterSetContentView(view0);
        this.loadData(true);
        this.m().init(new b(this));
    }

    public final void removeAllNotice() {
        j j0 = this.o;
        if(j0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionPresenter");
            j0 = null;
        }
        j0.resetAllData();
        this.m().produceEvent(net.daum.android.cafe.activity.notice.e.INSTANCE);
    }

    public final void removeNotices(List list0) {
        A.checkNotNullParameter(list0, "selectedList");
        j j0 = this.o;
        if(j0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionPresenter");
            j0 = null;
        }
        j0.removeData(list0);
        this.m().produceEvent(net.daum.android.cafe.activity.notice.e.INSTANCE);
    }

    @Override  // yd.e
    public void scrollTop() {
        n n0 = this.p;
        if(n0 == null) {
            A.throwUninitializedPropertyAccessException("noticeOcafeActionView");
            n0 = null;
        }
        n0.scrollTop();
    }
}

