package net.daum.android.cafe.activity.search.main;

import Ib.Z0;
import U7.p;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View.OnClickListener;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.contentcapture.a;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.fragment.app.J;
import androidx.fragment.app.O;
import androidx.lifecycle.J0;
import androidx.lifecycle.O0;
import androidx.lifecycle.P0;
import androidx.lifecycle.r;
import java.net.UnknownHostException;
import kotlin.L;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.Lambda;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.z;
import l9.f;
import net.daum.android.cafe.S0;
import net.daum.android.cafe.activity.cafe.home.tabs.recent.o;
import net.daum.android.cafe.activity.homemain.HomeMainTooltip;
import net.daum.android.cafe.activity.search.SearchActivity;
import net.daum.android.cafe.exception.NestedCafeException;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.v5.domain.model.SearchMainModel;
import net.daum.android.cafe.v5.presentation.model.home.HomeTrendKeywordItem;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0007\u0018\u0000 42\u00020\u0001:\u00014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u001B\u001A\u00020\u001C2\u0006\u0010\u001D\u001A\u00020\u001E2\b\u0010\u001F\u001A\u0004\u0018\u00010 2\b\u0010!\u001A\u0004\u0018\u00010\"H\u0016J\u001A\u0010#\u001A\u00020$2\u0006\u0010%\u001A\u00020\u001C2\b\u0010!\u001A\u0004\u0018\u00010\"H\u0016J\u0006\u0010(\u001A\u00020$J\b\u0010)\u001A\u00020$H\u0016J\u0010\u0010*\u001A\u00020$2\u0006\u0010+\u001A\u00020,H\u0002J(\u0010-\u001A\u00020$2\u0006\u0010.\u001A\u00020/2\u0006\u00100\u001A\u00020/2\u0006\u00101\u001A\u00020/2\u0006\u00102\u001A\u00020\'H\u0002J\b\u00103\u001A\u00020$H\u0002R\u0010\u0010\u0004\u001A\u0004\u0018\u00010\u0005X\u0082\u000E¢\u0006\u0002\n\u0000R+\u0010\b\u001A\u00020\u00072\u0006\u0010\u0006\u001A\u00020\u00078B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000E\u001A\u0004\b\t\u0010\n\"\u0004\b\u000B\u0010\fR\u001B\u0010\u000F\u001A\u00020\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001A\u0004\b\u0011\u0010\u0012R\u001E\u0010\u0015\u001A\u00020\u00168\u0006@\u0006X\u0087.¢\u0006\u000E\n\u0000\u001A\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001AR\u000E\u0010&\u001A\u00020\'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u00065"}, d2 = {"Lnet/daum/android/cafe/activity/search/main/SearchMainFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "searchSubscription", "Lio/reactivex/disposables/Disposable;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentSearchMainBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentSearchMainBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentSearchMainBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "viewModel", "Lnet/daum/android/cafe/activity/search/main/SearchMainViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/search/main/SearchMainViewModel;", "viewModel$delegate", "Lkotlin/Lazy;", "tooltip", "Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;", "getTooltip", "()Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;", "setTooltip", "(Lnet/daum/android/cafe/activity/homemain/HomeMainTooltip;)V", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "retryListener", "Landroid/view/View$OnClickListener;", "observeViewModel", "onDestroyView", "renderContents", "result", "Lnet/daum/android/cafe/v5/domain/model/SearchMainModel;", "showErrorLayout", "drawableRes", "", "stringRes", "buttonStringRes", "onClickListener", "hideErrorLayout", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchMainFragment extends b {
    public static final int $stable;
    public static final c Companion;
    public final i q;
    public final l r;
    public final f s;
    public static final z[] t;
    public HomeMainTooltip tooltip;
    public static String u;

    static {
        SearchMainFragment.t = new z[]{a.z(SearchMainFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentSearchMainBinding;", 0)};
        SearchMainFragment.Companion = new c(null);
        SearchMainFragment.$stable = 8;
        SearchMainFragment.u = "SearchMainFragment";
    }

    public SearchMainFragment() {
        super();
        this.q = k.autoCleared(this);
        net.daum.android.cafe.activity.search.main.SearchMainFragment.special..inlined.viewModels.default.2 searchMainFragment$special$$inlined$viewModels$default$20 = new U7.a() {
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
        l l0 = n.lazy(LazyThreadSafetyMode.NONE, searchMainFragment$special$$inlined$viewModels$default$20);
        this.r = FragmentViewModelLazyKt.createViewModelLazy(this, G.getOrCreateKotlinClass(SearchMainViewModel.class), new U7.a() {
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
        this.s = new f(this, 23);

        @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001A\u00020\u0001\"\n\b\u0000\u0010\u0002\u0018\u0001*\u00020\u0003H\n¢\u0006\u0002\b\u0004¨\u0006\u0005"}, d2 = {"<anonymous>", "Landroidx/fragment/app/Fragment;", "VM", "Landroidx/lifecycle/ViewModel;", "invoke", "androidx/fragment/app/FragmentViewModelLazyKt$viewModels$5"}, k = 3, mv = {2, 2, 0}, xi = 0x30)
        public final class net.daum.android.cafe.activity.search.main.SearchMainFragment.special..inlined.viewModels.default.1 extends Lambda implements U7.a {
            final J $this_viewModels;

            public net.daum.android.cafe.activity.search.main.SearchMainFragment.special..inlined.viewModels.default.1(J j0) {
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

    public static final void access$renderContents(SearchMainFragment searchMainFragment0, SearchMainModel searchMainModel0) {
        searchMainFragment0.getClass();
        boolean z = searchMainModel0.getTrendKeyword().getSearchTerms().isEmpty();
        ViewKt.setVisibleOrGone(searchMainFragment0.m().searchTrendLayout, !z);
        Z0 z00 = searchMainFragment0.m();
        HomeTrendKeywordItem homeTrendKeywordItem0 = HomeTrendKeywordItem.Companion.from(searchMainModel0.getTrendKeyword());
        z00.searchTrendLayout.setData(homeTrendKeywordItem0);
        Z0 z01 = searchMainFragment0.m();
        o o0 = new o(searchMainFragment0, 18);
        z01.searchTrendLayout.setListener(o0);
    }

    public static final void access$showErrorLayout(SearchMainFragment searchMainFragment0, int v, int v1, int v2, View.OnClickListener view$OnClickListener0) {
        ViewKt.setVisible(searchMainFragment0.m().searchMainErrorLayout);
        ViewKt.setGone(searchMainFragment0.m().searchMainContent);
        searchMainFragment0.m().searchMainErrorIcon.setImageResource(v);
        searchMainFragment0.m().searchMainErrorText.setText(v1);
        ViewKt.setVisible(searchMainFragment0.m().searchMainErrorButton);
        searchMainFragment0.m().searchMainErrorButton.setText(v2);
        searchMainFragment0.m().searchMainErrorButton.setOnClickListener(view$OnClickListener0);
    }

    public final HomeMainTooltip getTooltip() {
        HomeMainTooltip homeMainTooltip0 = this.tooltip;
        if(homeMainTooltip0 != null) {
            return homeMainTooltip0;
        }
        A.throwUninitializedPropertyAccessException("tooltip");
        return null;
    }

    public final Z0 m() {
        return (Z0)this.q.getValue(this, SearchMainFragment.t[0]);
    }

    public final void observeViewModel() {
        FlowKt.launchWithLifecycle$default(((SearchMainViewModel)this.r.getValue()).getRecommendResultFlow(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                SearchMainFragment.this = searchMainFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.activity.search.main.SearchMainFragment.observeViewModel.1(SearchMainFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((SearchMainModel)object0), ((d)object1));
            }

            public final Object invoke(SearchMainModel searchMainModel0, d d0) {
                return ((net.daum.android.cafe.activity.search.main.SearchMainFragment.observeViewModel.1)this.create(searchMainModel0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                SearchMainModel searchMainModel0 = (SearchMainModel)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(searchMainModel0 == null) {
                    return L.INSTANCE;
                }
                if(searchMainModel0.isTrendKeywordEmpty()) {
                    ViewKt.setGone(SearchMainFragment.this.m().searchMainContent);
                    O o0 = SearchMainFragment.this.requireActivity();
                    SearchActivity searchActivity0 = o0 instanceof SearchActivity ? ((SearchActivity)o0) : null;
                    if(searchActivity0 != null) {
                        searchActivity0.requestFocusSearchEdit();
                        return L.INSTANCE;
                    }
                }
                else {
                    SearchMainFragment.access$renderContents(SearchMainFragment.this, searchMainModel0);
                }
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(((SearchMainViewModel)this.r.getValue()).getShowErrorLayoutEvent(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                SearchMainFragment.this = searchMainFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.activity.search.main.SearchMainFragment.observeViewModel.2(SearchMainFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Throwable)object0), ((d)object1));
            }

            public final Object invoke(Throwable throwable0, d d0) {
                return ((net.daum.android.cafe.activity.search.main.SearchMainFragment.observeViewModel.2)this.create(throwable0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Throwable throwable0 = (Throwable)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                kotlin.r.throwOnFailure(object0);
                if(throwable0 instanceof UnknownHostException) {
                    SearchMainFragment.access$showErrorLayout(SearchMainFragment.this, S0.ico_56_exception, net.daum.android.cafe.Z0.ErrorLayout_description_bad_network, net.daum.android.cafe.Z0.error_button_bad_network, SearchMainFragment.this.s);
                    return L.INSTANCE;
                }
                if(throwable0 instanceof NestedCafeException) {
                    if(A.areEqual("API_RESULT_CONTENT_TYPE_EXCEPTION", ((NestedCafeException)throwable0).getExceptionCode().toString())) {
                        SearchMainFragment.access$showErrorLayout(SearchMainFragment.this, S0.ico_56_exception, net.daum.android.cafe.Z0.ErrorLayout_description_bad_network, net.daum.android.cafe.Z0.error_button_bad_network, SearchMainFragment.this.s);
                        return L.INSTANCE;
                    }
                    SearchMainFragment.access$showErrorLayout(SearchMainFragment.this, S0.ico_56_exception, net.daum.android.cafe.Z0.ErrorLayout_description_common_exception_dao, net.daum.android.cafe.Z0.error_button_bad_network, SearchMainFragment.this.s);
                }
                return L.INSTANCE;
            }
        }, 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        Z0 z00 = Z0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(z00, "inflate(...)");
        this.q.setValue(this, SearchMainFragment.t[0], z00);
        View view0 = this.m().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onDestroyView() {
        super.onDestroyView();
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.observeViewModel();
        ((SearchMainViewModel)this.r.getValue()).loadData();
        this.getTooltip().enteredSearchMain();
    }

    public final void setTooltip(HomeMainTooltip homeMainTooltip0) {
        A.checkNotNullParameter(homeMainTooltip0, "<set-?>");
        this.tooltip = homeMainTooltip0;
    }
}

