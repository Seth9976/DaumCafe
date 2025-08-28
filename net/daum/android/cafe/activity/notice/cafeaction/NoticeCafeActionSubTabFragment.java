package net.daum.android.cafe.activity.notice.cafeaction;

import Aa.a;
import Ib.o0;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.Toast;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.F;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.recyclerview.widget.LinearLayoutManager;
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
import l9.f;
import m3.k;
import n1.c;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.comment.CommentsActivity;
import net.daum.android.cafe.activity.notice.K;
import net.daum.android.cafe.activity.notice.MyNoticeTab.CafeAction;
import net.daum.android.cafe.activity.notice.MyNoticeTab;
import net.daum.android.cafe.activity.notice.MyNoticeViewModel;
import net.daum.android.cafe.activity.notice.T;
import net.daum.android.cafe.activity.notice.X;
import net.daum.android.cafe.activity.notice.f0;
import net.daum.android.cafe.activity.notice.h0;
import net.daum.android.cafe.activity.notice.i0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.i;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.mynotice.NoticeCafeAction;
import net.daum.android.cafe.model.mynotice.NoticeCafeItemCompat;
import net.daum.android.cafe.model.mynotice.NoticeNewComment;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import xd.m;
import yd.e;

@Metadata(d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\u0007\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\u00020\u00042\b\u0012\u0004\u0012\u00020\u00060\u00052\u00020\u0007B\u0007\u00A2\u0006\u0004\b\b\u0010\tJ$\u0010.\u001A\u00020/2\u0006\u00100\u001A\u0002012\b\u00102\u001A\u0004\u0018\u0001032\b\u00104\u001A\u0004\u0018\u000105H\u0016J\u001A\u00106\u001A\u0002072\u0006\u00108\u001A\u00020/2\b\u00104\u001A\u0004\u0018\u000105H\u0016J\b\u00109\u001A\u000207H\u0016J\b\u0010:\u001A\u000207H\u0016J\b\u0010;\u001A\u000207H\u0002J\u0010\u0010<\u001A\u0002072\u0006\u0010=\u001A\u00020>H\u0002J\b\u0010?\u001A\u000207H\u0002J\u0016\u0010@\u001A\u0002072\f\u0010A\u001A\b\u0012\u0004\u0012\u00020\u00060BH\u0002J\b\u0010C\u001A\u000207H\u0002J\b\u0010D\u001A\u000207H\u0002J\u000E\u0010E\u001A\u0002072\u0006\u0010F\u001A\u00020(J\u000E\u0010G\u001A\u0002072\u0006\u0010H\u001A\u00020\u0006J\u000E\u0010I\u001A\u0002072\u0006\u0010H\u001A\u00020\u0006J\u0010\u0010J\u001A\u0002072\u0006\u0010H\u001A\u00020\u0006H\u0016J\u0010\u0010K\u001A\u0002072\u0006\u0010H\u001A\u00020\u0006H\u0016J\u0010\u0010L\u001A\u0002072\u0006\u0010M\u001A\u00020\u0006H\u0002J\u0010\u0010N\u001A\u0002072\u0006\u0010M\u001A\u00020\u0006H\u0002J\b\u0010O\u001A\u000207H\u0002J\b\u0010P\u001A\u000207H\u0002J\b\u0010Q\u001A\u000207H\u0002J\u0006\u0010R\u001A\u000207J\u000E\u0010S\u001A\u0002072\u0006\u0010T\u001A\u00020UJ\b\u0010V\u001A\u000207H\u0002J\b\u0010W\u001A\u000207H\u0002J\b\u0010X\u001A\u000207H\u0002J\u0010\u0010Y\u001A\u0002072\u0006\u0010M\u001A\u00020\u0006H\u0002J\u0010\u0010Z\u001A\u0002072\b\b\u0002\u0010[\u001A\u00020(J\b\u0010\\\u001A\u000207H\u0016J\u0018\u0010]\u001A\u0002072\u0006\u0010^\u001A\u00020(2\u0006\u0010_\u001A\u00020\u0003H\u0016J\b\u0010`\u001A\u000207H\u0016J\u0010\u0010a\u001A\u0002072\u0006\u0010+\u001A\u00020(H\u0016J\b\u0010b\u001A\u000207H\u0016J\u0012\u0010c\u001A\u0002072\b\b\u0002\u0010d\u001A\u00020(H\u0002J\b\u0010e\u001A\u000207H\u0016J\u0016\u0010f\u001A\u0002072\f\u0010g\u001A\b\u0012\u0004\u0012\u00020\u00060BH\u0002J\u0016\u0010h\u001A\u0002072\f\u0010i\u001A\b\u0012\u0004\u0012\u00020\u00060BH\u0002J\b\u0010j\u001A\u000207H\u0016J\u0018\u0010k\u001A\u0002072\u0006\u0010l\u001A\u00020m2\u0006\u0010n\u001A\u00020mH\u0016R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u001B\u0010\u0010\u001A\u00020\u00118BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001A\u0004\b\u0012\u0010\u0013R\u001B\u0010\u0016\u001A\u00020\u00178BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u001A\u0010\u0015\u001A\u0004\b\u0018\u0010\u0019R\u001A\u0010\u001B\u001A\u00020\u001CX\u0086.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001D\u0010\u001E\"\u0004\b\u001F\u0010 R\u001A\u0010!\u001A\u00020\"X\u0086.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0011\u0010\'\u001A\u00020(8F\u00A2\u0006\u0006\u001A\u0004\b\'\u0010)R\u0014\u0010*\u001A\u00020(8VX\u0096\u0004\u00A2\u0006\u0006\u001A\u0004\b*\u0010)R\u000E\u0010+\u001A\u00020(X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0012\u0010,\u001A\u0004\u0018\u00010(X\u0082\u000E\u00A2\u0006\u0004\n\u0002\u0010-\u00A8\u0006o"}, d2 = {"Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionSubTabFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/notice/OnMyNoticeSubFragmentInterface;", "Lnet/daum/android/cafe/activity/notice/MyNoticeTab$CafeAction;", "Lnet/daum/android/cafe/widget/cafelayout/ScrollTop;", "Lnet/daum/android/cafe/activity/notice/NoticeCafeItemAdapterListener;", "Lnet/daum/android/cafe/model/mynotice/NoticeCafeItemCompat;", "Lnet/daum/android/cafe/activity/notice/NoticeChildViewPagerEvent;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionSubViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionSubViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "parentViewModel", "Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionViewModel;", "getParentViewModel", "()Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionViewModel;", "parentViewModel$delegate", "Lkotlin/Lazy;", "activityViewModel", "Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/notice/MyNoticeViewModel;", "activityViewModel$delegate", "binding", "Lnet/daum/android/cafe/databinding/FragmentNoticeCafeActionSubtabBinding;", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentNoticeCafeActionSubtabBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentNoticeCafeActionSubtabBinding;)V", "adapter", "Lnet/daum/android/cafe/activity/notice/cafeaction/adapter/NoticeCafeActionAdapter;", "getAdapter", "()Lnet/daum/android/cafe/activity/notice/cafeaction/adapter/NoticeCafeActionAdapter;", "setAdapter", "(Lnet/daum/android/cafe/activity/notice/cafeaction/adapter/NoticeCafeActionAdapter;)V", "isErrorLayoutVisible", "", "()Z", "isEditButtonEnable", "isEdit", "onPageVisible", "Ljava/lang/Boolean;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "onPause", "initObserve", "renderSuccessData", "event", "Lnet/daum/android/cafe/activity/notice/NoticeUIEvent;", "processAfterCompletion", "renderData", "data", "", "showRemoveAllCafeActionData", "showRemoveAllNewCommentData", "setRefresh", "b", "onClickItem", "item", "onEditClickItem", "onClick", "onEditClick", "changeEditButtonStatus", "noticeCafeAction", "toggleSelect", "initView", "postEditTopButtonStatus", "initErrorLayout", "hideErrorLayout", "showErrorLayout", "type", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "initRefreshWrapper", "initProgressBar", "initRecyclerView", "moveActionNotice", "loadData", "isReload", "closeListEditMode", "forceLoading", "forceLoad", "tab", "onRefresh", "onClickEdit", "onClickSelectAll", "postBottomDeletedButtonEnabled", "enabled", "onClickDelete", "deleteActions", "selectedList", "showRemoveDataOnList", "deleteList", "scrollTop", "cancelTouchEvent", "x", "", "y", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class NoticeCafeActionSubTabFragment extends b implements K, X, h0, e {
    public static final int $stable;
    public a adapter;
    public o0 binding;
    public final NoticeCafeActionSubTabFragment.special..inlined.cafeViewModels.default.1 q;
    public final l r;
    public final l s;
    public boolean t;
    public Boolean u;
    public static final z[] v;

    static {
        NoticeCafeActionSubTabFragment.v = new z[]{com.google.common.base.z.t(NoticeCafeActionSubTabFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/notice/cafeaction/NoticeCafeActionSubViewModel;", 0)};
        NoticeCafeActionSubTabFragment.$stable = 8;
    }

    public NoticeCafeActionSubTabFragment() {
        super();
        o o0 = new o(this, 4);
        P p0 = new P(this);
        this.q = new NoticeCafeActionSubTabFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, o0, null);
        net.daum.android.cafe.activity.notice.cafeaction.NoticeCafeActionSubTabFragment.special..inlined.viewModels.default.1 noticeCafeActionSubTabFragment$special$$inlined$viewModels$default$10 = new U7.a() {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, noticeCafeActionSubTabFragment$special$$inlined$viewModels$default$10);
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(NoticeCafeActionViewModel.class), new U7.a() {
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
    }

    public static final NoticeCafeActionViewModel access$getParentViewModel(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0) {
        return (NoticeCafeActionViewModel)noticeCafeActionSubTabFragment0.r.getValue();
    }

    public static final void access$processAfterCompletion(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0) {
        noticeCafeActionSubTabFragment0.setRefresh(false);
        if(A.areEqual(noticeCafeActionSubTabFragment0.u, Boolean.TRUE)) {
            ((MyNoticeViewModel)noticeCafeActionSubTabFragment0.s.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.l(noticeCafeActionSubTabFragment0.isEditButtonEnable()));
        }
        noticeCafeActionSubTabFragment0.getBinding().noticeCafeActionProgressBar.setVisibility(8);
    }

    public static final void access$renderSuccessData(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0, f0 f00) {
        List list0 = f00.getList(noticeCafeActionSubTabFragment0.m().getSelectedSubTab());
        if(list0.isEmpty()) {
            noticeCafeActionSubTabFragment0.showErrorLayout(noticeCafeActionSubTabFragment0.m().getEmptyViewLayout());
        }
        else {
            noticeCafeActionSubTabFragment0.hideErrorLayout();
            noticeCafeActionSubTabFragment0.getAdapter().setDataList(list0);
        }
        noticeCafeActionSubTabFragment0.setRefresh(false);
        if(A.areEqual(noticeCafeActionSubTabFragment0.u, Boolean.TRUE)) {
            ((MyNoticeViewModel)noticeCafeActionSubTabFragment0.s.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.l(noticeCafeActionSubTabFragment0.isEditButtonEnable()));
        }
        noticeCafeActionSubTabFragment0.getBinding().noticeCafeActionProgressBar.setVisibility(8);
        F f0 = noticeCafeActionSubTabFragment0.getViewLifecycleOwner();
        A.checkNotNullExpressionValue(f0, "getViewLifecycleOwner(...)");
        kotlinx.coroutines.l.launch$default(androidx.lifecycle.G.getLifecycleScope(f0), null, null, new NoticeCafeActionSubTabFragment.renderSuccessData.1(noticeCafeActionSubTabFragment0, f00, null), 3, null);
    }

    public static final void access$showRemoveAllCafeActionData(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0) {
        Toast.makeText(noticeCafeActionSubTabFragment0.getContext(), Z0.MyNoticeView_cafe_action_all_delete_result, 0).show();
    }

    public static final void access$showRemoveAllNewCommentData(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0) {
        Toast.makeText(noticeCafeActionSubTabFragment0.getContext(), Z0.MyNoticeView_new_comment_all_delete_result, 0).show();
    }

    public static final void access$showRemoveDataOnList(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0, List list0) {
        ArrayList arrayList0 = noticeCafeActionSubTabFragment0.getAdapter().getSelectedList();
        if(arrayList0.size() == list0.size()) {
            Toast.makeText(noticeCafeActionSubTabFragment0.getContext(), Z0.MyNoticeView_cafe_action_delete_result, 0).show();
            return;
        }
        Context context0 = noticeCafeActionSubTabFragment0.getContext();
        Context context1 = noticeCafeActionSubTabFragment0.getContext();
        Toast.makeText(context0, (context1 == null ? null : context1.getString(Z0.MyNoticeView_delete_result_fail, new Object[]{arrayList0.size(), list0.size()})), 0).show();
    }

    @Override  // net.daum.android.cafe.activity.notice.X
    public void cancelTouchEvent(float f, float f1) {
        o0 o00 = this.getBinding();
        A.checkNotNullExpressionValue(o00.noticeCafeActionRefreshList, "noticeCafeActionRefreshList");
        i0.INSTANCE.obtainTouchEvent(f, f1, 0, o00.noticeCafeActionRefreshList);
        o0 o01 = this.getBinding();
        A.checkNotNullExpressionValue(o01.noticeCafeActionRefreshList, "noticeCafeActionRefreshList");
        i0.INSTANCE.obtainTouchEvent(f, f1, 1, o01.noticeCafeActionRefreshList);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void closeListEditMode() {
        this.t = false;
        this.getAdapter().setEditMode(false);
    }

    public void forceLoading(boolean z, CafeAction myNoticeTab$CafeAction0) {
        A.checkNotNullParameter(myNoticeTab$CafeAction0, "tab");
        if(this.getAdapter().getItemCount() == 0 || z) {
            NoticeCafeActionSubTabFragment.loadData$default(this, false, 1, null);
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void forceLoading(boolean z, MyNoticeTab myNoticeTab0) {
        this.forceLoading(z, ((CafeAction)myNoticeTab0));
    }

    public final a getAdapter() {
        a a0 = this.adapter;
        if(a0 != null) {
            return a0;
        }
        A.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    public final o0 getBinding() {
        o0 o00 = this.binding;
        if(o00 != null) {
            return o00;
        }
        A.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    public final void hideErrorLayout() {
        this.getBinding().noticeCafeActionErrorLayout.hide();
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public boolean isEditButtonEnable() {
        return !this.isErrorLayoutVisible();
    }

    public final boolean isErrorLayoutVisible() {
        return ViewKt.isVisible(this.getBinding().noticeCafeActionErrorLayout);
    }

    public final void loadData(boolean z) {
        this.m().loadData(z);
    }

    public static void loadData$default(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0, boolean z, int v, Object object0) {
        if((v & 1) != 0) {
            z = true;
        }
        noticeCafeActionSubTabFragment0.loadData(z);
    }

    public final NoticeCafeActionSubViewModel m() {
        return (NoticeCafeActionSubViewModel)this.q.getValue(this, NoticeCafeActionSubTabFragment.v[0]);
    }

    public static void n(NoticeCafeActionSubTabFragment noticeCafeActionSubTabFragment0) {
        boolean z = noticeCafeActionSubTabFragment0.getAdapter().changeDeleteButtonStatus();
        ((MyNoticeViewModel)noticeCafeActionSubTabFragment0.s.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.n(z));
    }

    @Override  // net.daum.android.cafe.activity.notice.K
    public void onClick(Object object0) {
        this.onClick(((NoticeCafeItemCompat)object0));
    }

    public void onClick(NoticeCafeItemCompat noticeCafeItemCompat0) {
        A.checkNotNullParameter(noticeCafeItemCompat0, "item");
        this.onClickItem(noticeCafeItemCompat0);
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickDelete() {
        ArrayList arrayList0 = this.getAdapter().getSelectedList();
        if(arrayList0.size() == this.getAdapter().getItemCount()) {
            Context context0 = this.requireContext();
            A.checkNotNullExpressionValue(context0, "requireContext(...)");
            new m(context0, 0, 2, null).setTitle(this.m().getDeleteResId()).setPositiveButton(Z0.delete, new Bb.m(14, this, arrayList0)).setNegativeButton(Z0.cancel, new g9.e(25)).setCancelable(true).show();
            return;
        }
        this.m().deleteAction(arrayList0, this.getAdapter().isSelectedAll());
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickEdit(boolean z) {
        this.t = z;
        this.getAdapter().setEditMode(z);
    }

    public final void onClickItem(NoticeCafeItemCompat noticeCafeItemCompat0) {
        A.checkNotNullParameter(noticeCafeItemCompat0, "item");
        if(this.isErrorLayoutVisible()) {
            return;
        }
        O o0 = this.getActivity();
        if(o0 != null) {
            if(noticeCafeItemCompat0 instanceof NoticeCafeAction) {
                T t0 = T.INSTANCE;
                Intent intent0 = t0.getIntent(o0, ((NoticeCafeAction)noticeCafeItemCompat0));
                if(intent0 != null) {
                    o0.startActivityForResult(intent0, t0.getRequestCode(((NoticeCafeAction)noticeCafeItemCompat0).type()));
                }
                String s = net.daum.android.cafe.util.z.makePcUrl(((NoticeCafeAction)noticeCafeItemCompat0));
                A.checkNotNullExpressionValue(s, "makePcUrl(...)");
                i i0 = new i(s, ((NoticeCafeAction)noticeCafeItemCompat0).getTitle());
                t.click(Section.top, Page.my_noti, Layer.activity_noti, i0);
                return;
            }
            if(noticeCafeItemCompat0 instanceof NoticeNewComment) {
                Context context0 = this.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                String s1 = ((NoticeNewComment)noticeCafeItemCompat0).getFldtype();
                o0.startActivityForResult(net.daum.android.cafe.activity.comment.b.newIntent$default(CommentsActivity.Companion, context0, noticeCafeItemCompat0.getGrpcode(), noticeCafeItemCompat0.getFldid(), noticeCafeItemCompat0.getDataid(), s1, null, 0, 0x60, null), RequestCode.COMMENT_ACTIVITY.getCode());
                String s2 = net.daum.android.cafe.util.z.makePcUrl(((NoticeNewComment)noticeCafeItemCompat0));
                A.checkNotNullExpressionValue(s2, "makePcUrl(...)");
                i i1 = new i(s2, ((NoticeNewComment)noticeCafeItemCompat0).getDataname());
                t.click(Section.top, Page.my_noti, Layer.activity_noti, i1);
            }
        }
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onClickSelectAll() {
        boolean z = this.getAdapter().changeAllEditCheckBoxStatus();
        ((MyNoticeViewModel)this.s.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.n(z));
        ((MyNoticeViewModel)this.s.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.o(z));
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        o0 o00 = o0.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(o00, "inflate(...)");
        this.setBinding(o00);
        View view0 = this.getBinding().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.notice.K
    public void onEditClick(Object object0) {
        this.onEditClick(((NoticeCafeItemCompat)object0));
    }

    public void onEditClick(NoticeCafeItemCompat noticeCafeItemCompat0) {
        A.checkNotNullParameter(noticeCafeItemCompat0, "item");
        this.onEditClickItem(noticeCafeItemCompat0);
    }

    public final void onEditClickItem(NoticeCafeItemCompat noticeCafeItemCompat0) {
        A.checkNotNullParameter(noticeCafeItemCompat0, "item");
        if(this.isErrorLayoutVisible()) {
            return;
        }
        Object object0 = null;
        for(Object object1: this.getAdapter().currentList()) {
            if(A.areEqual(((NoticeCafeItemCompat)object1), noticeCafeItemCompat0)) {
                object0 = object1;
                break;
            }
        }
        if(((NoticeCafeItemCompat)object0) != null) {
            ((NoticeCafeItemCompat)object0).setChecked(!((NoticeCafeItemCompat)object0).isChecked());
        }
        ((MyNoticeViewModel)this.s.getValue()).onMyNoticeEvent(new net.daum.android.cafe.activity.notice.o(this.getAdapter().isSelectedAll()));
        NoticeCafeActionSubTabFragment.n(this);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        this.u = Boolean.FALSE;
    }

    @Override  // net.daum.android.cafe.activity.notice.h0
    public void onRefresh() {
        NoticeCafeActionSubTabFragment.loadData$default(this, false, 1, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.u = Boolean.TRUE;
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
        this.setAdapter(new a(new h(this)));
        AccelerateDecelerateInterpolator accelerateDecelerateInterpolator0 = new AccelerateDecelerateInterpolator();
        o0 o00 = this.getBinding();
        J7.o o0 = new J7.o(accelerateDecelerateInterpolator0);
        o00.noticeCafeActionList.setItemAnimator(o0);
        o0 o01 = this.getBinding();
        a a0 = this.getAdapter();
        o01.noticeCafeActionList.setAdapter(a0);
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(this.getContext(), 1, false);
        this.getBinding().noticeCafeActionList.setLayoutManager(linearLayoutManager0);
        this.getBinding().noticeCafeActionList.clearOnScrollListeners();
        o0 o02 = this.getBinding();
        net.daum.android.cafe.activity.notice.cafeaction.i i0 = new net.daum.android.cafe.activity.notice.cafeaction.i(this, linearLayoutManager0);
        o02.noticeCafeActionList.addOnScrollListener(i0);
        o0 o03 = this.getBinding();
        f f0 = new f(this, 11);
        o03.noticeCafeActionErrorLayout.setOnButtonClickListener(f0);
        o0 o04 = this.getBinding();
        k k0 = new k(this, 22);
        o04.noticeCafeActionRefreshList.setOnRefreshListener(k0);
        z0.changeProgressColor(this.getBinding().noticeCafeActionProgressBar, Q0.line_red);
        this.getBinding().noticeCafeActionProgressBar.setVisibility(0);
        FlowKt.launchWithLifecycle$default(this.m().getNoticeCafeActionEvent(), this, null, new NoticeCafeActionSubTabFragment.initObserve.1(this, null), 2, null);
        this.loadData(true);
        this.m().init(new g(this, 0));
    }

    @Override  // yd.e
    public void scrollTop() {
        net.daum.android.cafe.util.o0.jumpScroll(this.getBinding().noticeCafeActionList);
    }

    public final void setAdapter(a a0) {
        A.checkNotNullParameter(a0, "<set-?>");
        this.adapter = a0;
    }

    public final void setBinding(o0 o00) {
        A.checkNotNullParameter(o00, "<set-?>");
        this.binding = o00;
    }

    public final void setRefresh(boolean z) {
        this.getBinding().noticeCafeActionRefreshList.setRefreshing(z);
    }

    public final void showErrorLayout(ErrorLayoutType errorLayoutType0) {
        A.checkNotNullParameter(errorLayoutType0, "type");
        this.getBinding().noticeCafeActionErrorLayout.show(errorLayoutType0);
        this.getBinding().noticeCafeActionProgressBar.setVisibility(8);
        ((MyNoticeViewModel)this.s.getValue()).onMyNoticeEvent(net.daum.android.cafe.activity.notice.m.INSTANCE);
    }
}

