package net.daum.android.cafe.activity.cafe.search;

import E9.a;
import E9.g;
import G9.o;
import Ib.X0;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import gb.m;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.l;
import kotlin.reflect.z;
import net.daum.android.cafe.activity.cafe.O;
import net.daum.android.cafe.activity.cafe.search.suggest.SearchContentsHistoryInteractorImpl;
import net.daum.android.cafe.activity.cafe.search.suggest.f;
import net.daum.android.cafe.activity.cafe.search.suggest.i;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.external.retrofit.v;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.util.setting.b;

@Metadata(d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000E\n\u0002\b\u0003\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 A2\u00020\u0001:\u0001AB\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J$\u00100\u001A\u0002012\u0006\u00102\u001A\u0002032\b\u00104\u001A\u0004\u0018\u0001052\b\u00106\u001A\u0004\u0018\u000107H\u0016J\b\u00108\u001A\u000209H\u0016J\u0010\u0010:\u001A\u0002092\u0006\u0010\u0012\u001A\u00020\u0013H\u0002J\u0010\u0010;\u001A\u0002092\u0006\u0010\u0012\u001A\u00020\u0013H\u0002J\u0010\u0010<\u001A\u0002092\u0006\u0010\u0012\u001A\u00020\u0013H\u0002J\b\u0010=\u001A\u000209H\u0002J\b\u0010>\u001A\u000209H\u0016R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u001B\u0010\n\u001A\u00020\u000B8BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\u000E\u0010\u000F\u001A\u0004\b\f\u0010\rR\u000E\u0010\u0010\u001A\u00020\u0011X\u0082\u0004\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0012\u001A\u00020\u0013X\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0014\u001A\u00020\u0015X\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0016\u001A\u00020\u0017X\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u0018\u001A\u00020\u0019X\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001A\u001A\u00020\u001BX\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u001C\u001A\u00020\u001DX\u0082.\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u001E\u001A\u00020\u001F8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b \u0010!R\u000E\u0010\"\u001A\u00020#X\u0082\u000E\u00A2\u0006\u0002\n\u0000R*\u0010$\u001A\b\u0012\u0004\u0012\u00020&0%8\u0006@\u0006X\u0087.\u00A2\u0006\u0014\n\u0000\u0012\u0004\b\'\u0010\u0003\u001A\u0004\b(\u0010)\"\u0004\b*\u0010+R\u0014\u0010,\u001A\u00020-X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b.\u0010/R\u000E\u0010?\u001A\u00020@X\u0082\u0004\u00A2\u0006\u0002\n\u0000\u00A8\u0006B"}, d2 = {"Lnet/daum/android/cafe/activity/cafe/search/SearchContentsFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "cafeActivityViewModel", "Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "getCafeActivityViewModel", "()Lnet/daum/android/cafe/activity/cafe/CafeActivityViewModel;", "cafeActivityViewModel$delegate", "Lkotlin/Lazy;", "viewModel", "Lnet/daum/android/cafe/activity/cafe/search/SearchContentsViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/cafe/search/SearchContentsViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "api", "Lnet/daum/android/cafe/activity/cafe/search/content/SearchContentsApi;", "binding", "Lnet/daum/android/cafe/databinding/FragmentSearchContentsBinding;", "historyView", "Lnet/daum/android/cafe/activity/cafe/search/suggest/SearchContentsHistoryContract$View;", "historyPresenter", "Lnet/daum/android/cafe/activity/cafe/search/suggest/SearchContentsHistoryContract$Presenter;", "headerView", "Lnet/daum/android/cafe/activity/cafe/search/header/SearchContentsHeaderContract$View;", "searchView", "Lnet/daum/android/cafe/activity/cafe/search/content/SearchContentsContract$View;", "searchPresenter", "Lnet/daum/android/cafe/activity/cafe/search/content/SearchContentsContract$Presenter;", "grpCode", "", "getGrpCode", "()Ljava/lang/String;", "isSearchStarted", "", "dataStore", "Lnet/daum/android/cafe/util/setting/DataStoreAdapter;", "Lnet/daum/android/cafe/model/SearchHistory;", "getDataStore$annotations", "getDataStore", "()Lnet/daum/android/cafe/util/setting/DataStoreAdapter;", "setDataStore", "(Lnet/daum/android/cafe/util/setting/DataStoreAdapter;)V", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onResume", "", "initHeaderView", "initSearch", "initHistory", "observeViewModel", "onPause", "bridge", "Lnet/daum/android/cafe/activity/cafe/search/SearchContentsBridge;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchContentsFragment extends c {
    public static final int $stable;
    public final k A;
    public final j B;
    public static final z[] C;
    public static final h Companion;
    public b dataStore;
    public final l q;
    public final SearchContentsFragment.special..inlined.cafeViewModels.default.1 r;
    public final a s;
    public X0 t;
    public i u;
    public f v;
    public o w;
    public E9.o x;
    public E9.l y;
    public boolean z;

    static {
        SearchContentsFragment.C = new z[]{com.google.common.base.z.t(SearchContentsFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/cafe/search/SearchContentsViewModel;", 0)};
        SearchContentsFragment.Companion = new h(null);
        SearchContentsFragment.$stable = 8;
    }

    public SearchContentsFragment() {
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
        net.daum.android.cafe.v5.presentation.base.O o0 = new net.daum.android.cafe.v5.presentation.base.O(this);
        this.r = new SearchContentsFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.s = v.INSTANCE.getSearchContentsApi();
        this.A = new k(this);
        this.B = new j(this);
    }

    public static final O access$getCafeActivityViewModel(SearchContentsFragment searchContentsFragment0) {
        return (O)searchContentsFragment0.q.getValue();
    }

    public static final String access$getGrpCode(SearchContentsFragment searchContentsFragment0) {
        return searchContentsFragment0.m().getGrpCode();
    }

    public final b getDataStore() {
        b b0 = this.dataStore;
        if(b0 != null) {
            return b0;
        }
        A.throwUninitializedPropertyAccessException("dataStore");
        return null;
    }

    public static void getDataStore$annotations() {
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final androidx.activity.G h() {
        return this.A;
    }

    public final SearchContentsViewModel m() {
        return (SearchContentsViewModel)this.r.getValue(this, SearchContentsFragment.C[0]);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        X0 x00 = null;
        if(this.t == null) {
            X0 x01 = X0.inflate(this.getLayoutInflater());
            A.checkNotNullExpressionValue(x01, "inflate(...)");
            this.t = x01;
            if(x01 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                x01 = null;
            }
            j j0 = this.B;
            o o0 = new o(x01, j0);
            this.w = o0;
            o0.setViewModel(this.m());
            this.m().loadBoardList();
            X0 x02 = this.t;
            if(x02 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                x02 = null;
            }
            E9.o o1 = new E9.o(x02, j0);
            this.x = o1;
            this.y = new E9.l(o1, new g(this.s), this.m().getGrpCode());
            E9.o o2 = this.x;
            if(o2 == null) {
                A.throwUninitializedPropertyAccessException("searchView");
                o2 = null;
            }
            E9.l l0 = this.y;
            if(l0 == null) {
                A.throwUninitializedPropertyAccessException("searchPresenter");
                l0 = null;
            }
            o2.setPresenter(l0);
            E9.o o3 = this.x;
            if(o3 == null) {
                A.throwUninitializedPropertyAccessException("searchView");
                o3 = null;
            }
            o3.setSelectedHeadCont(this.m().getSelectedHeadCont(), this.m().getSelectedSortOption());
            X0 x03 = this.t;
            if(x03 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                x03 = null;
            }
            i i0 = new i(x03, j0);
            this.u = i0;
            this.v = new f(i0, new SearchContentsHistoryInteractorImpl(this.getDataStore()));
            i i1 = this.u;
            if(i1 == null) {
                A.throwUninitializedPropertyAccessException("historyView");
                i1 = null;
            }
            f f0 = this.v;
            if(f0 == null) {
                A.throwUninitializedPropertyAccessException("historyPresenter");
                f0 = null;
            }
            i1.setPresenter(f0);
            f f1 = this.v;
            if(f1 == null) {
                A.throwUninitializedPropertyAccessException("historyPresenter");
                f1 = null;
            }
            f1.init();
            x03.getRoot().post(new m(this, 10));
        }
        FlowKt.launchWithLifecycle$default(this.m().getUiState(), this, null, new SearchContentsFragment.observeViewModel.1(this, null), 2, null);
        FlowKt.launchWithLifecycle$default(this.m().getUiEvent(), this, null, new SearchContentsFragment.observeViewModel.2(this, null), 2, null);
        X0 x04 = this.t;
        if(x04 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            x00 = x04;
        }
        View view0 = x00.getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onPause() {
        super.onPause();
        o o0 = this.w;
        o o1 = null;
        if(o0 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
            o0 = null;
        }
        o0.clearViewOnBackPressed();
        o o2 = this.w;
        if(o2 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
        }
        else {
            o1 = o2;
        }
        o1.hideKeyboard();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onResume() {
        super.onResume();
        if(this.isFirstOnResume()) {
            this.g = false;
            Map map0 = new net.daum.android.cafe.external.tiara.c(this.m().getGrpCode(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0x7FFFFFE, null).toMap();
            t.pageViewWithQuery$default(Section.cafe, Page.cafe_search, map0, null, 8, null);
        }
    }

    public final void setDataStore(b b0) {
        A.checkNotNullParameter(b0, "<set-?>");
        this.dataStore = b0;
    }
}

