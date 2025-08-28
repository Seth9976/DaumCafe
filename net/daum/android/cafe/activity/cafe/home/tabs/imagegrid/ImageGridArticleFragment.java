package net.daum.android.cafe.activity.cafe.home.tabs.imagegrid;

import Ib.b0;
import J7.m;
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
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.articlelist.read.ReadStateManager;
import net.daum.android.cafe.activity.cafe.home.L;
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
import r9.c;

@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000B\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0006*\u00028>\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J$\u0010!\u001A\u00020\"2\u0006\u0010#\u001A\u00020$2\b\u0010%\u001A\u0004\u0018\u00010&2\b\u0010\'\u001A\u0004\u0018\u00010(H\u0016J\u001A\u0010)\u001A\u00020*2\u0006\u0010+\u001A\u00020\"2\b\u0010\'\u001A\u0004\u0018\u00010(H\u0016J\b\u0010,\u001A\u00020*H\u0016J\b\u0010-\u001A\u00020*H\u0002J\b\u0010.\u001A\u00020*H\u0002J\b\u0010/\u001A\u00020*H\u0002J\u0010\u00100\u001A\u00020*2\u0006\u00101\u001A\u000202H\u0002J\b\u00103\u001A\u00020*H\u0002J\u0010\u00104\u001A\u00020*2\u0006\u00105\u001A\u000206H\u0002J\r\u00107\u001A\u000208H\u0002\u00A2\u0006\u0002\u00109J\u0010\u0010:\u001A\u00020*2\u0006\u0010;\u001A\u00020<H\u0002J\r\u0010=\u001A\u00020>H\u0002\u00A2\u0006\u0002\u0010?J\b\u0010@\u001A\u00020*H\u0016J\b\u0010A\u001A\u000202H\u0016J\b\u0010B\u001A\u00020*H\u0016R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u001B\u0010\f\u001A\u00020\r8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0010\u0010\u000B\u001A\u0004\b\u000E\u0010\u000FR\u001B\u0010\u0011\u001A\u00020\u00128BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0013\u0010\u0014R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0019\u001A\u00020\u001AX\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u001E\u0010\u001B\u001A\u00020\u001C8\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u001D\u0010\u001E\"\u0004\b\u001F\u0010 \u00A8\u0006C"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/tabs/imagegrid/ImageGridArticleFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/myhome/Refreshable;", "Lnet/daum/android/cafe/activity/cafe/home/TopScrollableView;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "parentFragmentViewModel", "Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", "getParentFragmentViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", "parentFragmentViewModel$delegate", "viewModel", "Lnet/daum/android/cafe/activity/cafe/home/tabs/imagegrid/ImageGridArticleViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/tabs/imagegrid/ImageGridArticleViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "binding", "Lnet/daum/android/cafe/databinding/FragmentFanmagazineBinding;", "imageGridArticleListAdapter", "Lnet/daum/android/cafe/activity/cafe/home/tabs/imagegrid/adpater/ImageGridArticleListAdapter;", "readStateManager", "Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;", "getReadStateManager", "()Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;", "setReadStateManager", "(Lnet/daum/android/cafe/activity/cafe/articlelist/read/ReadStateManager;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "initListView", "initErrorLayout", "initObserve", "setHasMore", "hasMore", "", "showMoreRetry", "displayErrorLayout", "it", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "getArticleClickListener", "net/daum/android/cafe/activity/cafe/home/tabs/imagegrid/ImageGridArticleFragment$getArticleClickListener$1", "()Lnet/daum/android/cafe/activity/cafe/home/tabs/imagegrid/ImageGridArticleFragment$getArticleClickListener$1;", "onUnblockClick", "unblock", "Lnet/daum/android/cafe/model/block/entity/Unblock;", "getMoreListListener", "net/daum/android/cafe/activity/cafe/home/tabs/imagegrid/ImageGridArticleFragment$getMoreListListener$1", "()Lnet/daum/android/cafe/activity/cafe/home/tabs/imagegrid/ImageGridArticleFragment$getMoreListListener$1;", "refresh", "scrollTop", "stopScroll", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class ImageGridArticleFragment extends a implements L, K {
    public static final int $stable;
    public final l q;
    public final l r;
    public ReadStateManager readStateManager;
    public final ImageGridArticleFragment.special..inlined.cafeViewModels.default.1 s;
    public b0 t;
    public final c u;
    public static final z[] v;

    static {
        ImageGridArticleFragment.v = new z[]{com.google.common.base.z.t(ImageGridArticleFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/cafe/home/tabs/imagegrid/ImageGridArticleViewModel;", 0)};
        ImageGridArticleFragment.$stable = 8;
    }

    public ImageGridArticleFragment() {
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
        net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.ImageGridArticleFragment.special..inlined.viewModels.default.1 imageGridArticleFragment$special$$inlined$viewModels$default$10 = new U7.a() {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, imageGridArticleFragment$special$$inlined$viewModels$default$10);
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
        net.daum.android.cafe.v5.presentation.base.O o0 = new net.daum.android.cafe.v5.presentation.base.O(this);
        this.s = new ImageGridArticleFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.u = new c(new d(this), new U7.l() {
            {
                super(1, object0, ImageGridArticleFragment.class, "onUnblockClick", "onUnblockClick(Lnet/daum/android/cafe/model/block/entity/Unblock;)V", 0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Unblock)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(Unblock unblock0) {
                A.checkNotNullParameter(unblock0, "p0");
                ImageGridArticleFragment.access$onUnblockClick(((ImageGridArticleFragment)this.receiver), unblock0);
            }
        }, new e(this));
    }

    public static final O access$getActivityViewModel(ImageGridArticleFragment imageGridArticleFragment0) {
        return (O)imageGridArticleFragment0.q.getValue();
    }

    public static final void access$onUnblockClick(ImageGridArticleFragment imageGridArticleFragment0, Unblock unblock0) {
        ((CafeHomeViewModel)imageGridArticleFragment0.r.getValue()).unblock(unblock0);
        t.click$default(Section.cafe, Page.img_article, Layer.unblock_btn, null, null, null, 56, null);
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
        b0 b00 = null;
        if(errorLayoutType0 == ErrorLayoutType.NONE) {
            b0 b01 = this.t;
            if(b01 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                b01 = null;
            }
            b01.fragmentFanmagazineLayoutRefresh.setVisibility(0);
            b0 b02 = this.t;
            if(b02 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                b02 = null;
            }
            b02.fragmentFanmagazineErrorLayoutWrapper.setVisibility(8);
            b0 b03 = this.t;
            if(b03 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                b00 = b03;
            }
            b00.fragmentFanmagazineErrorLayout.hide();
            return;
        }
        b0 b04 = this.t;
        if(b04 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b04 = null;
        }
        b04.fragmentFanmagazineLayoutRefresh.setVisibility(8);
        b0 b05 = this.t;
        if(b05 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b05 = null;
        }
        b05.fragmentFanmagazineErrorLayoutWrapper.setVisibility(0);
        b0 b06 = this.t;
        if(b06 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            b00 = b06;
        }
        b00.fragmentFanmagazineErrorLayout.show(errorLayoutType0);
    }

    public final net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.r n() {
        return (net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.r)this.s.getValue(this, ImageGridArticleFragment.v[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        b0 b00 = b0.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(b00, "inflate(...)");
        this.t = b00;
        if(b00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b00 = null;
        }
        View view0 = b00.getRoot();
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
        ReadStateManager readStateManager0 = this.getReadStateManager();
        c c0 = this.u;
        readStateManager0.attachReadStateExecutor(c0);
        ImageGridArticleFragment.initListView.layout.1 imageGridArticleFragment$initListView$layout$10 = new ImageGridArticleFragment.initListView.layout.1(this.getContext(), 2);  // 初始化器: Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V
        imageGridArticleFragment$initListView$layout$10.setSpanSizeLookup(new g(this));
        b0 b00 = this.t;
        if(b00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b00 = null;
        }
        b00.fragmentFanmagazineList.setAdapter(c0);
        b00.fragmentFanmagazineList.setLayoutManager(imageGridArticleFragment$initListView$layout$10);
        m m0 = new m();
        b00.fragmentFanmagazineList.setItemAnimator(m0);
        Md.e e0 = new Md.e(b00.fragmentFanmagazineList.getContext());
        b00.fragmentFanmagazineList.addItemDecoration(e0);
        b0 b01 = this.t;
        if(b01 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b01 = null;
        }
        k k0 = new k(this, 10);
        b01.fragmentFanmagazineLayoutRefresh.setOnRefreshListener(k0);
        b0 b02 = this.t;
        if(b02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b02 = null;
        }
        f f0 = new f(this, 8);
        b02.fragmentFanmagazineErrorLayout.setOnButtonClickListener(f0);
        net.daum.android.cafe.v5.presentation.base.r r0 = ((CafeHomeViewModel)this.r.getValue()).getViewPagerEvent();
        ImageGridArticleFragment.initObserve.1 imageGridArticleFragment$initObserve$10 = new ImageGridArticleFragment.initObserve.1(this, null);
        FlowKt.launchWithLifecycle(r0, this, Lifecycle.State.RESUMED, imageGridArticleFragment$initObserve$10);
        FlowKt.launchWithLifecycle$default(((CafeHomeViewModel)this.r.getValue()).getBlockMemberEvent(), this, null, new ImageGridArticleFragment.initObserve.2(this, null), 2, null);
        net.daum.android.cafe.activity.cafe.home.tabs.imagegrid.r r1 = this.n();
        r1.getArticlesLiveData().observe(this.getViewLifecycleOwner(), new h(new b(this, 0)));
        r1.getInitLoadingEvent().observe(this.getViewLifecycleOwner(), new h(new b(this, 1)));
        r1.getMoreLoadingEvent().observe(this.getViewLifecycleOwner(), new h(new b(this, 2)));
        r1.getScrollTopEvent().observe(this.getViewLifecycleOwner(), new h(new b(this, 3)));
        r1.getErrorLayoutTypeEvent().observe(this.getViewLifecycleOwner(), new h(new b(this, 4)));
    }

    @Override  // net.daum.android.cafe.activity.myhome.K
    public void refresh() {
        this.n().reloadData();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public boolean scrollTop() {
        b0 b00 = null;
        b0 b01 = this.t;
        if(b01 == null) {
            return true;
        }
        if(b01 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b01 = null;
        }
        if(n0.invoke(b01.fragmentFanmagazineList) == 0) {
            return false;
        }
        b0 b02 = this.t;
        if(b02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            b00 = b02;
        }
        b00.fragmentFanmagazineList.scrollToPosition(0);
        return true;
    }

    public final void setReadStateManager(ReadStateManager readStateManager0) {
        A.checkNotNullParameter(readStateManager0, "<set-?>");
        this.readStateManager = readStateManager0;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public void stopScroll() {
        b0 b00 = this.t;
        if(b00 == null) {
            return;
        }
        if(b00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            b00 = null;
        }
        b00.fragmentFanmagazineList.stopScroll();
    }
}

