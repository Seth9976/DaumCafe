package net.daum.android.cafe.activity.cafe.home.tabs.best;

import Ib.U;
import Ld.e;
import U7.a;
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
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import l9.f;
import m3.k;
import n1.c;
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
import net.daum.android.cafe.model.block.entity.Unblock;
import net.daum.android.cafe.util.n0;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000\u0089\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000B\n\u0002\b\u0002*\u00018\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J$\u0010$\u001A\u00020%2\u0006\u0010&\u001A\u00020\'2\b\u0010(\u001A\u0004\u0018\u00010)2\b\u0010*\u001A\u0004\u0018\u00010+H\u0016J\u001A\u0010,\u001A\u00020-2\u0006\u0010.\u001A\u00020%2\b\u0010*\u001A\u0004\u0018\u00010+H\u0016J\b\u0010/\u001A\u00020-H\u0016J\b\u00100\u001A\u00020-H\u0002J\b\u00101\u001A\u00020-H\u0002J\b\u00102\u001A\u00020-H\u0002J\b\u00103\u001A\u00020-H\u0002J\u0010\u00104\u001A\u00020-2\u0006\u00105\u001A\u000206H\u0002J\r\u00107\u001A\u000208H\u0002\u00A2\u0006\u0002\u00109J\u0010\u0010:\u001A\u00020-2\u0006\u0010;\u001A\u00020<H\u0002J\b\u0010=\u001A\u00020-H\u0016J\b\u0010>\u001A\u00020?H\u0016J\b\u0010@\u001A\u00020-H\u0016R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u001B\u0010\f\u001A\u00020\r8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0010\u0010\u000B\u001A\u0004\b\u000E\u0010\u000FR\u000E\u0010\u0011\u001A\u00020\u0012X\u0082.\u00A2\u0006\u0002\n\u0000R\u001B\u0010\u0013\u001A\u00020\u00148BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0017\u0010\u000B\u001A\u0004\b\u0015\u0010\u0016R\u000E\u0010\u0018\u001A\u00020\u0019X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001A\u001A\u00020\u001BX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001C\u001A\u00020\u001DX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u001E\u001A\u00020\u001F8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b \u0010!\"\u0004\b\"\u0010#\u00A8\u0006A"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/tabs/best/BestArticleFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/myhome/Refreshable;", "Lnet/daum/android/cafe/activity/cafe/home/TopScrollableView;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "parentFragmentViewModel", "Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", "getParentFragmentViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", "parentFragmentViewModel$delegate", "binding", "Lnet/daum/android/cafe/databinding/FragmentBestArticleBinding;", "viewModel", "Lnet/daum/android/cafe/activity/cafe/home/tabs/best/BestArticleViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/tabs/best/BestArticleViewModel;", "viewModel$delegate", "articleListAdapter", "Lnet/daum/android/cafe/activity/cafe/home/adapter/CafeHomeArticleListAdapter;", "loadMoreAdapter", "Lnet/daum/android/cafe/widget/recycler/LoadMoreAdapter;", "adapter", "Landroidx/recyclerview/widget/ConcatAdapter;", "readStateManager", "Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;", "getReadStateManager", "()Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;", "setReadStateManager", "(Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "initListView", "initErrorLayout", "initObserve", "showMoreRetry", "displayErrorLayout", "it", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "getArticleClickListener", "net/daum/android/cafe/activity/cafe/home/tabs/best/BestArticleFragment$getArticleClickListener$1", "()Lnet/daum/android/cafe/activity/cafe/home/tabs/best/BestArticleFragment$getArticleClickListener$1;", "onUnblockClick", "unblock", "Lnet/daum/android/cafe/model/block/entity/Unblock;", "refresh", "scrollTop", "", "stopScroll", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class BestArticleFragment extends n implements L, K {
    public static final int $stable = 8;
    public final l q;
    public final l r;
    public ReadStateManager readStateManager;
    public U s;
    public final l t;
    public final d u;
    public final e v;
    public final s w;

    public BestArticleFragment() {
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

            public final c invoke() {
                a a0 = this.$extrasProducer;
                if(a0 != null) {
                    c c0 = (c)a0.invoke();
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
        net.daum.android.cafe.activity.cafe.home.tabs.best.BestArticleFragment.special..inlined.viewModels.default.1 bestArticleFragment$special$$inlined$viewModels$default$10 = new a() {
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
        l l0 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, bestArticleFragment$special$$inlined$viewModels$default$10);
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(CafeHomeViewModel.class), new a() {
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
        }, new a(l0) {
            final a $extrasProducer;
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
                a a0 = this.$extrasProducer;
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
        }, new a(l0) {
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
        net.daum.android.cafe.activity.cafe.home.tabs.best.BestArticleFragment.special..inlined.viewModels.default.6 bestArticleFragment$special$$inlined$viewModels$default$60 = new a() {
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
        l l1 = kotlin.n.lazy(LazyThreadSafetyMode.NONE, bestArticleFragment$special$$inlined$viewModels$default$60);
        this.t = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(m.class), new a() {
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
        }, new a(l1) {
            final a $extrasProducer;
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
                a a0 = this.$extrasProducer;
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
        }, new a(l1) {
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
        d d0 = new d("N", new net.daum.android.cafe.activity.cafe.home.tabs.best.e(this), new U7.l() {
            {
                super(1, object0, BestArticleFragment.class, "onUnblockClick", "onUnblockClick(Lnet/daum/android/cafe/model/block/entity/Unblock;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Unblock)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(Unblock unblock0) {
                A.checkNotNullParameter(unblock0, "p0");
                BestArticleFragment.access$onUnblockClick(((BestArticleFragment)this.receiver), unblock0);
            }
        });
        this.u = d0;
        e e0 = new e(true, new net.daum.android.cafe.activity.cafe.home.tabs.best.c(this, 1));
        this.v = e0;
        this.w = new s(new Q0[]{d0, e0});

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.cafe.home.tabs.best.BestArticleFragment.special..inlined.viewModels.default.5 extends Lambda implements a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.cafe.home.tabs.best.BestArticleFragment.special..inlined.viewModels.default.5(J j0) {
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

    public static final O access$getActivityViewModel(BestArticleFragment bestArticleFragment0) {
        return (O)bestArticleFragment0.q.getValue();
    }

    public static final m access$getViewModel(BestArticleFragment bestArticleFragment0) {
        return bestArticleFragment0.n();
    }

    public static final void access$onUnblockClick(BestArticleFragment bestArticleFragment0, Unblock unblock0) {
        ((CafeHomeViewModel)bestArticleFragment0.r.getValue()).unblock(unblock0);
        t.click$default(Section.cafe, Page.hot_article_2, Layer.unblock_btn, null, null, null, 56, null);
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
        U u0 = null;
        if(errorLayoutType0 == ErrorLayoutType.NONE) {
            U u1 = this.s;
            if(u1 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                u1 = null;
            }
            u1.fragmentBestArticleLayoutRefreshList.setVisibility(0);
            U u2 = this.s;
            if(u2 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                u2 = null;
            }
            u2.fragmentBestArticleErrorLayoutWrapper.setVisibility(8);
            U u3 = this.s;
            if(u3 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                u0 = u3;
            }
            u0.fragmentBestArticleErrorLayout.hide();
            return;
        }
        U u4 = this.s;
        if(u4 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            u4 = null;
        }
        u4.fragmentBestArticleLayoutRefreshList.setVisibility(8);
        U u5 = this.s;
        if(u5 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            u5 = null;
        }
        u5.fragmentBestArticleErrorLayoutWrapper.setVisibility(0);
        U u6 = this.s;
        if(u6 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            u0 = u6;
        }
        u0.fragmentBestArticleErrorLayout.show(errorLayoutType0);
    }

    public final m n() {
        return (m)this.t.getValue();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        U u0 = U.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(u0, "inflate(...)");
        this.s = u0;
        if(u0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            u0 = null;
        }
        View view0 = u0.getRoot();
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
        this.getReadStateManager().attachReadStateExecutor(this.u);
        U u0 = this.s;
        if(u0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            u0 = null;
        }
        u0.fragmentBestArticleList.setAdapter(this.w);
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(u0.fragmentBestArticleList.getContext());
        u0.fragmentBestArticleList.setLayoutManager(linearLayoutManager0);
        J7.n n0 = new J7.n();
        u0.fragmentBestArticleList.setItemAnimator(n0);
        Md.e e0 = new Md.e(u0.fragmentBestArticleList.getContext());
        u0.fragmentBestArticleList.addItemDecoration(e0);
        U u1 = this.s;
        if(u1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            u1 = null;
        }
        k k0 = new k(this, 8);
        u1.fragmentBestArticleLayoutRefreshList.setOnRefreshListener(k0);
        U u2 = this.s;
        if(u2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            u2 = null;
        }
        f f0 = new f(this, 6);
        u2.fragmentBestArticleErrorLayout.setOnButtonClickListener(f0);
        net.daum.android.cafe.v5.presentation.base.r r0 = ((CafeHomeViewModel)this.r.getValue()).getViewPagerEvent();
        BestArticleFragment.initObserve.1 bestArticleFragment$initObserve$10 = new BestArticleFragment.initObserve.1(this, null);
        FlowKt.launchWithLifecycle(r0, this, Lifecycle.State.RESUMED, bestArticleFragment$initObserve$10);
        FlowKt.launchWithLifecycle$default(((CafeHomeViewModel)this.r.getValue()).getBlockMemberEvent(), this, null, new BestArticleFragment.initObserve.2(this, null), 2, null);
        m m0 = this.n();
        m0.getArticlesLiveData().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.home.tabs.best.f(new b(this, 0)));
        m0.getInitLoadingEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.home.tabs.best.f(new b(this, 1)));
        m0.getMoreLoadingEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.home.tabs.best.f(new b(this, 2)));
        m0.getScrollTopEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.home.tabs.best.f(new b(this, 3)));
        m0.getErrorLayoutTypeEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.home.tabs.best.f(new b(this, 4)));
    }

    @Override  // net.daum.android.cafe.activity.myhome.K
    public void refresh() {
        this.n().reloadData();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public boolean scrollTop() {
        U u0 = null;
        U u1 = this.s;
        if(u1 == null) {
            return true;
        }
        if(u1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            u1 = null;
        }
        if(n0.invoke(u1.fragmentBestArticleList) == 0) {
            return false;
        }
        U u2 = this.s;
        if(u2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            u0 = u2;
        }
        u0.fragmentBestArticleList.scrollToPosition(0);
        return true;
    }

    public final void setReadStateManager(ReadStateManager readStateManager0) {
        A.checkNotNullParameter(readStateManager0, "<set-?>");
        this.readStateManager = readStateManager0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public void stopScroll() {
        U u0 = this.s;
        if(u0 == null) {
            return;
        }
        if(u0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            u0 = null;
        }
        u0.fragmentBestArticleList.stopScroll();
    }
}

