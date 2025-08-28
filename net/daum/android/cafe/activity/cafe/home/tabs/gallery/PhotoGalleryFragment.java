package net.daum.android.cafe.activity.cafe.home.tabs.gallery;

import Ib.J0;
import J7.m;
import Ld.e;
import U7.a;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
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
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.z;
import m3.k;
import n1.c;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.home.L;
import net.daum.android.cafe.activity.cafe.home.base.CafeHomeViewModel;
import net.daum.android.cafe.activity.myhome.K;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.util.n0;
import net.daum.android.cafe.v5.presentation.base.CafeNewBaseFragment;
import net.daum.android.cafe.widget.errorlayout.ErrorLayoutType;

@Metadata(d1 = {"\u0000y\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0002*\u00013\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\"2\b\u0010#\u001A\u0004\u0018\u00010$2\b\u0010%\u001A\u0004\u0018\u00010&H\u0016J\u001A\u0010\'\u001A\u00020(2\u0006\u0010)\u001A\u00020 2\b\u0010%\u001A\u0004\u0018\u00010&H\u0016J\b\u0010*\u001A\u00020(H\u0016J\b\u0010+\u001A\u00020(H\u0002J\b\u0010,\u001A\u00020(H\u0002J\b\u0010-\u001A\u00020(H\u0002J\b\u0010.\u001A\u00020(H\u0002J\u0010\u0010/\u001A\u00020(2\u0006\u00100\u001A\u000201H\u0002J\r\u00102\u001A\u000203H\u0002¢\u0006\u0002\u00104J\b\u00105\u001A\u00020(H\u0016J\b\u00106\u001A\u000207H\u0016J\b\u00108\u001A\u00020(H\u0016R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u001B\u0010\f\u001A\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u000B\u001A\u0004\b\u000E\u0010\u000FR\u001B\u0010\u0011\u001A\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0013\u0010\u0014R\u000E\u0010\u0017\u001A\u00020\u0018X\u0082.¢\u0006\u0002\n\u0000R\u000E\u0010\u0019\u001A\u00020\u001AX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u001B\u001A\u00020\u001CX\u0082\u0004¢\u0006\u0002\n\u0000R\u000E\u0010\u001D\u001A\u00020\u001EX\u0082\u0004¢\u0006\u0002\n\u0000¨\u00069"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/home/tabs/gallery/PhotoGalleryFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "Lnet/daum/android/cafe/activity/myhome/Refreshable;", "Lnet/daum/android/cafe/activity/cafe/home/TopScrollableView;", "<init>", "()V", "activityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "activityViewModel$delegate", "Lkotlin/Lazy;", "parentFragmentViewModel", "Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", "getParentFragmentViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/base/CafeHomeViewModel;", "parentFragmentViewModel$delegate", "viewModel", "Lnet/daum/android/cafe/activity/cafe/home/tabs/gallery/PhotoGalleryViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/cafe/home/tabs/gallery/PhotoGalleryViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "binding", "Lnet/daum/android/cafe/databinding/FragmentPhotoArticleBinding;", "photoGalleryAdapter", "Lnet/daum/android/cafe/activity/cafe/home/tabs/gallery/PhotoGalleryAdapter;", "loadMoreAdapter", "Lnet/daum/android/cafe/widget/recycler/LoadMoreAdapter;", "adapter", "Landroidx/recyclerview/widget/ConcatAdapter;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "onResume", "initListView", "initErrorLayout", "initObserve", "showMoreRetry", "displayErrorLayout", "it", "Lnet/daum/android/cafe/widget/errorlayout/ErrorLayoutType;", "getArticleClickListener", "net/daum/android/cafe/activity/cafe/home/tabs/gallery/PhotoGalleryFragment$getArticleClickListener$1", "()Lnet/daum/android/cafe/activity/cafe/home/tabs/gallery/PhotoGalleryFragment$getArticleClickListener$1;", "refresh", "scrollTop", "", "stopScroll", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class PhotoGalleryFragment extends CafeNewBaseFragment implements L, K {
    public static final int $stable;
    public final l l;
    public final l m;
    public final PhotoGalleryFragment.special..inlined.cafeViewModels.default.1 n;
    public J0 o;
    public final f p;
    public final e q;
    public final s r;
    public static final z[] s;

    static {
        PhotoGalleryFragment.s = new z[]{com.google.common.base.z.t(PhotoGalleryFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/cafe/home/tabs/gallery/PhotoGalleryViewModel;", 0)};
        PhotoGalleryFragment.$stable = 8;
    }

    public PhotoGalleryFragment() {
        super();
        this.l = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(O.class), new a() {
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

            public final androidx.lifecycle.J0 invoke() {
                return this.$this_activityViewModels.requireActivity().getDefaultViewModelProviderFactory();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        net.daum.android.cafe.activity.cafe.home.tabs.gallery.PhotoGalleryFragment.special..inlined.viewModels.default.1 photoGalleryFragment$special$$inlined$viewModels$default$10 = new a() {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, photoGalleryFragment$special$$inlined$viewModels$default$10);
        this.m = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(CafeHomeViewModel.class), new a() {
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

            public final androidx.lifecycle.J0 invoke() {
                P0 p00 = FragmentViewModelLazyKt.access$viewModels$lambda-1(this.$owner$delegate);
                r r0 = p00 instanceof r ? ((r)p00) : null;
                if(r0 != null) {
                    androidx.lifecycle.J0 j00 = r0.getDefaultViewModelProviderFactory();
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
        this.n = new PhotoGalleryFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        f f0 = new f(new j(this));
        this.p = f0;
        e e0 = new e(true, new g(this, 1));
        this.q = e0;
        this.r = new s(new Q0[]{f0, e0});
    }

    public static final O access$getActivityViewModel(PhotoGalleryFragment photoGalleryFragment0) {
        return (O)photoGalleryFragment0.l.getValue();
    }

    public static final u access$getViewModel(PhotoGalleryFragment photoGalleryFragment0) {
        return photoGalleryFragment0.m();
    }

    public final void l(ErrorLayoutType errorLayoutType0) {
        J0 j00 = null;
        if(errorLayoutType0 == ErrorLayoutType.NONE) {
            J0 j01 = this.o;
            if(j01 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                j01 = null;
            }
            j01.fragmentPhotoArticleLayoutRefresh.setVisibility(0);
            J0 j02 = this.o;
            if(j02 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                j02 = null;
            }
            j02.fragmentPhotoArticleErrorLayoutWrapper.setVisibility(8);
            J0 j03 = this.o;
            if(j03 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                j00 = j03;
            }
            j00.fragmentPhotoArticleErrorLayout.hide();
            return;
        }
        J0 j04 = this.o;
        if(j04 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j04 = null;
        }
        j04.fragmentPhotoArticleLayoutRefresh.setVisibility(8);
        J0 j05 = this.o;
        if(j05 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j05 = null;
        }
        j05.fragmentPhotoArticleErrorLayoutWrapper.setVisibility(0);
        J0 j06 = this.o;
        if(j06 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            j00 = j06;
        }
        j00.fragmentPhotoArticleErrorLayout.show(errorLayoutType0);
    }

    public final u m() {
        return (u)this.n.getValue(this, PhotoGalleryFragment.s[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        J0 j00 = J0.inflate(layoutInflater0);
        A.checkNotNullExpressionValue(j00, "inflate(...)");
        this.o = j00;
        if(j00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j00 = null;
        }
        View view0 = j00.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        this.m().sync(((O)this.l.getValue()).getArticleUpdateHistory());
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        J0 j00 = this.o;
        if(j00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j00 = null;
        }
        j00.fragmentPhotoArticleList.setAdapter(this.r);
        LinearLayoutManager linearLayoutManager0 = new LinearLayoutManager(j00.fragmentPhotoArticleList.getContext(), 1, false);
        j00.fragmentPhotoArticleList.setLayoutManager(linearLayoutManager0);
        m m0 = new m();
        j00.fragmentPhotoArticleList.setItemAnimator(m0);
        Md.e e0 = new Md.e(j00.fragmentPhotoArticleList.getContext());
        j00.fragmentPhotoArticleList.addItemDecoration(e0);
        J0 j01 = this.o;
        if(j01 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j01 = null;
        }
        k k0 = new k(this, 9);
        j01.fragmentPhotoArticleLayoutRefresh.setOnRefreshListener(k0);
        J0 j02 = this.o;
        if(j02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j02 = null;
        }
        l9.f f0 = new l9.f(this, 7);
        j02.fragmentPhotoArticleErrorLayout.setOnButtonClickListener(f0);
        net.daum.android.cafe.v5.presentation.base.r r0 = ((CafeHomeViewModel)this.m.getValue()).getViewPagerEvent();
        PhotoGalleryFragment.initObserve.1 photoGalleryFragment$initObserve$10 = new PhotoGalleryFragment.initObserve.1(this, null);
        FlowKt.launchWithLifecycle(r0, this, Lifecycle.State.RESUMED, photoGalleryFragment$initObserve$10);
        FlowKt.launchWithLifecycle$default(((CafeHomeViewModel)this.m.getValue()).getBlockMemberEvent(), this, null, new PhotoGalleryFragment.initObserve.2(this, null), 2, null);
        u u0 = this.m();
        u0.getGalleryLiveData().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.home.tabs.gallery.k(new h(this, 0)));
        u0.getInitLoadingEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.home.tabs.gallery.k(new h(this, 1)));
        u0.getMoreLoadingEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.home.tabs.gallery.k(new h(this, 2)));
        u0.getScrollTopEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.home.tabs.gallery.k(new h(this, 3)));
        u0.getErrorLayoutTypeEvent().observe(this.getViewLifecycleOwner(), new net.daum.android.cafe.activity.cafe.home.tabs.gallery.k(new h(this, 4)));
    }

    @Override  // net.daum.android.cafe.activity.myhome.K
    public void refresh() {
        this.m().reloadData();
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public boolean scrollTop() {
        J0 j00 = null;
        J0 j01 = this.o;
        if(j01 == null) {
            return true;
        }
        if(j01 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j01 = null;
        }
        if(n0.invoke(j01.fragmentPhotoArticleList) == 0) {
            return false;
        }
        J0 j02 = this.o;
        if(j02 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            j00 = j02;
        }
        j00.fragmentPhotoArticleList.scrollToPosition(0);
        return true;
    }

    @Override  // net.daum.android.cafe.activity.cafe.home.L
    public void stopScroll() {
        J0 j00 = this.o;
        if(j00 == null) {
            return;
        }
        if(j00 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            j00 = null;
        }
        j00.fragmentPhotoArticleList.stopScroll();
    }
}

