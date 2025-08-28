package net.daum.android.cafe.v5.presentation.screen.otable.search;

import H9.a;
import Ib.H0;
import U7.p;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.fragment.app.Y;
import androidx.navigation.NavController;
import androidx.navigation.fragment.g;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.reflect.z;
import net.daum.android.cafe.Z0;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.n;
import net.daum.android.cafe.util.i;
import net.daum.android.cafe.util.k;
import net.daum.android.cafe.util.x0;
import net.daum.android.cafe.v5.presentation.base.O;
import net.daum.android.cafe.widget.cafelayout.navigationbar.NavigationBarTemplate;

@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000E\n\u0002\b\u0004\n\u0002\u0010\u000B\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00A2\u0006\u0004\b\u0002\u0010\u0003J$\u0010\u001F\u001A\u00020 2\u0006\u0010!\u001A\u00020\"2\b\u0010#\u001A\u0004\u0018\u00010$2\b\u0010%\u001A\u0004\u0018\u00010&H\u0016J\u001A\u0010\'\u001A\u00020(2\u0006\u0010)\u001A\u00020 2\b\u0010%\u001A\u0004\u0018\u00010&H\u0016J\u0006\u0010*\u001A\u00020(J\b\u0010+\u001A\u00020(H\u0002J\u0010\u0010,\u001A\u00020(2\u0006\u0010-\u001A\u00020.H\u0002J\b\u0010/\u001A\u00020(H\u0002J\u0006\u00100\u001A\u00020(J\u0010\u00101\u001A\u00020(2\u0006\u00102\u001A\u000203H\u0002J\b\u00104\u001A\u00020(H\u0002J\u0010\u00105\u001A\u00020(2\u0006\u00106\u001A\u000203H\u0002J\u000E\u00107\u001A\u00020(2\u0006\u00108\u001A\u00020.J\u0014\u00109\u001A\u00020(2\f\u0010:\u001A\b\u0012\u0004\u0012\u00020<0;J\b\u0010=\u001A\u00020(H\u0002J\b\u0010>\u001A\u00020(H\u0002J\u0010\u0010?\u001A\u00020(2\u0006\u00106\u001A\u000203H\u0002J\u0006\u0010@\u001A\u00020(R\u001B\u0010\u0004\u001A\u00020\u00058BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\b\u0010\t\u001A\u0004\b\u0006\u0010\u0007R\u0014\u0010\n\u001A\u00020\u000BX\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\f\u0010\rR+\u0010\u0010\u001A\u00020\u000F2\u0006\u0010\u000E\u001A\u00020\u000F8B@BX\u0082\u008E\u0002\u00A2\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001A\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R\u001E\u0010\u0017\u001A\u00020\u00188\u0006@\u0006X\u0087.\u00A2\u0006\u000E\n\u0000\u001A\u0004\b\u0019\u0010\u001A\"\u0004\b\u001B\u0010\u001CR\u000E\u0010\u001D\u001A\u00020\u001EX\u0082.\u00A2\u0006\u0002\n\u0000\u00A8\u0006A"}, d2 = {"Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchFragment;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseFragment;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchViewModel;", "getViewModel", "()Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "tiaraSection", "Lnet/daum/android/cafe/external/tiara/TiaraSection;", "getTiaraSection", "()Lnet/daum/android/cafe/external/tiara/TiaraSection;", "<set-?>", "Lnet/daum/android/cafe/databinding/FragmentOtableSearchBinding;", "binding", "getBinding", "()Lnet/daum/android/cafe/databinding/FragmentOtableSearchBinding;", "setBinding", "(Lnet/daum/android/cafe/databinding/FragmentOtableSearchBinding;)V", "binding$delegate", "Lnet/daum/android/cafe/util/AutoClearedValue;", "inputManager", "Landroid/view/inputmethod/InputMethodManager;", "getInputManager", "()Landroid/view/inputmethod/InputMethodManager;", "setInputManager", "(Landroid/view/inputmethod/InputMethodManager;)V", "adapter", "Lnet/daum/android/cafe/activity/cafe/search/suggest/adapter/SearchHistoryListAdapter;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "onViewCreated", "", "view", "initView", "initFragmentResultListener", "requestSearch", "keyword", "", "showKeyboard", "hideKeyboard", "initHistoryView", "useSearchHistory", "", "showSearchHistoryOff", "displayHistoryLayout", "display", "removeHistoryItem", "query", "setHistories", "searchHistories", "", "Lnet/daum/android/cafe/model/SearchHistory;", "showEmptySearchHistory", "showRecentHistoryLayout", "displayHistoryResetButton", "observeViewModel", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class OtableSearchFragment extends b {
    public static final int $stable;
    public InputMethodManager inputManager;
    public final OtableSearchFragment.special..inlined.cafeViewModels.default.1 q;
    public final n r;
    public final i s;
    public a t;
    public static final z[] u;

    static {
        OtableSearchFragment.u = new z[]{com.google.common.base.z.t(OtableSearchFragment.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/v5/presentation/screen/otable/search/OtableSearchViewModel;", 0), androidx.compose.ui.contentcapture.a.z(OtableSearchFragment.class, "binding", "getBinding()Lnet/daum/android/cafe/databinding/FragmentOtableSearchBinding;", 0)};
        OtableSearchFragment.$stable = 8;
    }

    public OtableSearchFragment() {
        super();
        O o0 = new O(this);
        this.q = new OtableSearchFragment.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), this, o0, null, null, null);
        this.r = new n(Section.table, Page.table_search, null, true, false, 20, null);
        this.s = k.autoCleared(this);
    }

    public static final H0 access$getBinding(OtableSearchFragment otableSearchFragment0) {
        return otableSearchFragment0.m();
    }

    public static final OtableSearchViewModel access$getViewModel(OtableSearchFragment otableSearchFragment0) {
        return otableSearchFragment0.n();
    }

    public static final void access$initHistoryView(OtableSearchFragment otableSearchFragment0, boolean z) {
        otableSearchFragment0.m().cbSearchHistorySetting.setChecked(z);
        H0 h00 = otableSearchFragment0.m();
        x x0 = new x(otableSearchFragment0, 0);
        h00.cbSearchHistorySetting.setListener(x0);
        if(!z) {
            otableSearchFragment0.q();
        }
    }

    public static final void access$requestSearch(OtableSearchFragment otableSearchFragment0, String s) {
        otableSearchFragment0.getClass();
        if(s.length() > 0) {
            otableSearchFragment0.hideKeyboard();
            otableSearchFragment0.n().requestSearch(s);
            return;
        }
        x0.showToast(otableSearchFragment0.getContext(), Z0.SearchContent_toast_empty_search_query);
    }

    public final InputMethodManager getInputManager() {
        InputMethodManager inputMethodManager0 = this.inputManager;
        if(inputMethodManager0 != null) {
            return inputMethodManager0;
        }
        A.throwUninitializedPropertyAccessException("inputManager");
        return null;
    }

    public final void hideKeyboard() {
        this.getInputManager().hideSoftInputFromWindow(this.m().viewSearchBar.getEditText().getWindowToken(), 0);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public final n i() {
        return this.r;
    }

    public final void initView() {
        this.m().navigationBar.setTemplate(NavigationBarTemplate.CAFE_SEARCH_CONTENTS);
        H0 h00 = this.m();
        net.daum.android.cafe.v5.presentation.screen.otable.search.z z0 = new net.daum.android.cafe.v5.presentation.screen.otable.search.z(this, 0);
        h00.navigationBar.setMenuClickListener(z0);
        this.t = new a(new C(this));
        RecyclerView recyclerView0 = this.m().rvSearchHistory;
        a a0 = this.t;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            a0 = null;
        }
        recyclerView0.setAdapter(a0);
        H0 h01 = this.m();
        net.daum.android.cafe.v5.presentation.screen.otable.search.A a1 = new net.daum.android.cafe.v5.presentation.screen.otable.search.A(this, 0);
        h01.viewSearchBar.onClearText(a1);
        H0 h02 = this.m();
        x x0 = new x(this, 1);
        h02.viewSearchBar.onSearch(x0);
        H0 h03 = this.m();
        A.checkNotNullExpressionValue(h03.tvSearchHistoryReset, "tvSearchHistoryReset");
        net.daum.android.cafe.v5.presentation.screen.otable.search.A a2 = new net.daum.android.cafe.v5.presentation.screen.otable.search.A(this, 1);
        ViewKt.onClick$default(h03.tvSearchHistoryReset, 0L, 0, false, false, false, a2, 0x1F, null);
    }

    public final H0 m() {
        return (H0)this.s.getValue(this, OtableSearchFragment.u[1]);
    }

    public final OtableSearchViewModel n() {
        return (OtableSearchViewModel)this.q.getValue(this, OtableSearchFragment.u[0]);
    }

    public final void o() {
        this.m().tvSearchHistoryDesc.setText(Z0.SearchContent_text_empty_recent_history);
        ViewKt.setVisible(this.m().llSearchHistoryDesc);
        ViewKt.setGone(this.m().rvSearchHistory);
        ViewKt.setGone(this.m().tvSearchHistoryReset);
    }

    public final void observeViewModel() {
        FlowKt.launchWithLifecycle$default(this.n().getInitHistoryViewEvent(), this, null, new p(null) {
            boolean Z$0;
            int label;

            {
                OtableSearchFragment.this = otableSearchFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment.observeViewModel.1(OtableSearchFragment.this, d0);
                d1.Z$0 = ((Boolean)object0).booleanValue();
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Boolean)object0).booleanValue(), ((d)object1));
            }

            public final Object invoke(boolean z, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment.observeViewModel.1)this.create(Boolean.valueOf(z), d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                boolean z = this.Z$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                OtableSearchFragment.access$initHistoryView(OtableSearchFragment.this, z);
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getSearchHistoriesDataFlow(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OtableSearchFragment.this = otableSearchFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment.observeViewModel.2(OtableSearchFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((List)object0), ((d)object1));
            }

            public final Object invoke(List list0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment.observeViewModel.2)this.create(list0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                List list0 = (List)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                OtableSearchFragment.this.setHistories(list0);
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getRemovedHistoryItemEvent(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OtableSearchFragment.this = otableSearchFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment.observeViewModel.3(OtableSearchFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((d)object1));
            }

            public final Object invoke(String s, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment.observeViewModel.3)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                OtableSearchFragment.this.removeHistoryItem(s);
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getShowSearchHistoryOffEvent(), this, null, new p(null) {
            int label;

            {
                OtableSearchFragment.this = otableSearchFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment.observeViewModel.4(OtableSearchFragment.this, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((L)object0), ((d)object1));
            }

            public final Object invoke(L l0, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment.observeViewModel.4)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                OtableSearchFragment.this.q();
                return L.INSTANCE;
            }
        }, 2, null);
        FlowKt.launchWithLifecycle$default(this.n().getGoToSearchResultEvent(), this, null, new p(null) {
            Object L$0;
            int label;

            {
                OtableSearchFragment.this = otableSearchFragment0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment.observeViewModel.5(OtableSearchFragment.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((String)object0), ((d)object1));
            }

            public final Object invoke(String s, d d0) {
                return ((net.daum.android.cafe.v5.presentation.screen.otable.search.OtableSearchFragment.observeViewModel.5)this.create(s, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                String s = (String)this.L$0;
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                NavController navController0 = g.findNavController(OtableSearchFragment.this);
                OtableSearchResultFragment.Companion.navigateToSearchResult(navController0, s);
                return L.INSTANCE;
            }
        }, 2, null);
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public View onCreateView(LayoutInflater layoutInflater0, ViewGroup viewGroup0, Bundle bundle0) {
        A.checkNotNullParameter(layoutInflater0, "inflater");
        super.onCreateView(layoutInflater0, viewGroup0, bundle0);
        H0 h00 = H0.inflate(layoutInflater0, viewGroup0, false);
        A.checkNotNullExpressionValue(h00, "inflate(...)");
        this.s.setValue(this, OtableSearchFragment.u[1], h00);
        this.initView();
        this.observeViewModel();
        Y.setFragmentResultListener(this, "EXTRA_RESULT_CHANGED_KEYWORD", new w(this));
        View view0 = this.m().getRoot();
        A.checkNotNullExpressionValue(view0, "getRoot(...)");
        return view0;
    }

    @Override  // net.daum.android.cafe.activity.CafeBaseFragment
    public void onViewCreated(View view0, Bundle bundle0) {
        A.checkNotNullParameter(view0, "view");
        super.onViewCreated(view0, bundle0);
        this.n().fetchHistories();
        this.p();
    }

    public final void p() {
        H0 h00 = this.m();
        y y0 = new y(h00, this);
        h00.viewSearchBar.postDelayed(y0, 100L);
    }

    public final void q() {
        this.m().tvSearchHistoryDesc.setText(Z0.SearchContent_text_not_use_recent_history);
        ViewKt.setVisible(this.m().llSearchHistoryDesc);
        ViewKt.setGone(this.m().rvSearchHistory);
    }

    public final void removeHistoryItem(String s) {
        A.checkNotNullParameter(s, "query");
        a a0 = this.t;
        a a1 = null;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            a0 = null;
        }
        a0.removeItem(s);
        a a2 = this.t;
        if(a2 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
        }
        else {
            a1 = a2;
        }
        if(a1.getItemCount() == 0) {
            this.o();
            ViewKt.setVisibleOrGone(this.m().tvSearchHistoryReset, false);
            return;
        }
        ViewKt.setVisible(this.m().rvSearchHistory);
        ViewKt.setGone(this.m().llSearchHistoryDesc);
    }

    public final void setHistories(List list0) {
        A.checkNotNullParameter(list0, "searchHistories");
        if(list0.isEmpty()) {
            this.o();
            ViewKt.setVisibleOrGone(this.m().tvSearchHistoryReset, false);
            return;
        }
        ViewKt.setVisible(this.m().rvSearchHistory);
        ViewKt.setGone(this.m().llSearchHistoryDesc);
        ViewKt.setVisibleOrGone(this.m().tvSearchHistoryReset, true);
        a a0 = this.t;
        if(a0 == null) {
            A.throwUninitializedPropertyAccessException("adapter");
            a0 = null;
        }
        a0.updateData(list0);
    }

    public final void setInputManager(InputMethodManager inputMethodManager0) {
        A.checkNotNullParameter(inputMethodManager0, "<set-?>");
        this.inputManager = inputMethodManager0;
    }
}

