package net.daum.android.cafe.activity.cafe.articlelist;

import G1.p;
import J7.m;
import Ld.e;
import U7.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.compose.runtime.a2;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.Y;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.s;
import h9.c;
import h9.g;
import h9.n;
import k9.d;
import k9.h;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import net.daum.android.cafe.R0;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.V0;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.Board;
import net.daum.android.cafe.model.block.entity.Unblock;
import net.daum.android.cafe.util.setting.SettingManager;
import net.daum.android.cafe.util.z0;
import net.daum.android.cafe.util.z;
import net.daum.android.cafe.v5.domain.feature.MainTabBarController;
import net.daum.android.cafe.widget.cafelayout.CafeLayout;
import net.daum.android.cafe.widget.cafelayout.tabbar.CafeBottomTabBarComposeView;
import net.daum.android.cafe.widget.errorlayout.ErrorLayout;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;
import net.daum.android.cafe.widget.placeholder.PlaceHolderDummyArticle;
import p9.b;

@Metadata(d1 = {"\u0000\u00F0\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0007\u0018\u0000 t2\u00020\u0001:\u0002stB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J\u0012\u00103\u001A\u0002042\b\u00105\u001A\u0004\u0018\u000106H\u0016J&\u00107\u001A\u0004\u0018\u0001082\u0006\u00109\u001A\u00020:2\b\u0010;\u001A\u0004\u0018\u00010<2\b\u00105\u001A\u0004\u0018\u000106H\u0016J\u001A\u0010=\u001A\u0002042\u0006\u0010>\u001A\u0002082\b\u00105\u001A\u0004\u0018\u000106H\u0016J\u0010\u0010?\u001A\u0002042\u0006\u0010>\u001A\u000208H\u0002J\b\u0010@\u001A\u000204H\u0002J\b\u0010A\u001A\u000204H\u0002J\b\u0010B\u001A\u000204H\u0002J\u0010\u0010C\u001A\u0002042\u0006\u0010D\u001A\u00020EH\u0002J\b\u0010F\u001A\u000204H\u0002J\u0016\u0010G\u001A\u0002042\u0006\u0010H\u001A\u00020I2\u0006\u0010J\u001A\u00020IJ\u0010\u0010K\u001A\u0002042\u0006\u0010L\u001A\u00020MH\u0002J\b\u0010P\u001A\u000204H\u0002J\b\u0010Q\u001A\u000204H\u0002J\u000E\u0010R\u001A\u0002042\u0006\u0010S\u001A\u00020TJ\u0010\u0010U\u001A\u00020V2\u0006\u0010W\u001A\u00020MH\u0002J\u0010\u0010X\u001A\u0002042\u0006\u0010Y\u001A\u00020VH\u0002J\u0010\u0010Z\u001A\u0002042\u0006\u0010[\u001A\u00020VH\u0002J\u0010\u0010\\\u001A\u00020$2\u0006\u0010S\u001A\u00020TH\u0002J\u0010\u0010]\u001A\u0002042\u0006\u0010^\u001A\u00020_H\u0002J\u0010\u0010`\u001A\u0002042\u0006\u0010^\u001A\u00020_H\u0002J\u0010\u0010a\u001A\u0002042\u0006\u0010b\u001A\u00020cH\u0002J\b\u0010d\u001A\u000204H\u0002J\b\u0010e\u001A\u000204H\u0002J\b\u0010f\u001A\u000204H\u0002J\b\u0010g\u001A\u000204H\u0002J\b\u0010h\u001A\u000204H\u0002J\b\u0010i\u001A\u000204H\u0002J\b\u0010j\u001A\u00020kH\u0002J\b\u0010l\u001A\u00020mH\u0002J\u0010\u0010n\u001A\u0002042\u0006\u0010o\u001A\u00020pH\u0002R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\t\u001A\u0004\b\f\u0010\rR\u000E\u0010\u000F\u001A\u00020\u0010X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0011\u001A\u00020\u0012X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0013\u001A\u00020\u0014X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0015\u001A\u00020\u0016X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001A\u0004\u0018\u00010\u001AX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u001B\u001A\u0004\u0018\u00010\u001CX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u001D\u001A\u0004\u0018\u00010\u001EX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010\u001F\u001A\u0004\u0018\u00010 X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010!\u001A\u0004\u0018\u00010\"X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010#\u001A\u0004\u0018\u00010$X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0010\u0010%\u001A\u0004\u0018\u00010&X\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u001E\u0010\'\u001A\u00020(8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b)\u0010*\"\u0004\b+\u0010,R\u001E\u0010-\u001A\u00020.8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b/\u00100\"\u0004\b1\u00102R\u000E\u0010N\u001A\u00020OX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010q\u001A\u00020rX\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006u\u00B2\u0006\n\u0010v\u001A\u00020wX\u008A\u0084\u0002"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/articlelist/ArticleListFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/cafe/articlelist/ArticleListViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/cafe/articlelist/ArticleListViewModel;", "viewModel$delegate", "noticeListAdapter", "Lnet/daum/android/cafe/activity/cafe/articlelist/adapter/BoardNoticeListAdapter;", "separatorAdapter", "Lnet/daum/android/cafe/activity/cafe/articlelist/adapter/ArticleSeparatorAdapter;", "articleListAdapter", "Lnet/daum/android/cafe/activity/cafe/articlelist/adapter/BoardArticleListAdapter;", "loadMoreAdapter", "Lnet/daum/android/cafe/widget/recycler/LoadMoreAdapter;", "adapter", "Landroidx/recyclerview/widget/ConcatAdapter;", "cafeLayout", "Lnet/daum/android/cafe/widget/cafelayout/CafeLayout;", "contentLayout", "Landroid/widget/LinearLayout;", "refreshWrapper", "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;", "recyclerView", "Landroidx/recyclerview/widget/RecyclerView;", "errorLayout", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayout;", "boardHeaderView", "Lnet/daum/android/cafe/activity/cafe/articlelist/view/header/BoardHeaderView;", "bottomTabBar", "Lnet/daum/android/cafe/widget/cafelayout/tabbar/CafeBottomTabBarComposeView;", "mainTabBarController", "Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "getMainTabBarController", "()Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;", "setMainTabBarController", "(Lnet/daum/android/cafe/v5/domain/feature/MainTabBarController;)V", "readStateManager", "Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;", "getReadStateManager", "()Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;", "setReadStateManager", "(Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "onViewCreated", "view", "initViews", "initRefreshWrapper", "initRecyclerView", "initNavigationBar", "onTabAction", "action", "Lnet/daum/android/cafe/activity/cafe/home/composable/CafeHomeTabAction;", "initErrorLayout", "onBoardContentChanged", "grpCode", "", "fldId", "onUpdateVisibleNoticeCount", "count", "", "viewListener", "Lnet/daum/android/cafe/activity/cafe/articlelist/view/ArticleListViewListener;", "initFragmentResultListener", "initObserve", "initViewBy", "board", "Lnet/daum/android/cafe/model/Board;", "isArticlePosition", "", "position", "setLayoutManagerBy", "isAlbumBoard", "showMemoLongPressTutorialOnce", "memoBoard", "createBoardHeaderView", "onUpdateData", "data", "Lnet/daum/android/cafe/activity/cafe/articlelist/BoardArticleListItem;", "showEmptyBoardErrorLayout", "showErrorLayout", "type", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "hideErrorLayout", "scrollToTop", "endLoading", "showMoreRetry", "alertNeedJoin", "keywordNotice", "getOnArticleClickListener", "Lnet/daum/android/cafe/activity/cafe/listener/OnArticleClickListener;", "getOnArticleLongClickListener", "Lnet/daum/android/cafe/activity/cafe/listener/OnArticleLongClickListener;", "onUnblockClick", "unblock", "Lnet/daum/android/cafe/model/block/entity/Unblock;", "onArticleRemoveListener", "Lnet/daum/android/cafe/activity/cafe/listener/OnArticleRemoveListener;", "FragmentBuilder", "Companion", "app_prodRelease", "state", "Lnet/daum/android/cafe/activity/cafe/home/composable/CafeHomeBottomTabBarState;"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ArticleListFragment extends D {
    public static final int $stable;
    public RecyclerView A;
    public ErrorLayout B;
    public ViewGroup C;
    public static final l Companion;
    public CafeBottomTabBarComposeView D;
    public final u E;
    public final r F;
    public static final String TAG;
    public MainTabBarController mainTabBarController;
    public final kotlin.l q;
    public final kotlin.l r;
    public ReadStateManager readStateManager;
    public final n s;
    public final c t;
    public final g u;
    public final e v;
    public final s w;
    public CafeLayout x;
    public LinearLayout y;
    public p z;

    static {
        ArticleListFragment.Companion = new l(null);
        ArticleListFragment.$stable = 8;
        String s = ArticleListFragment.class.getName();
        A.checkNotNullExpressionValue(s, "getName(...)");
        ArticleListFragment.TAG = s;
    }

    public ArticleListFragment() {
        super();
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(O.class), new a() {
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

            public final n1.c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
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
        net.daum.android.cafe.activity.cafe.articlelist.ArticleListFragment.special..inlined.viewModels.default.2 articleListFragment$special$$inlined$viewModels$default$20 = new a() {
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
        kotlin.l l0 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, articleListFragment$special$$inlined$viewModels$default$20);
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(ArticleListViewModel.class), new a() {
            final kotlin.l $owner$delegate;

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
            final kotlin.l $owner$delegate;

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
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    n1.c c0 = (n1.c)a0.invoke();
                    if(c0 != null) {
                        return c0;
                    }
                }
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                androidx.lifecycle.r r0 = p00 instanceof androidx.lifecycle.r ? ((androidx.lifecycle.r)p00) : null;
                return r0 != null ? r0.getDefaultViewModelCreationExtras() : n1.a.INSTANCE;
            }
        }, new a(l0) {
            final kotlin.l $owner$delegate;
            final J $this_viewModels;

            {
                this.$this_viewModels = j0;
                this.$owner$delegate = l0;
                super(0);
            }

            public final J0 invoke() {
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                androidx.lifecycle.r r0 = p00 instanceof androidx.lifecycle.r ? ((androidx.lifecycle.r)p00) : null;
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
        n n0 = new n(new net.daum.android.cafe.activity.cafe.articlelist.n(this), new U7.l() {
            {
                super(1, object0, ArticleListFragment.class, "onUpdateVisibleNoticeCount", "onUpdateVisibleNoticeCount(I)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return L.INSTANCE;
            }

            public final void invoke(int v) {
                ArticleListFragment.access$onUpdateVisibleNoticeCount(((ArticleListFragment)this.receiver), v);
            }
        });
        this.s = n0;
        c c0 = new c();
        this.t = c0;
        g g0 = new g(new net.daum.android.cafe.activity.cafe.articlelist.n(this), new q(this), new U7.l() {
            {
                super(1, object0, ArticleListFragment.class, "onUnblockClick", "onUnblockClick(Lnet/daum/android/cafe/model/block/entity/Unblock;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Unblock)object0));
                return L.INSTANCE;
            }

            public final void invoke(Unblock unblock0) {
                A.checkNotNullParameter(unblock0, "p0");
                ArticleListFragment.access$onUnblockClick(((ArticleListFragment)this.receiver), unblock0);
            }
        });
        this.u = g0;
        e e0 = new e(true, new i(this, 0));
        this.v = e0;
        this.w = new s(new Q0[]{n0, c0, g0, e0});
        this.E = new u(this);
        this.F = new r(this);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.cafe.articlelist.ArticleListFragment.special..inlined.viewModels.default.1 extends Lambda implements a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.cafe.articlelist.ArticleListFragment.special..inlined.viewModels.default.1(J j0) {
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

    public static final LinearLayout access$getContentLayout$p(ArticleListFragment articleListFragment0) {
        return articleListFragment0.y;
    }

    public static final b access$initObserve$lambda$24$lambda$19$lambda$15(a2 a20) {
        return (b)a20.getValue();
    }

    public static final boolean access$isArticlePosition(ArticleListFragment articleListFragment0, int v) {
        int v1 = articleListFragment0.s.getItemCount();
        int v2 = articleListFragment0.t.getItemCount();
        return v >= v1 + v2 && v < v1 + v2 + articleListFragment0.u.getItemCount();
    }

    public static final void access$onUnblockClick(ArticleListFragment articleListFragment0, Unblock unblock0) {
        articleListFragment0.n().unblock(unblock0);
        articleListFragment0.n().tiaraClick(Page.article_list, Layer.unblock_btn);
    }

    public static final void access$onUpdateVisibleNoticeCount(ArticleListFragment articleListFragment0, int v) {
        articleListFragment0.getClass();
        articleListFragment0.t.setSeparator(v > 0);
        if(articleListFragment0.A == null || articleListFragment0.A.getItemDecorationCount() != 0) {
            RecyclerView recyclerView0 = articleListFragment0.A;
            A.checkNotNull(recyclerView0);
            Md.e e0 = new Md.e(recyclerView0.getContext());
            e0.setSecondaryDivider(S0.line_divider_second);
            if(v > 0) {
                Board board0 = (Board)articleListFragment0.n().getBoardLiveData().getValue();
                if(board0 != null && board0.isAlbumBoard()) {
                    e0.setIgnorePositionAfter(v);
                }
                e0.addSecondaryDividerPosition(v);
                e0.addSecondaryDividerPosition(v - 1);
            }
            RecyclerView recyclerView1 = articleListFragment0.A;
            if(recyclerView1 != null) {
                recyclerView1.removeItemDecorationAt(0);
                recyclerView1.addItemDecoration(e0);
            }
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

    public final ReadStateManager getReadStateManager() {
        ReadStateManager readStateManager0 = this.readStateManager;
        if(readStateManager0 != null) {
            return readStateManager0;
        }
        A.throwUninitializedPropertyAccessException("readStateManager");
        return null;
    }

    public final void initViewBy(Board board0) {
        k9.c c0;
        A.checkNotNullParameter(board0, "board");
        if(z.isNotEmpty(board0.getName())) {
            CafeLayout cafeLayout0 = this.x;
            if(cafeLayout0 != null) {
                String s = board0.getName();
                A.checkNotNullExpressionValue(s, "getName(...)");
                cafeLayout0.setNavigationBarTitle(s);
            }
        }
        u u0 = this.E;
        if(board0.isAlbumBoard()) {
            c0 = new k9.c(this.getContext(), u0);
        }
        else if(board0.isMemoBoard()) {
            c0 = new h(this.getContext(), u0);
        }
        else {
            c0 = new k9.g(this.getContext(), u0);
        }
        this.C = c0;
        LinearLayout linearLayout0 = this.y;
        if(linearLayout0 != null) {
            linearLayout0.addView(c0, 0);
        }
        Articles articles0 = PlaceHolderDummyArticle.makePlaceHolders(10);
        A.checkNotNullExpressionValue(articles0, "makePlaceHolders(...)");
        this.u.initBoardWithPlaceholders(board0, articles0);
        if(board0.isAlbumBoard()) {
            GridLayoutManager gridLayoutManager0 = new GridLayoutManager(this.getContext(), 2);
            gridLayoutManager0.setSpanSizeLookup(new t(this));
            RecyclerView recyclerView0 = this.A;
            if(recyclerView0 != null) {
                recyclerView0.setClipToPadding(false);
            }
            RecyclerView recyclerView1 = this.A;
            if(recyclerView1 != null) {
                recyclerView1.setPadding(0, z0.dp2px(6), 0, 0);
            }
            RecyclerView recyclerView2 = this.A;
            if(recyclerView2 != null) {
                recyclerView2.setLayoutManager(gridLayoutManager0);
            }
        }
        else {
            RecyclerView recyclerView3 = this.A;
            if(recyclerView3 != null) {
                recyclerView3.setLayoutManager(new LinearLayoutManager(this.getContext()));
            }
        }
        boolean z = board0.isMemoBoard();
        if(!SettingManager.isMemoLongPressTutorialClosed() && z) {
            m9.b.Companion.newInstance().show(this.getParentFragmentManager(), m9.b.Companion.getTAG());
            SettingManager.setMemoLongPressTutorialClosed(true);
        }
    }

    public final O m() {
        return (O)this.q.getValue();
    }

    public final ArticleListViewModel n() {
        return (ArticleListViewModel)this.r.getValue();
    }

    public final void o(ErrorLayoutType errorLayoutType0) {
        ViewGroup viewGroup0 = this.C;
        if(viewGroup0 != null) {
            ((d)viewGroup0).toggleDisplay(8);
        }
        p p0 = this.z;
        if(p0 != null) {
            p0.setVisibility(8);
        }
        ErrorLayout errorLayout0 = this.B;
        if(errorLayout0 != null) {
            errorLayout0.show(errorLayoutType0);
        }
    }

    public final void onBoardContentChanged(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "fldId");
        this.n().onContentChanged(s, s1);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        this.n().visitCafeFolder();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        return layoutInflater0.inflate(V0.fragment_article_list, viewGroup0, false);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.y = (LinearLayout)view0.findViewById(T0.fragment_board_layout_content);
        this.z = (p)view0.findViewById(T0.fragment_board_layout_refresh_list);
        this.A = (RecyclerView)view0.findViewById(T0.fragment_board_list);
        this.B = (ErrorLayout)view0.findViewById(T0.fragment_board_error_layout);
        this.x = (CafeLayout)view0.findViewById(T0.cafe_layout);
        this.D = (CafeBottomTabBarComposeView)view0.findViewById(T0.bottom_tab_bar);
        CafeLayout cafeLayout0 = this.x;
        if(cafeLayout0 != null) {
            cafeLayout0.setOnClickNavigationBarMenuListener(new net.daum.android.cafe.activity.cafe.articlelist.g(this));
        }
        ErrorLayout errorLayout0 = this.B;
        if(errorLayout0 != null) {
            errorLayout0.setOnButtonClickListener(new k(this));
        }
        this.getReadStateManager().attachReadStateExecutor(this.s);
        this.getReadStateManager().attachReadStateExecutor(this.u);
        RecyclerView recyclerView0 = this.A;
        if(recyclerView0 != null) {
            recyclerView0.setAdapter(this.w);
        }
        RecyclerView recyclerView1 = this.A;
        if(recyclerView1 != null) {
            recyclerView1.addItemDecoration(new Md.e(this.getContext()));
        }
        RecyclerView recyclerView2 = this.A;
        if(recyclerView2 != null) {
            recyclerView2.setItemAnimator(new m());
        }
        p p0 = this.z;
        if(p0 != null) {
            p0.setOnRefreshListener(new f(this));
        }
        Y.setFragmentResultListener(this, "CAFE_ARTICLE_VIEW_REQUEST_KEY", new net.daum.android.cafe.activity.cafe.articlelist.c(this));
        this.m().getArticleListBoardChangedEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.articlelist.s(new net.daum.android.cafe.activity.cafe.articlelist.d(this, 5)));
        this.m().getRequestRefreshListEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.articlelist.s(new net.daum.android.cafe.activity.cafe.articlelist.d(this, 8)));
        ArticleListViewModel articleListViewModel0 = this.n();
        articleListViewModel0.getBoardLiveData().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.articlelist.s(new net.daum.android.cafe.activity.cafe.articlelist.d(this, 9)));
        articleListViewModel0.getArticlesLiveData().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.articlelist.s(new net.daum.android.cafe.activity.cafe.articlelist.d(this, 10)));
        articleListViewModel0.getArticlesLoadInitSuccessEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.articlelist.s(new net.daum.android.cafe.activity.cafe.articlelist.d(this, 11)));
        articleListViewModel0.getInitLoadingEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.articlelist.s(new net.daum.android.cafe.activity.cafe.articlelist.d(this, 0)));
        articleListViewModel0.getMoreLoadingEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.articlelist.s(new net.daum.android.cafe.activity.cafe.articlelist.d(this, 1)));
        int v = this.getResources().getDimensionPixelSize(R0.tab_bar_height_default);
        CafeBottomTabBarComposeView cafeBottomTabBarComposeView0 = this.D;
        if(cafeBottomTabBarComposeView0 != null) {
            cafeBottomTabBarComposeView0.setContent(this.getMainTabBarController(), androidx.compose.runtime.internal.b.composableLambdaInstance(-1203510704, true, new net.daum.android.cafe.activity.cafe.articlelist.e(articleListViewModel0, this, v)));
        }
        articleListViewModel0.getScrollTopEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.articlelist.s(new net.daum.android.cafe.activity.cafe.articlelist.d(this, 2)));
        articleListViewModel0.getErrorLayoutTypeEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.articlelist.s(new net.daum.android.cafe.activity.cafe.articlelist.d(this, 3)));
        articleListViewModel0.getShowDialogEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.articlelist.s(new net.daum.android.cafe.activity.cafe.articlelist.d(this, 6)));
        articleListViewModel0.getArticleListEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.articlelist.s(new net.daum.android.cafe.activity.cafe.articlelist.d(this, 7)));
        this.n().sync(this.m().getArticleUpdateHistory());
    }

    public final void setMainTabBarController(MainTabBarController mainTabBarController0) {
        A.checkNotNullParameter(mainTabBarController0, "<set-?>");
        this.mainTabBarController = mainTabBarController0;
    }

    public final void setReadStateManager(ReadStateManager readStateManager0) {
        A.checkNotNullParameter(readStateManager0, "<set-?>");
        this.readStateManager = readStateManager0;
    }
}

