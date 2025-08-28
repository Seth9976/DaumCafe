package net.daum.android.cafe.activity.cafe.home.tabs.recent;

import Ib.T0;
import Ld.e;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.Lifecycle.State;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.Q0;
import androidx.recyclerview.widget.s;
import h9.c;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import m3.k;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager;
import net.daum.android.cafe.activity.cafe.home.L;
import net.daum.android.cafe.activity.cafe.home.adapter.d;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel;
import net.daum.android.cafe.activity.myhome.K;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.tiara.Layer;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.model.Articles;
import net.daum.android.cafe.model.block.entity.Unblock;
import net.daum.android.cafe.util.n0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000\u009D\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002*\u0001?\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J$\u0010(\u001A\u00020)2\u0006\u0010*\u001A\u00020+2\b\u0010,\u001A\u0004\u0018\u00010-2\b\u0010.\u001A\u0004\u0018\u00010/H\u0016J\u001A\u00100\u001A\u0002012\u0006\u00102\u001A\u00020)2\b\u0010.\u001A\u0004\u0018\u00010/H\u0016J\b\u00103\u001A\u000201H\u0016J\b\u00104\u001A\u000201H\u0002J\u0010\u00105\u001A\u0002012\u0006\u00106\u001A\u000207H\u0002J\b\u00108\u001A\u000201H\u0002J\b\u00109\u001A\u000201H\u0002J\b\u0010:\u001A\u000201H\u0002J\u0010\u0010;\u001A\u0002012\u0006\u0010<\u001A\u00020=H\u0002J\r\u0010>\u001A\u00020?H\u0002\u00A2\u0006\u0002\u0010@J\u0010\u0010A\u001A\u0002012\u0006\u0010B\u001A\u00020CH\u0002J\b\u0010D\u001A\u000201H\u0016J\b\u0010E\u001A\u00020FH\u0016J\b\u0010G\u001A\u000201H\u0016R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u001B\u0010\f\u001A\u00020\r8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0010\u0010\u000B\u001A\u0004\b\u000E\u0010\u000FR\u001B\u0010\u0011\u001A\u00020\u00128BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0015\u0010\u000B\u001A\u0004\b\u0013\u0010\u0014R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0018\u001A\u00020\u0019X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001A\u001A\u00020\u001BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001C\u001A\u00020\u001DX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001E\u001A\u00020\u001FX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001E\u0010 \u001A\u00020!8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\"\u0010#\"\u0004\b$\u0010%R\u000E\u0010&\u001A\u00020\'X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006H"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/tabs/recent/RecentArticleFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/myhome/Refreshable;", "Lnet/daum/android/cafe/activity/cafe/home/TopScrollableView;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "parentFragmentViewModel", "Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", "getParentFragmentViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", "parentFragmentViewModel$delegate", "viewModel", "Lnet/daum/android/cafe/activity/cafe/home/tabs/recent/RecentArticleViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/tabs/recent/RecentArticleViewModel;", "viewModel$delegate", "binding", "Lnet/daum/android/cafe/databinding/FragmentRecentArticleBinding;", "noticeArticleListAdapter", "Lnet/daum/android/cafe/activity/cafe/home/tabs/recent/RecentNoticeListAdapter;", "articleSeparatorAdapter", "Lnet/daum/android/cafe/activity/cafe/articlelist/adapter/ArticleSeparatorAdapter;", "recentArticleListAdapter", "Lnet/daum/android/cafe/activity/cafe/home/adapter/CafeHomeArticleListAdapter;", "loadMoreAdapter", "Lnet/daum/android/cafe/widget/recycler/LoadMoreAdapter;", "readStateManager", "Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;", "getReadStateManager", "()Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;", "setReadStateManager", "(Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;)V", "adapter", "Landroidx/recyclerview/widget/ConcatAdapter;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "initObserve", "displayErrorLayout", "it", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "showMoreRetry", "initListView", "initErrorLayout", "onUpdateVisibleNoticeCount", "count", "", "getArticleClickListener", "net/daum/android/cafe/activity/cafe/home/tabs/recent/RecentArticleFragment$getArticleClickListener$1", "()Lnet/daum/android/cafe/activity/cafe/home/tabs/recent/RecentArticleFragment$getArticleClickListener$1;", "onUnblockClick", "unblock", "Lnet/daum/android/cafe/model/block/entity/Unblock;", "refresh", "scrollTop", "", "stopScroll", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class RecentArticleFragment extends a implements L, K {
    public static final int $stable = 8;
    public final l q;
    public final l r;
    public ReadStateManager readStateManager;
    public final l s;
    public T0 t;
    public final v u;
    public final c v;
    public final d w;
    public final e x;
    public final s y;

    public RecentArticleFragment() {
        super();
        this.q = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(O.class), new U7.a() {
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
        net.daum.android.cafe.activity.cafe.home.tabs.recent.RecentArticleFragment.special..inlined.viewModels.default.1 recentArticleFragment$special$$inlined$viewModels$default$10 = new U7.a() {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, recentArticleFragment$special$$inlined$viewModels$default$10);
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(CafeHomeViewModel.class), new U7.a() {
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
        net.daum.android.cafe.activity.cafe.home.tabs.recent.RecentArticleFragment.special..inlined.viewModels.default.6 recentArticleFragment$special$$inlined$viewModels$default$60 = new U7.a() {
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
        l l1 = n.lazy(LazyThreadSafetyMode.NONE, recentArticleFragment$special$$inlined$viewModels$default$60);
        this.s = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(m.class), new U7.a() {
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
        }, new U7.a(l1) {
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
        }, new U7.a(l1) {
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
        v v0 = new v(new net.daum.android.cafe.activity.cafe.home.tabs.recent.e(this), new U7.l() {
            {
                super(1, object0, RecentArticleFragment.class, "onUpdateVisibleNoticeCount", "onUpdateVisibleNoticeCount(I)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Number)object0).intValue());
                return kotlin.L.INSTANCE;
            }

            public final void invoke(int v) {
                RecentArticleFragment.access$onUpdateVisibleNoticeCount(((RecentArticleFragment)this.receiver), v);
            }
        });
        this.u = v0;
        c c0 = new c();
        this.v = c0;
        d d0 = new d("M", new net.daum.android.cafe.activity.cafe.home.tabs.recent.e(this), new U7.l() {
            {
                super(1, object0, RecentArticleFragment.class, "onUnblockClick", "onUnblockClick(Lnet/daum/android/cafe/model/block/entity/Unblock;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Unblock)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(Unblock unblock0) {
                A.checkNotNullParameter(unblock0, "p0");
                RecentArticleFragment.access$onUnblockClick(((RecentArticleFragment)this.receiver), unblock0);
            }
        });
        this.w = d0;
        e e0 = new e(true, new net.daum.android.cafe.activity.cafe.home.tabs.recent.c(this, 1));
        this.x = e0;
        this.y = new s(new Q0[]{v0, c0, d0, e0});

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.cafe.home.tabs.recent.RecentArticleFragment.special..inlined.viewModels.default.5 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.cafe.home.tabs.recent.RecentArticleFragment.special..inlined.viewModels.default.5(J j0) {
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

    public static final O access$getActivityViewModel(RecentArticleFragment recentArticleFragment0) {
        return (O)recentArticleFragment0.q.getValue();
    }

    public static final m access$getViewModel(RecentArticleFragment recentArticleFragment0) {
        return recentArticleFragment0.n();
    }

    public static final void access$onUnblockClick(RecentArticleFragment recentArticleFragment0, Unblock unblock0) {
        ((CafeHomeViewModel)recentArticleFragment0.r.getValue()).unblock(unblock0);
        t.click$default(Section.cafe, Page.all_article, Layer.unblock_btn, null, null, null, 56, null);
    }

    public static final void access$onUpdateVisibleNoticeCount(RecentArticleFragment recentArticleFragment0, int v) {
        recentArticleFragment0.getClass();
        recentArticleFragment0.v.setSeparator(v > 1);
        Md.e e0 = new Md.e(recentArticleFragment0.getContext());
        e0.setSecondaryDivider(S0.line_divider_second);
        Articles articles0 = (Articles)recentArticleFragment0.n().getNoticeArticlesLiveData().getValue();
        if(articles0 != null) {
            List list0 = articles0.getArticle();
            if(list0 != null && !list0.isEmpty() == 1) {
                e0.addIgnorePosition(0);
                if(recentArticleFragment0.u.isNoticeExpanded()) {
                    e0.addSecondaryDividerPosition(v - 1);
                    e0.addSecondaryDividerPosition(v);
                }
            }
        }
        T0 t00 = recentArticleFragment0.t;
        if(t00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            t00 = null;
        }
        t00.fragmentRecentArticleList.removeItemDecorationAt(0);
        t00.fragmentRecentArticleList.addItemDecoration(e0);
    }

    public final ReadStateManager getReadStateManager() {
        ReadStateManager readStateManager0 = this.readStateManager;
        if(readStateManager0 != null) {
            return readStateManager0;
        }
        A.throwUninitializedPropertyAccessException("readStateManager");
        return null;
    }

    public final void m(ErrorLayoutType errorLayoutType0) {
        T0 t00 = null;
        if(errorLayoutType0 == ErrorLayoutType.NONE) {
            T0 t01 = this.t;
            if(t01 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                t01 = null;
            }
            t01.fragmentRecentArticleLayoutRefreshList.setVisibility(0);
            T0 t02 = this.t;
            if(t02 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                t02 = null;
            }
            t02.fragmentRecentArticleErrorLayoutWrapper.setVisibility(8);
            T0 t03 = this.t;
            if(t03 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                t00 = t03;
            }
            t00.fragmentRecentArticleErrorLayout.hide();
            return;
        }
        T0 t04 = this.t;
        if(t04 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            t04 = null;
        }
        t04.fragmentRecentArticleLayoutRefreshList.setVisibility(8);
        T0 t05 = this.t;
        if(t05 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            t05 = null;
        }
        t05.fragmentRecentArticleErrorLayoutWrapper.setVisibility(0);
        T0 t06 = this.t;
        if(t06 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            t00 = t06;
        }
        t00.fragmentRecentArticleErrorLayout.show(errorLayoutType0);
    }

    public final m n() {
        return (m)this.s.getValue();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        T0 t00 = T0.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(t00, "inflate(...)");
        this.t = t00;
        if(t00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            t00 = null;
        }
        View view0 = t00.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.n().sync(((O)this.q.getValue()).getArticleUpdateHistory());
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        net.daum.android.cafe.v5.presentation.base.r r0 = ((CafeHomeViewModel)this.r.getValue()).getViewPagerEvent();
        T0 t00 = null;
        RecentArticleFragment.initObserve.1 recentArticleFragment$initObserve$10 = new RecentArticleFragment.initObserve.1(this, null);
        FlowKt.launchWithLifecycle(r0, this, Lifecycle.State.RESUMED, recentArticleFragment$initObserve$10);
        FlowKt.launchWithLifecycle$default(((CafeHomeViewModel)this.r.getValue()).getBlockMemberEvent(), this, null, new RecentArticleFragment.initObserve.2(this, null), 2, null);
        m m0 = this.n();
        m0.getNoticeArticlesLiveData().observe(this.getViewLifecycleOwner(), new f(new b(this, 0)));
        m0.getArticlesLiveData().observe(this.getViewLifecycleOwner(), new f(new b(this, 1)));
        m0.getInitLoadingEvent().observe(this.getViewLifecycleOwner(), new f(new b(this, 2)));
        m0.getMoreLoadingEvent().observe(this.getViewLifecycleOwner(), new f(new b(this, 3)));
        m0.getScrollTopEvent().observe(this.getViewLifecycleOwner(), new f(new b(this, 4)));
        m0.getErrorLayoutTypeEvent().observe(this.getViewLifecycleOwner(), new f(new b(this, 5)));
        this.getReadStateManager().attachReadStateExecutor(this.u);
        this.getReadStateManager().attachReadStateExecutor(this.w);
        T0 t01 = this.t;
        if(t01 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            t01 = null;
        }
        t01.fragmentRecentArticleList.setAdapter(this.y);
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(t01.fragmentRecentArticleList.getContext());
        t01.fragmentRecentArticleList.setLayoutManager(linearLayoutManager0);
        J7.n n0 = new J7.n();
        t01.fragmentRecentArticleList.setItemAnimator(n0);
        Md.e e0 = new Md.e(t01.fragmentRecentArticleList.getContext());
        t01.fragmentRecentArticleList.addItemDecoration(e0);
        T0 t02 = this.t;
        if(t02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            t02 = null;
        }
        k k0 = new k(this, 11);
        t02.fragmentRecentArticleLayoutRefreshList.setOnRefreshListener(k0);
        T0 t03 = this.t;
        if(t03 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            t00 = t03;
        }
        l9.f f0 = new l9.f(this, 9);
        t00.fragmentRecentArticleErrorLayout.setOnButtonClickListener(f0);
    }

    @Override  // net.daum.android.cafe.activity.myhome.K
    public void refresh() {
        this.n().reloadData();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public boolean scrollTop() {
        T0 t00 = null;
        T0 t01 = this.t;
        if(t01 == null) {
            return true;
        }
        if(t01 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            t01 = null;
        }
        if(n0.invoke(t01.fragmentRecentArticleList) == 0) {
            return false;
        }
        T0 t02 = this.t;
        if(t02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            t00 = t02;
        }
        t00.fragmentRecentArticleList.scrollToPosition(0);
        return true;
    }

    public final void setReadStateManager(ReadStateManager readStateManager0) {
        A.checkNotNullParameter(readStateManager0, "<set-?>");
        this.readStateManager = readStateManager0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public void stopScroll() {
        T0 t00 = this.t;
        if(t00 == null) {
            return;
        }
        if(t00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            t00 = null;
        }
        t00.fragmentRecentArticleList.stopScroll();
    }
}

