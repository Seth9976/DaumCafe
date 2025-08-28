package net.daum.android.cafe.v5.presentation.screen.otable.search;

import Ib.I0;
import U7.p;
import Yb.g;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.activity.result.f;
import androidx.compose.ui.contentcapture.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.reflect.z;
import kotlin.t;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.P;
import net.daum.android.cafe.extension.d0;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.util.s;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u0000 )2\u00020\u0001:\u0001)B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u0017\u001A\u00020\u00182\u0006\u0010\u0019\u001A\u00020\u001A2\b\u0010\u001B\u001A\u0004\u0018\u00010\u001C2\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EH\u0016J\u001A\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\u00182\b\u0010\u001D\u001A\u0004\u0018\u00010\u001EH\u0016J\b\u0010\"\u001A\u00020 H\u0002J\u0006\u0010#\u001A\u00020 J\b\u0010$\u001A\u00020 H\u0002J\u0006\u0010%\u001A\u00020 R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0094\u0004¢\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR+\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u000F8B@BX\u0082\u008E\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u0014\u0010&\u001A\b\u0012\u0004\u0012\u00020(0\'X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006*"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchResultFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchResultViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchResultViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOtableSearchResultBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOtableSearchResultBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOtableSearchResultBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initNavigationView", "initView", "refreshCurrentTab", "observeViewModel", "realNameCheckResultLauncher", "Landroidx/activity/result/ActivityResultLauncher;", "Landroid/content/Intent;", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableSearchResultFragment extends d {
    public static final int $stable = 0;
    public static final U Companion = null;
    public static final String EXTRA_KEY_KEYWORD = "EXTRA_KEY_KEYWORD";
    public static final String EXTRA_RESULT_CHANGED_KEYWORD = "EXTRA_RESULT_CHANGED_KEYWORD";
    public static final String EXTRA_SEARCH_KEYWORD = "EXTRA_SEARCH_KEYWORD";
    public final OtableSearchResultFragment.special..inlined.cafeViewModels.default.1 q;
    public final n r;
    public final i s;
    public final f t;
    public static final z[] u;

    static {
        OtableSearchResultFragment.u = new z[]{com.google.common.base.z.t(OtableSearchResultFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchResultViewModel;", 0), a.z(OtableSearchResultFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOtableSearchResultBinding;", 0)};
        OtableSearchResultFragment.Companion = new U(null);
        OtableSearchResultFragment.$stable = 8;
    }

    public OtableSearchResultFragment() {
        super();
        O o0 = new O(this);
        this.q = new OtableSearchResultFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.r = new n(Section.table, Page.table_search, null, false, false, 28, null);
        this.s = k.autoCleared(this);
        c0 c00 = new c0(this, 3);
        this.t = net.daum.android.cafe.activity.webbrowser.a.createResultLauncher$default(net.daum.android.cafe.activity.webbrowser.a.INSTANCE, this, c00, null, 4, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.r;
    }

    public final void initView() {
        I0 i00 = this.m();
        net.daum.android.cafe.v5.presentation.screen.otable.search.z z0 = new net.daum.android.cafe.v5.presentation.screen.otable.search.z(this, 1);
        i00.naviBar.setMenuClickListener(z0);
        I0 i01 = this.m();
        W w0 = new W(this, 2);
        i01.viewSearchBar.onSearch(w0);
        s s0 = new s(this, h0.listOf(new Class[]{OtableSearchPostsResultFragment.class, OtableSearchCommentsResultFragment.class}), new Pair[]{t.to("EXTRA_SEARCH_KEYWORD", this.n().getKeyword())});
        this.m().vpSearchResult.setAdapter(s0);
        I0 i02 = this.m();
        A.checkNotNullExpressionValue(i02.vpSearchResult, "vpSearchResult");
        P.enforceSingleScrollDirection(d0.getRecyclerView(i02.vpSearchResult));
        I0 i03 = this.m();
        I0 i04 = this.m();
        T t0 = new T();  // 初始化器: Ljava/lang/Object;-><init>()V
        new u5.s(i03.tlSearchResult, i04.vpSearchResult, t0).attach();
        I0 i05 = this.m();
        V v0 = new V(this);
        i05.tlSearchResult.addOnTabSelectedListener(v0);
    }

    public final I0 m() {
        return (I0)this.s.getValue(this, OtableSearchResultFragment.u[1]);
    }

    public final OtableSearchResultViewModel n() {
        return (OtableSearchResultViewModel)this.q.getValue(this, OtableSearchResultFragment.u[0]);
    }

    public final void o() {
        if(this.m().vpSearchResult.getCurrentItem() == 0) {
            this.n().requestPostSearch();
            return;
        }
        this.n().requestCommentSearch();
    }

    public final void observeViewModel() {
        FlowKt.launchWithLifecycle$default(this.n().getRequestVerificationEvent(), this, null, new p(null) {
            int label;

            {
                OtableSearchResultFragment.this = otableSearchResultFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchResultFragment.observeViewModel.1(OtableSearchResultFragment.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(L l0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchResultFragment.observeViewModel.1)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                f f0 = OtableSearchResultFragment.this.t;
                Context context0 = OtableSearchResultFragment.this.requireContext();
                A.checkNotNullExpressionValue(context0, "requireContext(...)");
                f0.launch(net.daum.android.cafe.activity.webbrowser.a.newIntent(context0));
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getRequestLoginEvent(), this, null, new p(null) {
            int label;

            {
                OtableSearchResultFragment.this = otableSearchResultFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchResultFragment.observeViewModel.2(OtableSearchResultFragment.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((L)object0), ((kotlin.coroutines.d)object1));
            }

            public final Object invoke(L l0, kotlin.coroutines.d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchResultFragment.observeViewModel.2)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                androidx.fragment.app.O o0 = OtableSearchResultFragment.this.getActivity();
                W w0 = new W(OtableSearchResultFragment.this, 0);
                LoginFacade.startLogin$default(LoginFacade.INSTANCE, o0, w0, null, 4, null);
                return L.INSTANCE;
            }

            private static final L invokeSuspend$lambda$0(OtableSearchResultFragment otableSearchResultFragment0, g g0) {
                otableSearchResultFragment0.o();
                return L.INSTANCE;
            }
        }, 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        I0 i00 = I0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(i00, "inflate(...)");
        this.s.setValue(this, OtableSearchResultFragment.u[1], i00);
        this.m().naviBar.setTemplate(NavigationBarTemplate.CAFE_SEARCH_CONTENTS);
        this.initView();
        this.observeViewModel();
        View view0 = this.m().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        I0 i00 = this.m();
        String s = this.n().getKeyword();
        i00.viewSearchBar.setKeyword(s);
        I0 i01 = this.m();
        W w0 = new W(this, 1);
        i01.viewSearchBar.setOnChangedKeyword(w0);
    }
}

