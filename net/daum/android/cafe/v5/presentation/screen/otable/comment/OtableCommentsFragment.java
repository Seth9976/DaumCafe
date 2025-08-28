package net.daum.android.cafe.v5.presentation.screen.otable.comment;

import Ib.A0;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.RadioGroup;
import androidx.compose.runtime.internal.b;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.I0;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.recyclerview.widget.C1;
import androidx.recyclerview.widget.Y0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import kotlinx.coroutines.N0;
import n1.c;
import net.daum.android.cafe.Q0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.a;
import net.daum.android.cafe.activity.CafeBaseFragment;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.util.E;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.v5.presentation.base.P;
import net.daum.android.cafe.v5.presentation.model.OtablePostComment;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest.Modify;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest.Reply;
import net.daum.android.cafe.v5.presentation.model.request.CommentRequest;
import net.daum.android.cafe.v5.presentation.model.request.CommentSortType;
import net.daum.android.cafe.v5.presentation.model.request.OtableRequestCommentId;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableActivity;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableBaseFragment;
import net.daum.android.cafe.v5.presentation.screen.otable.OtableViewModel;
import net.daum.android.cafe.v5.presentation.screen.otable.Q;
import net.daum.android.cafe.v5.presentation.screen.otable.comment.adapter.OtableCommentsAdapter;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;
import u0.h;
import xd.v;

@Metadata(d1 = {"\u0000\u00F8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000B\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\b\u0007\u0018\u0000 \u009E\u00012\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0002\u009E\u0001B\u0007\u00A2\u0006\u0004\b\u0005\u0010\u0006J$\u0010M\u001A\u00020N2\u0006\u0010O\u001A\u00020P2\b\u0010Q\u001A\u0004\u0018\u00010R2\b\u0010S\u001A\u0004\u0018\u00010TH\u0016J\b\u0010U\u001A\u00020VH\u0016J\b\u0010W\u001A\u00020VH\u0002J\u001A\u0010X\u001A\u00020V2\u0006\u0010Y\u001A\u00020N2\b\u0010S\u001A\u0004\u0018\u00010TH\u0016J\b\u0010Z\u001A\u00020VH\u0002J\u0010\u0010[\u001A\u00020\\2\u0006\u0010]\u001A\u00020^H\u0002J\u0010\u0010_\u001A\u00020^2\u0006\u0010`\u001A\u00020aH\u0002J\u0010\u0010b\u001A\u00020V2\u0006\u0010`\u001A\u00020aH\u0002J\u0010\u0010c\u001A\u00020V2\u0006\u0010d\u001A\u00020^H\u0002J\b\u0010e\u001A\u00020VH\u0002J\b\u0010f\u001A\u00020VH\u0002J\u0010\u0010g\u001A\u00020V2\u0006\u0010h\u001A\u00020iH\u0002J\b\u0010n\u001A\u00020VH\u0016J\u0010\u0010o\u001A\u00020V2\u0006\u0010p\u001A\u00020qH\u0016J\u0010\u0010r\u001A\u00020V2\u0006\u0010s\u001A\u00020tH\u0016J\u0010\u0010u\u001A\u00020V2\u0006\u0010v\u001A\u00020wH\u0016J\u0018\u0010x\u001A\u00020V2\u0006\u0010y\u001A\u00020z2\u0006\u0010{\u001A\u00020\\H\u0016J#\u0010|\u001A\u00020V2\u0006\u0010}\u001A\u00020^2\u0006\u0010~\u001A\u00020\\2\t\b\u0002\u0010\u007F\u001A\u00030\u0080\u0001H\u0002J%\u0010|\u001A\u00020V2\b\u0010\u0081\u0001\u001A\u00030\u0080\u00012\u0006\u0010~\u001A\u00020\\2\t\b\u0002\u0010\u007F\u001A\u00030\u0080\u0001H\u0002J$\u0010\u0082\u0001\u001A\u00020V2\u0007\u0010\u0083\u0001\u001A\u00020^2\u0007\u0010\u0084\u0001\u001A\u00020\\2\u0007\u0010\u0085\u0001\u001A\u00020\\H\u0002J-\u0010\u0082\u0001\u001A\u00020V2\u0007\u0010\u0083\u0001\u001A\u00020^2\u0007\u0010\u0084\u0001\u001A\u00020\\2\u0007\u0010\u0085\u0001\u001A\u00020\\2\u0007\u0010\u0086\u0001\u001A\u00020\\H\u0002J\u0012\u0010\u0087\u0001\u001A\u00020^2\u0007\u0010\u0083\u0001\u001A\u00020^H\u0002J$\u0010\u0088\u0001\u001A\u00020V2\u0007\u0010\u0083\u0001\u001A\u00020^2\u0007\u0010\u0084\u0001\u001A\u00020\\2\u0007\u0010\u0085\u0001\u001A\u00020\\H\u0002J\u001B\u0010\u0089\u0001\u001A\u00020V2\u0007\u0010\u0083\u0001\u001A\u00020^2\u0007\u0010\u0085\u0001\u001A\u00020\\H\u0002J\t\u0010\u008A\u0001\u001A\u00020VH\u0002J\t\u0010\u008B\u0001\u001A\u00020VH\u0002J\u0014\u0010\u008C\u0001\u001A\u00020V2\t\b\u0001\u0010\u008D\u0001\u001A\u00020^H\u0002J\t\u0010\u008E\u0001\u001A\u00020VH\u0002J\t\u0010\u008F\u0001\u001A\u00020VH\u0016J\u0012\u0010\u0090\u0001\u001A\u00020V2\u0007\u0010\u0091\u0001\u001A\u00020^H\u0002J\t\u0010\u0092\u0001\u001A\u00020VH\u0002J\n\u0010\u0093\u0001\u001A\u00030\u0094\u0001H\u0002J\u0013\u0010\u0095\u0001\u001A\u00020V2\b\u0010\u0096\u0001\u001A\u00030\u0097\u0001H\u0002J\u0013\u0010\u0098\u0001\u001A\u00020V2\b\u0010\u0099\u0001\u001A\u00030\u0080\u0001H\u0016J\t\u0010\u009A\u0001\u001A\u00020VH\u0016J\t\u0010\u009B\u0001\u001A\u00020VH\u0016J\u0012\u0010\u009C\u0001\u001A\u00020V2\u0007\u0010\u009D\u0001\u001A\u00020\\H\u0002R+\u0010\t\u001A\u00020\b2\u0006\u0010\u0007\u001A\u00020\b8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\n\u0010\u000B\"\u0004\b\f\u0010\rR\u001B\u0010\u0010\u001A\u00020\u00118BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001A\u0004\b\u0012\u0010\u0013R\u001B\u0010\u0016\u001A\u00020\u00178BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u001A\u0010\u001B\u001A\u0004\b\u0018\u0010\u0019R\u001B\u0010\u001C\u001A\u00020\u001D8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b \u0010\u001B\u001A\u0004\b\u001E\u0010\u001FR\u001E\u0010!\u001A\u00020\"8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b#\u0010$\"\u0004\b%\u0010&R\u0014\u0010\'\u001A\u00020(X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b)\u0010*R\u001A\u0010+\u001A\u00020,X\u0086.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b-\u0010.\"\u0004\b/\u00100R\u001E\u00101\u001A\u0002028\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b3\u00104\"\u0004\b5\u00106R\u001B\u00107\u001A\u0002088BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b;\u0010\u0015\u001A\u0004\b9\u0010:R\u001E\u0010<\u001A\u00020=8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b>\u0010?\"\u0004\b@\u0010AR\u001E\u0010B\u001A\u00020C8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\bD\u0010E\"\u0004\bF\u0010GR\u001B\u0010H\u001A\u00020I8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\bL\u0010\u0015\u001A\u0004\bJ\u0010KR\u0014\u0010j\u001A\u00020kX\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\bl\u0010m\u00A8\u0006\u009F\u0001\u00B2\u0006\f\u0010\u00A0\u0001\u001A\u00030\u00A1\u0001X\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentsFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableBaseFragment;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/RequirePostId;", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegator$Listener;", "Lnet/daum/android/cafe/ApplicationStopCallback;", "<init>", "()V", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOtableCommentsBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOtableCommentsBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOtableCommentsBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "activityViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/OtableViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentsViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentsViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "writeCommentViewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableWriteCommentViewModel;", "getWriteCommentViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableWriteCommentViewModel;", "writeCommentViewModel$delegate", "commentsDividerHelper", "Lnet/daum/android/cafe/activity/comment/readuptohere/CommentsDividerHelper;", "getCommentsDividerHelper", "()Lnet/daum/android/cafe/activity/comment/readuptohere/CommentsDividerHelper;", "setCommentsDividerHelper", "(Lnet/daum/android/cafe/activity/comment/readuptohere/CommentsDividerHelper;)V", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "adapter", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/adapter/OtableCommentsAdapter;", "getAdapter", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/adapter/OtableCommentsAdapter;", "setAdapter", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/adapter/OtableCommentsAdapter;)V", "factory", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegatorFactory;", "getFactory", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegatorFactory;", "setFactory", "(Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegatorFactory;)V", "writerViewDelegator", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegator;", "getWriterViewDelegator", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentWriterViewDelegator;", "writerViewDelegator$delegate", "handler", "Landroid/os/Handler;", "getHandler", "()Landroid/os/Handler;", "setHandler", "(Landroid/os/Handler;)V", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "lastItemDetector", "Lnet/daum/android/cafe/widget/RvItemDetector;", "getLastItemDetector", "()Lnet/daum/android/cafe/widget/RvItemDetector;", "lastItemDetector$delegate", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onDestroyView", "", "initWriterViewDelegator", "onViewCreated", "view", "initView", "checkDrawLineDivider", "", "commentAdapterPosition", "", "sortTypeToResId", "sortType", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentSortType;", "changeFilterWithoutListener", "scrollImmediateToItemBottom", "index", "initNavigationBar", "initTabBar", "onTabAction", "action", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/composable/CommentsTabAction;", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "refresh", "onDeletedComment", "commentId", "Lnet/daum/android/cafe/v5/presentation/model/request/OtableRequestCommentId;", "onCreatedComment", "data", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/CreatedCommentData;", "onClickCommentStatusBar", "commentRequest", "Lnet/daum/android/cafe/v5/presentation/model/request/CommentRequest;", "onUpdatedComment", "comment", "Lnet/daum/android/cafe/v5/presentation/model/OtablePostComment;", "isBest", "showCommentToTop", "pos", "highlight", "delayMillis", "", "targetCommentId", "scrollToPosition", "position", "snapToEnd", "highlightAfterScroll", "smooth", "offsetFromVisibleItemRange", "scrollToPositionSmoothly", "scrollToPositionImmediately", "showEmptyLayout", "showCommentInputErrorLayout", "showErrorLayout", "resMessage", "hideEmptyLayout", "onApplicationStop", "setTitleWithCommentCount", "commentCount", "observeViewModel", "checkGoToLastReadCommentButtonVisible", "Lkotlinx/coroutines/Job;", "clickCodeForTab", "layer", "Lnet/daum/android/cafe/external/tiara/Layer;", "usageView", "duration", "hideTabBar", "showTabBar", "showOrHideGoToLastReadComment", "show", "Companion", "app_prodRelease", "state", "Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/composable/CommentsBottomTabBarState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableCommentsFragment extends i implements a, Q, x {
    public static final int $stable;
    public static final M Companion;
    public OtableCommentsAdapter adapter;
    public Z9.a commentsDividerHelper;
    public A factory;
    public Handler handler;
    public MainTabBarController mainTabBarController;
    public final net.daum.android.cafe.util.i r;
    public final l s;
    public final OtableCommentsFragment.special..inlined.cafeViewModels.default.1 t;
    public final OtableCommentsFragment.special..inlined.cafeViewModels.default.2 u;
    public final n v;
    public final l w;
    public final l x;
    public final V y;
    public static final z[] z;

    static {
        OtableCommentsFragment.z = new z[]{androidx.compose.ui.contentcapture.a.z(OtableCommentsFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOtableCommentsBinding;", 0), com.google.common.base.z.t(OtableCommentsFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableCommentsViewModel;", 0), com.google.common.base.z.t(OtableCommentsFragment.class, "writeCommentViewModel", "getWriteCommentViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/comment/OtableWriteCommentViewModel;", 0)};
        OtableCommentsFragment.Companion = new M(null);
        OtableCommentsFragment.$stable = 8;
    }

    public OtableCommentsFragment() {
        super();
        this.r = k.autoCleared(this);
        this.s = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(OtableViewModel.class), new U7.a() {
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
        net.daum.android.cafe.v5.presentation.screen.otable.comment.G g0 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.G(this, 1);
        P p0 = new P(this);
        this.t = new OtableCommentsFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, p0, null, g0, null);
        net.daum.android.cafe.v5.presentation.screen.otable.comment.G g1 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.G(this, 2);
        P p1 = new P(this);
        this.u = new OtableCommentsFragment.special..inlined.cafeViewModels.default.2(new Ref.ObjectRef(), this, p1, null, g1, null);
        this.v = new n(Section.table, Page.comment_view, Page.table_post_view, true, true);
        this.w = kotlin.n.lazy(new I(this, 4));
        this.x = kotlin.n.lazy(new I(this, 5));
        this.y = new V(this);
    }

    public static final N0 access$checkGoToLastReadCommentButtonVisible(OtableCommentsFragment otableCommentsFragment0) {
        otableCommentsFragment0.getClass();
        return kotlinx.coroutines.l.launch$default(androidx.lifecycle.G.getLifecycleScope(otableCommentsFragment0), null, null, new OtableCommentsFragment.checkGoToLastReadCommentButtonVisible.1(otableCommentsFragment0, null), 3, null);
    }

    public static final OtableViewModel access$getActivityViewModel(OtableCommentsFragment otableCommentsFragment0) {
        return (OtableViewModel)otableCommentsFragment0.s.getValue();
    }

    public static final v access$getLastItemDetector(OtableCommentsFragment otableCommentsFragment0) {
        return (v)otableCommentsFragment0.x.getValue();
    }

    public static final OtableCommentWriterViewDelegator access$getWriterViewDelegator(OtableCommentsFragment otableCommentsFragment0) {
        return (OtableCommentWriterViewDelegator)otableCommentsFragment0.w.getValue();
    }

    public static final void access$hideEmptyLayout(OtableCommentsFragment otableCommentsFragment0) {
        ViewKt.setGone(otableCommentsFragment0.n().otableCommentError.getRoot());
    }

    public static final void access$setTitleWithCommentCount(OtableCommentsFragment otableCommentsFragment0, int v) {
        Context context0 = otableCommentsFragment0.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        E e0 = new E().appendColored(context0.getText(Z0.comments), h.getColor(context0, Q0.type_1));
        if(v >= 0) {
            e0.appendSpaceDp(context0, 2).appendColored(Integer.toString(v), h.getColor(context0, Q0.type_red));
        }
        A0 a00 = otableCommentsFragment0.n();
        CharSequence charSequence0 = e0.build();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(charSequence0, "build(...)");
        a00.navigationBar.setTitleText(charSequence0);
    }

    public static final void access$showCommentInputErrorLayout(OtableCommentsFragment otableCommentsFragment0) {
        otableCommentsFragment0.q(Z0.ErrorLayout_description_comment_input_closed);
    }

    public static final void access$showCommentToTop(OtableCommentsFragment otableCommentsFragment0, int v, boolean z, long v1) {
        otableCommentsFragment0.p(v1, v, z);
    }

    public static final void access$showCommentToTop(OtableCommentsFragment otableCommentsFragment0, long v, boolean z, long v1) {
        otableCommentsFragment0.p(v1, otableCommentsFragment0.getAdapter().commentIndexToPosition(v), z);
    }

    public static final void access$showEmptyLayout(OtableCommentsFragment otableCommentsFragment0) {
        otableCommentsFragment0.q(Z0.ErrorLayout_description_empty_comment);
    }

    public static final void access$showOrHideGoToLastReadComment(OtableCommentsFragment otableCommentsFragment0, boolean z) {
        if(z) {
            Animation animation0 = AnimationUtils.loadAnimation(otableCommentsFragment0.getContext(), net.daum.android.cafe.N0.slide_down_fade_in);
            ViewKt.setVisible(otableCommentsFragment0.n().tvGoToLastReadComment);
            otableCommentsFragment0.n().tvGoToLastReadComment.startAnimation(animation0);
            return;
        }
        Animation animation1 = AnimationUtils.loadAnimation(otableCommentsFragment0.getContext(), net.daum.android.cafe.N0.slide_up_fade_out);
        otableCommentsFragment0.n().tvGoToLastReadComment.startAnimation(animation1);
        ViewKt.setGone(otableCommentsFragment0.n().tvGoToLastReadComment);
    }

    public final OtableCommentsAdapter getAdapter() {
        OtableCommentsAdapter otableCommentsAdapter0 = this.adapter;
        if(otableCommentsAdapter0 != null) {
            return otableCommentsAdapter0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("adapter");
        return null;
    }

    public final Z9.a getCommentsDividerHelper() {
        Z9.a a0 = this.commentsDividerHelper;
        if(a0 != null) {
            return a0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("commentsDividerHelper");
        return null;
    }

    public final A getFactory() {
        A a0 = this.factory;
        if(a0 != null) {
            return a0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("factory");
        return null;
    }

    public final Handler getHandler() {
        Handler handler0 = this.handler;
        if(handler0 != null) {
            return handler0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("handler");
        return null;
    }

    public final MainTabBarController getMainTabBarController() {
        MainTabBarController mainTabBarController0 = this.mainTabBarController;
        if(mainTabBarController0 != null) {
            return mainTabBarController0;
        }
        kotlin.jvm.internal.A.throwUninitializedPropertyAccessException("mainTabBarController");
        return null;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final androidx.activity.G h() {
        return this.y;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void hideTabBar() {
        this.o().setBottomTabBarVisible(false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.v;
    }

    public static void m(Layer layer0) {
        t.click$default(Section.table, Page.comment_view_tab, layer0, null, null, null, 56, null);
    }

    public final A0 n() {
        return (A0)this.r.getValue(this, OtableCommentsFragment.z[0]);
    }

    public final OtableCommentsViewModel o() {
        return (OtableCommentsViewModel)this.t.getValue(this, OtableCommentsFragment.z[1]);
    }

    @Override  // net.daum.android.cafe.a
    public void onApplicationStop() {
        this.finishScreen();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void onClickCommentStatusBar(CommentRequest commentRequest0) {
        String s;
        kotlin.jvm.internal.A.checkNotNullParameter(commentRequest0, "commentRequest");
        if(commentRequest0 instanceof Reply) {
            s = ((Reply)commentRequest0).getParentCommentId();
        }
        else {
            s = commentRequest0 instanceof Modify ? ((Modify)commentRequest0).getOriginCommentId() : null;
        }
        if(s != null) {
            int v = this.getAdapter().commentIndexToPosition(Zd.c.toLongOrDefault(s, 0L));
            this.getAdapter().setHighlightCommentId(this.getAdapter().getCommentIdByPos(v));
            this.n().rcvComments.scrollToPosition(v);
        }
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        int v1;
        kotlin.jvm.internal.A.checkNotNullParameter(layoutInflater0, "inflater");
        A0 a00 = A0.inflate(layoutInflater0, viewGroup0, false);
        kotlin.jvm.internal.A.checkNotNullExpressionValue(a00, "inflate(...)");
        z[] arr_z = OtableCommentsFragment.z;
        this.r.setValue(this, arr_z[0], a00);
        ((OtableCommentWriterViewDelegator)this.w.getValue()).lazyInit();
        long v = ((OtableViewModel)this.s.getValue()).getTableId();
        String s = this.requirePostId(this);
        this.setAdapter(new OtableCommentsAdapter(((OtableViewModel)this.s.getValue()).requireOtableHome().isCreator(), v, s, new net.daum.android.cafe.v5.presentation.screen.otable.comment.Q(this)));
        A0 a01 = this.n();
        OtableCommentsAdapter otableCommentsAdapter0 = this.getAdapter();
        a01.rcvComments.setAdapter(otableCommentsAdapter0);
        A0 a02 = this.n();
        Context context0 = this.requireContext();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(context0, "requireContext(...)");
        Md.a a0 = new Md.a(context0, new K(this));
        a02.rcvComments.addItemDecoration(a0);
        Y0 y00 = this.n().rcvComments.getItemAnimator();
        C1 c10 = y00 instanceof C1 ? ((C1)y00) : null;
        if(c10 != null) {
            c10.setSupportsChangeAnimations(false);
        }
        RadioGroup radioGroup0 = this.n().rgFilter;
        switch(N.$EnumSwitchMapping$0[this.o().getSortType().ordinal()]) {
            case 1: {
                v1 = T0.rb_sort_by_created;
                break;
            }
            case 2: {
                v1 = T0.rb_sort_by_recommended;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        radioGroup0.check(v1);
        O o0 = this.getActivity();
        OtableActivity otableActivity0 = o0 instanceof OtableActivity ? ((OtableActivity)o0) : null;
        if(otableActivity0 != null) {
            I0 i00 = otableActivity0.getSelectProfileResultListener();
            if(i00 != null) {
                this.getParentFragmentManager().setFragmentResultListener("OCAFE_PROFILE_SELECT_REQUEST_KEY", this, i00);
            }
        }
        A0 a03 = this.n();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(a03.rbSortByCreated, "rbSortByCreated");
        I i0 = new I(this, 6);
        ViewKt.onClick$default(a03.rbSortByCreated, 0L, 0, false, false, false, i0, 0x1F, null);
        A0 a04 = this.n();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(a04.rbSortByRecommended, "rbSortByRecommended");
        I i1 = new I(this, 7);
        ViewKt.onClick$default(a04.rbSortByRecommended, 0L, 0, false, false, false, i1, 0x1F, null);
        this.getHandler().postDelayed(new L(this, 0), 1500L);
        this.n().navigationBar.setTemplate(NavigationBarTemplate.OTABLE_COMMENTS);
        A0 a05 = this.n();
        net.daum.android.cafe.v5.presentation.screen.otable.comment.J j0 = new net.daum.android.cafe.v5.presentation.screen.otable.comment.J(this);
        a05.navigationBar.setMenuClickListener(j0);
        A0 a06 = this.n();
        MainTabBarController mainTabBarController0 = this.getMainTabBarController();
        androidx.compose.runtime.internal.a a1 = b.composableLambdaInstance(881103288, true, new F(this));
        a06.tabBar.setContent(mainTabBarController0, a1);
        FlowKt.launchWithLifecycle$default(((OtableWriteCommentViewModel)this.u.getValue(this, arr_z[2])).getShowAlertMessageEvent(), this, null, new OtableCommentsFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getCommentsListFlow(), this, null, new OtableCommentsFragment.observeViewModel.2(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getPostOptionsFlow(), this, null, new OtableCommentsFragment.observeViewModel.3(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getOnUpdateCommentEvent(), this, null, new OtableCommentsFragment.observeViewModel.4(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getScrollToTopEvent(), this, null, new OtableCommentsFragment.observeViewModel.5(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getOnErrorCommentsEvent(), this, null, new OtableCommentsFragment.observeViewModel.6(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getReportEvent(), this, null, new OtableCommentsFragment.observeViewModel.7(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.o().getGoToLastReadCommentButtonState(), this, null, new OtableCommentsFragment.observeViewModel.8(this, null), 2, null);
        View view0 = this.n().getRoot();
        kotlin.jvm.internal.A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void onCreatedComment(net.daum.android.cafe.v5.presentation.screen.otable.comment.a a0) {
        int v;
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "data");
        CommentSortType commentSortType0 = CommentSortType.OLDEST;
        RadioGroup radioGroup0 = this.n().rgFilter;
        switch(N.$EnumSwitchMapping$0[commentSortType0.ordinal()]) {
            case 1: {
                v = T0.rb_sort_by_created;
                break;
            }
            case 2: {
                v = T0.rb_sort_by_recommended;
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        radioGroup0.check(v);
        this.o().changeSortType(commentSortType0, false);
        this.o().fetchCommentsByTargetId(a0.getOtableComment().toRequestCommentId(), true);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void onDeletedComment(OtableRequestCommentId otableRequestCommentId0) {
        kotlin.jvm.internal.A.checkNotNullParameter(otableRequestCommentId0, "commentId");
        this.o().applyDeletedCommentInList(otableRequestCommentId0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
        ((v)this.x.getValue()).clear();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void onUpdatedComment(OtablePostComment otablePostComment0, boolean z) {
        kotlin.jvm.internal.A.checkNotNullParameter(otablePostComment0, "comment");
        this.o().updateComment(otablePostComment0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        kotlin.jvm.internal.A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        OtableCommentsViewModel.fetchComments$default(this.o(), true, false, true, 2, null);
    }

    public final void p(long v, int v1, boolean z) {
        this.getHandler().postDelayed(CafeBaseFragment.runnableSafely$default(this, 0L, new OtableCommentsFragment.showCommentToTop.1(this, v1, z, null), 1, null), v);
    }

    public final void q(int v) {
        ViewKt.setVisible(this.n().otableCommentError.getRoot());
        ViewKt.setGone(this.n().otableCommentError.btnBack);
        this.n().otableCommentError.ivIcon.setImageResource(S0.ico_56_write);
        this.n().otableCommentError.tvMessage.setText(v);
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void refresh() {
        this.o().reloadComments();
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.Q
    public String requirePostId(OtableBaseFragment otableBaseFragment0) {
        return Q.super.requirePostId(otableBaseFragment0);
    }

    public final void setAdapter(OtableCommentsAdapter otableCommentsAdapter0) {
        kotlin.jvm.internal.A.checkNotNullParameter(otableCommentsAdapter0, "<set-?>");
        this.adapter = otableCommentsAdapter0;
    }

    public final void setCommentsDividerHelper(Z9.a a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "<set-?>");
        this.commentsDividerHelper = a0;
    }

    public final void setFactory(A a0) {
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "<set-?>");
        this.factory = a0;
    }

    public final void setHandler(Handler handler0) {
        kotlin.jvm.internal.A.checkNotNullParameter(handler0, "<set-?>");
        this.handler = handler0;
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        kotlin.jvm.internal.A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }

    @Override  // net.daum.android.cafe.v5.presentation.screen.otable.comment.x
    public void showTabBar() {
        this.o().setBottomTabBarVisible(true);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void usageView(long v) {
        n n0 = this.v;
        if(n0.isEnabledUsage()) {
            t.usageView(n0.getSection(), n0.getPage(), v, new net.daum.android.cafe.external.tiara.a().tableId(String.valueOf(this.o().getTableId())).postId(this.o().getPostId()).build());
        }
    }
}

