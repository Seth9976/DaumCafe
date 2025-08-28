package net.daum.android.cafe.activity.search;

import Ib.w;
import Ra.c;
import Ra.d;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.activity.G;
import androidx.fragment.app.J;
import androidx.fragment.app.Q0;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.reflect.z;
import l9.f;
import net.daum.android.cafe.RequestCode;
import net.daum.android.cafe.T0;
import net.daum.android.cafe.activity.cafe.CafeActivity;
import net.daum.android.cafe.activity.search.event.SearchErrorEvent.ErrorEventType;
import net.daum.android.cafe.activity.search.main.SearchMainFragment;
import net.daum.android.cafe.activity.search.result.SearchResultFragment;
import net.daum.android.cafe.activity.search.result.SearchTargetInitParam;
import net.daum.android.cafe.activity.search.suggest.i;
import net.daum.android.cafe.activity.webbrowser.a;
import net.daum.android.cafe.extension.FlowKt;
import net.daum.android.cafe.extension.U;
import net.daum.android.cafe.extension.ViewKt;
import net.daum.android.cafe.external.tiara.Page;
import net.daum.android.cafe.external.tiara.SearchType;
import net.daum.android.cafe.external.tiara.Section;
import net.daum.android.cafe.external.tiara.t;
import net.daum.android.cafe.login.LoginFacade;
import net.daum.android.cafe.util.setting.SettingManager;

@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000E\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u0000 P2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001PB\u0007\u00A2\u0006\u0004\b\u0004\u0010\u0005J\u0012\u0010\u0014\u001A\u00020\u00152\b\u0010\u0016\u001A\u0004\u0018\u00010\u0017H\u0014J\b\u0010\u0018\u001A\u00020\u0015H\u0002J\b\u0010\u0019\u001A\u00020\u0015H\u0002J\b\u0010\u001C\u001A\u00020\u0015H\u0002J\u0010\u0010\u001D\u001A\u00020\u00152\u0006\u0010\u001E\u001A\u00020\u000FH\u0002J\b\u0010\u001F\u001A\u00020\u0015H\u0002J\b\u0010 \u001A\u00020\u0015H\u0014J\b\u0010!\u001A\u00020\u0015H\u0002J\u0010\u0010\"\u001A\u00020\u00152\u0006\u0010#\u001A\u00020$H\u0002J\b\u0010%\u001A\u00020\u0015H\u0014J\u0010\u0010&\u001A\u00020\u00152\u0006\u0010\'\u001A\u00020(H\u0016J\b\u0010)\u001A\u00020\u0015H\u0002J\u0006\u0010*\u001A\u00020\u0015J\b\u0010+\u001A\u00020\u0015H\u0002J\b\u0010,\u001A\u00020\u0015H\u0002J\"\u0010-\u001A\u00020\u00152\u0006\u0010.\u001A\u00020/2\u0006\u00100\u001A\u00020/2\b\u00101\u001A\u0004\u0018\u000102H\u0014J\u0006\u00103\u001A\u00020\u0015J\u0006\u00104\u001A\u00020\u0015J\u000E\u00105\u001A\u00020\u00152\u0006\u00106\u001A\u00020\u000FJ\u0018\u0010<\u001A\u00020\u00152\u0006\u0010=\u001A\u00020(2\u0006\u0010>\u001A\u00020(H\u0016J$\u0010?\u001A\u00020\u00152\u0006\u0010@\u001A\u00020(2\u0006\u0010A\u001A\u00020B2\n\b\u0002\u0010C\u001A\u0004\u0018\u00010DH\u0007J\u000E\u0010E\u001A\u00020\u00152\u0006\u0010@\u001A\u00020(J\u000E\u0010F\u001A\u00020\u00152\u0006\u0010@\u001A\u00020(J\u0010\u0010G\u001A\u00020\u00152\u0006\u0010H\u001A\u00020\u000FH\u0002J\u0010\u0010I\u001A\u00020\u00152\u0006\u0010J\u001A\u00020\u000FH\u0002J\b\u0010L\u001A\u00020\u000FH\u0002J\b\u0010M\u001A\u00020\u0015H\u0002J\b\u0010N\u001A\u00020\u0015H\u0002J\b\u0010O\u001A\u00020\u0015H\u0002R\u001B\u0010\u0006\u001A\u00020\u00078BX\u0082\u0084\u0002\u00A2\u0006\f\n\u0004\b\n\u0010\u000B\u001A\u0004\b\b\u0010\tR\u000E\u0010\f\u001A\u00020\rX\u0082.\u00A2\u0006\u0002\n\u0000R\u000E\u0010\u000E\u001A\u00020\u000FX\u0082\u000E\u00A2\u0006\u0002\n\u0000R\u0014\u0010\u0010\u001A\u00020\u0011X\u0094\u0004\u00A2\u0006\b\n\u0000\u001A\u0004\b\u0012\u0010\u0013R\u0014\u0010\u001A\u001A\u00020\u000F8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b\u001A\u0010\u001BR\u0011\u00107\u001A\u00020\u000F8F\u00A2\u0006\u0006\u001A\u0004\b7\u0010\u001BR\u0016\u00108\u001A\u0004\u0018\u0001098BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\b:\u0010;R\u0014\u0010K\u001A\u00020\u000F8BX\u0082\u0004\u00A2\u0006\u0006\u001A\u0004\bK\u0010\u001B\u00A8\u0006Q"}, d2 = {"Lnet/daum/android/cafe/activity/search/SearchActivity;", "Lnet/daum/android/cafe/v5/presentation/base/CafeNewBaseAppCompatActivity;", "Lnet/daum/android/cafe/activity/search/event/SuggestKeywordSelectListener;", "Lnet/daum/android/cafe/activity/search/event/SelectCafeListener;", "<init>", "()V", "viewModel", "Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", "getViewModel", "()Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", "viewModel$delegate", "Lkotlin/properties/ReadOnlyProperty;", "binding", "Lnet/daum/android/cafe/databinding/ActivitySearchBinding;", "searchBarFocus", "", "onBackPressedCallback", "Landroidx/activity/OnBackPressedCallback;", "getOnBackPressedCallback", "()Landroidx/activity/OnBackPressedCallback;", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "initView", "initObserve", "isDebugMode", "()Z", "afterSetContentView", "onRecentCheckBoxChanged", "isChecked", "onClickDimmedArea", "onResume", "showClearDialog", "clearRecentKeywords", "dialog", "Landroid/content/DialogInterface;", "onDestroy", "onKeywordSelect", "keyword", "", "requestLogin", "requestFocusSearchEdit", "onLoginComplete", "requestVerification", "onActivityResult", "requestCode", "", "resultCode", "data", "Landroid/content/Intent;", "showRecentKeywordsFragment", "refreshBtnClearRecentQueryVisibility", "setSearchBarFocus", "focus", "isSearchResultFragmentExists", "searchResultFragment", "Lnet/daum/android/cafe/activity/search/result/SearchResultFragment;", "getSearchResultFragment", "()Lnet/daum/android/cafe/activity/search/result/SearchResultFragment;", "onSelectCafe", "grpCode", "grpName", "requestSearch", "query", "searchType", "Lnet/daum/android/cafe/external/tiara/SearchType;", "searchTargetInitParam", "Lnet/daum/android/cafe/activity/search/result/SearchTargetInitParam;", "removeRecentKeywords", "requestSuggestKeyword", "showRecentQueryBar", "visible", "setSearchMainAccessibilityEnabled", "enabled", "isSearchBarFocusing", "ensureSearchMainFragmentOnlyRemaining", "removeSuggestFragment", "removeRecentKeywordsFragment", "removeSearchResultFragment", "Companion", "app_prodRelease"}, k = 1, mv = {2, 2, 0}, xi = 0x30)
public final class SearchActivity extends b implements c, d {
    public static final int $stable = 0;
    public final e A;
    public static final z[] B = null;
    public static final net.daum.android.cafe.activity.search.d Companion = null;
    public static final String SEARCH_QUERY = "SEARCH_QUERY";
    public static final String SEARCH_TARGET = "SEARCH_TARGET";
    public static final String SKIP_CLICK_LOG = "SKIP_CLICK_LOG";
    public final SearchActivity.special..inlined.cafeViewModels.default.1 x;
    public w y;
    public boolean z;

    static {
        SearchActivity.B = new z[]{com.google.common.base.z.t(SearchActivity.class, "viewModel", "getViewModel()Lnet/daum/android/cafe/activity/search/SearchActivityViewModel;", 0)};
        SearchActivity.Companion = new net.daum.android.cafe.activity.search.d(null);
        SearchActivity.$stable = 8;
    }

    public SearchActivity() {
        super();
        net.daum.android.cafe.activity.search.c c0 = new net.daum.android.cafe.activity.search.c(this, 1);
        this.x = new SearchActivity.special..inlined.cafeViewModels.default.1(new Ref.ObjectRef(), null, c0, this, null);
        this.A = new e(this);
    }

    public static final boolean access$isSearchBarFocusing(SearchActivity searchActivity0) {
        List list0 = searchActivity0.getSupportFragmentManager().getFragments();
        A.checkNotNullExpressionValue(list0, "getFragments(...)");
        for(Object object0: list0) {
            if(((J)object0) instanceof i || ((J)object0) instanceof net.daum.android.cafe.activity.search.suggest.e) {
                return true;
            }
            if(false) {
                break;
            }
        }
        return false;
    }

    public static final void access$removeSearchResultFragment(SearchActivity searchActivity0) {
        List list0 = searchActivity0.getSupportFragmentManager().getFragments();
        A.checkNotNullExpressionValue(list0, "getFragments(...)");
        for(Object object0: list0) {
            J j0 = (J)object0;
            if(j0 instanceof SearchResultFragment) {
                searchActivity0.getSupportFragmentManager().beginTransaction().remove(j0).commit();
            }
        }
        if(searchActivity0.h()) {
            searchActivity0.l(true);
        }
    }

    public static final void access$requestLogin(SearchActivity searchActivity0) {
        searchActivity0.getClass();
        net.daum.android.cafe.activity.search.c c0 = new net.daum.android.cafe.activity.search.c(searchActivity0, 3);
        LoginFacade.startLogin$default(LoginFacade.INSTANCE, searchActivity0, c0, null, 4, null);
    }

    public static final void access$requestVerification(SearchActivity searchActivity0) {
        searchActivity0.getClass();
        a.newIntentBuilder(searchActivity0).startForResult(RequestCode.CREATE_ACTIVITY_CHECK_REALNAME.getCode());
    }

    @Override  // net.daum.android.cafe.activity.a
    public final G getOnBackPressedCallback() {
        return this.A;
    }

    public final boolean h() {
        List list0 = this.getSupportFragmentManager().getFragments();
        A.checkNotNullExpressionValue(list0, "getFragments(...)");
        if(list0.size() == 2) {
            for(Object object0: list0) {
                if(((J)object0) instanceof SearchMainFragment) {
                    return object0 != null;
                }
                if(false) {
                    break;
                }
            }
            return false;
        }
        return false;
    }

    public final SearchActivityViewModel i() {
        return (SearchActivityViewModel)this.x.getValue(this, SearchActivity.B[0]);
    }

    public final boolean isSearchResultFragmentExists() {
        J j0 = this.getSupportFragmentManager().findFragmentByTag(SearchResultFragment.Companion.getTAG());
        SearchResultFragment searchResultFragment0 = j0 instanceof SearchResultFragment ? ((SearchResultFragment)j0) : null;
        return searchResultFragment0 != null && searchResultFragment0.isVisible();
    }

    public final void j() {
        List list0 = this.getSupportFragmentManager().getFragments();
        A.checkNotNullExpressionValue(list0, "getFragments(...)");
        for(Object object0: list0) {
            J j0 = (J)object0;
            if(j0 instanceof net.daum.android.cafe.activity.search.suggest.e) {
                this.getSupportFragmentManager().beginTransaction().remove(j0).commit();
            }
        }
        if(this.h()) {
            this.l(true);
        }
    }

    public final void k() {
        List list0 = this.getSupportFragmentManager().getFragments();
        A.checkNotNullExpressionValue(list0, "getFragments(...)");
        for(Object object0: list0) {
            J j0 = (J)object0;
            if(j0 instanceof i) {
                this.getSupportFragmentManager().beginTransaction().remove(j0).commit();
            }
        }
        if(this.h()) {
            this.l(true);
        }
    }

    public final void l(boolean z) {
        View view0 = this.findViewById(T0.search_main);
        if(z) {
            if(view0 != null) {
                view0.setImportantForAccessibility(1);
            }
        }
        else if(view0 != null) {
            view0.setImportantForAccessibility(4);
        }
    }

    public final void m(boolean z) {
        w w0 = this.y;
        if(w0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w0 = null;
        }
        w0.rlRecentQueryBar.setVisibility((z ? 0 : 8));
    }

    public static final Intent newIntent(Context context0) {
        return SearchActivity.Companion.newIntent(context0);
    }

    @Override  // net.daum.android.cafe.activity.a
    public final void onActivityResult(int v, int v1, Intent intent0) {
        if(v1 == -1 && v == RequestCode.CREATE_ACTIVITY_CHECK_REALNAME.getCode()) {
            this.i().setErrorEvent(Ra.b.Companion.getInstance(SearchErrorEvent.ErrorEventType.DismisssVerifiaction));
        }
        super.onActivityResult(v, v1, intent0);
    }

    @Override  // net.daum.android.cafe.activity.search.b
    public final void onCreate(Bundle bundle0) {
        super.onCreate(bundle0);
        w w0 = w.inflate(this.getLayoutInflater());
        A.checkNotNullExpressionValue(w0, "inflate(...)");
        this.y = w0;
        if(w0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w0 = null;
        }
        this.setContentView(w0.getRoot());
        int v = 0;
        this.z = false;
        boolean z = SettingManager.isSearchRecentKeywordOn();
        w w1 = this.y;
        if(w1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w1 = null;
        }
        w1.cbUseRecentQuery.setChecked(z);
        w w2 = this.y;
        if(w2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w2 = null;
        }
        TextView textView0 = w2.tvBtnClearRecentQuery;
        if(!z) {
            v = 8;
        }
        textView0.setVisibility(v);
        String s = this.i().getCurrentQuery();
        w w3 = this.y;
        if(w3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w3 = null;
        }
        net.daum.android.cafe.activity.search.c c0 = new net.daum.android.cafe.activity.search.c(this, 0);
        w3.cbUseRecentQuery.setListener(c0);
        w w4 = this.y;
        if(w4 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w4 = null;
        }
        A.checkNotNullExpressionValue(w4.tvBtnClearRecentQuery, "tvBtnClearRecentQuery");
        net.daum.android.cafe.activity.cafe.menu.view.a a0 = new net.daum.android.cafe.activity.cafe.menu.view.a(this, 13);
        ViewKt.onClick$default(w4.tvBtnClearRecentQuery, 0L, 0, false, false, false, a0, 0x1F, null);
        w w5 = this.y;
        if(w5 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w5 = null;
        }
        f f0 = new f(this, 22);
        w5.viewDimmedArea.setOnClickListener(f0);
        w w6 = this.y;
        if(w6 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w6 = null;
        }
        w6.viewSearchBar.setKeyword(s);
        w w7 = this.y;
        if(w7 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w7 = null;
        }
        boolean z1 = net.daum.android.cafe.util.setting.a.INSTANCE.isDevOrInhouse();
        w7.viewSearchBar.setSearchGrpCheckBoxVisibility(z1);
        if(s.length() > 0) {
            SearchActivity.requestSearch$default(this, s, SearchType.btn, null, 4, null);
        }
        FlowKt.launchWithLifecycle$default(this.i().getErrorEventFlow(), this, null, new SearchActivity.initObserve.1(this, null), 2, null);
        this.i().getSearchHistoryList().observe(this, new net.daum.android.cafe.activity.search.f(new net.daum.android.cafe.activity.search.c(this, 2)));
    }

    @Override  // net.daum.android.cafe.activity.search.b
    public final void onDestroy() {
        w w0 = this.y;
        if(w0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w0 = null;
        }
        w0.viewSearchBar.hideKeyboard();
        super.onDestroy();
    }

    @Override  // Ra.d
    public void onKeywordSelect(String s) {
        A.checkNotNullParameter(s, "keyword");
        w w0 = null;
        String s1 = U.fromHtml$default(s, null, 1, null).toString();
        w w1 = this.y;
        if(w1 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            w0 = w1;
        }
        w0.viewSearchBar.setKeyword(s1);
        SearchActivity.requestSearch$default(this, s1, SearchType.suggest, null, 4, null);
    }

    @Override  // net.daum.android.cafe.v5.presentation.base.CafeNewBaseAppCompatActivity
    public final void onResume() {
        super.onResume();
        if(this.isFirstOnResume()) {
            t.pageView(Section.top, Page.all_search);
            this.n = false;
        }
    }

    @Override  // Ra.c
    public void onSelectCafe(String s, String s1) {
        A.checkNotNullParameter(s, "grpCode");
        A.checkNotNullParameter(s1, "grpName");
        w w0 = this.y;
        if(w0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w0 = null;
        }
        w0.viewSearchBar.hideKeyboard();
        CafeActivity.Companion.intent(this).grpCode(s).navigationTitle(s1).start();
    }

    public final void refreshBtnClearRecentQueryVisibility() {
        w w0 = null;
        if(this.i().isSearchHistoryListNotEmpty()) {
            w w1 = this.y;
            if(w1 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                w1 = null;
            }
            if(w1.cbUseRecentQuery.getChecked()) {
                w w2 = this.y;
                if(w2 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    w0 = w2;
                }
                w0.tvBtnClearRecentQuery.setVisibility(0);
                return;
            }
        }
        w w3 = this.y;
        if(w3 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            w0 = w3;
        }
        w0.tvBtnClearRecentQuery.setVisibility(8);
    }

    public final void removeRecentKeywords(String s) {
        A.checkNotNullParameter(s, "query");
        this.i().deleteRecentKeyword(s);
        this.showRecentKeywordsFragment();
    }

    public final void requestFocusSearchEdit() {
        w w0 = this.y;
        if(w0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w0 = null;
        }
        w0.viewSearchBar.requestFocusSearchEdit();
    }

    public final void requestSearch(String s, SearchType searchType0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(searchType0, "searchType");
        SearchActivity.requestSearch$default(this, s, searchType0, null, 4, null);
    }

    public final void requestSearch(String s, SearchType searchType0, SearchTargetInitParam searchTargetInitParam0) {
        A.checkNotNullParameter(s, "query");
        A.checkNotNullParameter(searchType0, "searchType");
        this.i().invokeSearchEvent(s);
        w w0 = this.y;
        SearchResultFragment searchResultFragment0 = null;
        if(w0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w0 = null;
        }
        w0.viewSearchBar.hideKeyboard();
        this.m(false);
        if(net.daum.android.cafe.util.setting.a.INSTANCE.isDevOrInhouse()) {
            w w1 = this.y;
            if(w1 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                w1 = null;
            }
            if(w1.viewSearchBar.isCheckedGrpCheckBox()) {
                CafeActivity.Companion.intent(this).grpCode(s).start();
                return;
            }
        }
        w w2 = this.y;
        if(w2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w2 = null;
        }
        w2.viewSearchBar.setKeyword(s);
        this.k();
        this.j();
        if(SettingManager.isSearchRecentKeywordOn()) {
            this.i().addRecentKeyword(s);
        }
        if(!this.i().isSkipClickLogOnce()) {
            t.click(Section.top, Page.all_search, searchType0.getTiaraLayer(), s, searchType0);
        }
        if(!this.isSearchResultFragmentExists()) {
            Q0 q00 = this.getSupportFragmentManager().beginTransaction();
            int v = T0.frame_search_main;
            Bundle bundle0 = androidx.core.os.f.bundleOf(new Pair[]{kotlin.t.to("SEARCH_TARGET", searchTargetInitParam0)});
            String s1 = SearchResultFragment.Companion.getTAG();
            q00.add(v, SearchResultFragment.class, bundle0, s1).commit();
            this.l(false);
            return;
        }
        J j0 = this.getSupportFragmentManager().findFragmentByTag(SearchResultFragment.Companion.getTAG());
        if(j0 instanceof SearchResultFragment) {
            searchResultFragment0 = (SearchResultFragment)j0;
        }
        if(searchResultFragment0 != null) {
            searchResultFragment0.forcePageView();
        }
    }

    public static void requestSearch$default(SearchActivity searchActivity0, String s, SearchType searchType0, SearchTargetInitParam searchTargetInitParam0, int v, Object object0) {
        if((v & 4) != 0) {
            searchTargetInitParam0 = null;
        }
        searchActivity0.requestSearch(s, searchType0, searchTargetInitParam0);
    }

    public final void requestSuggestKeyword(String s) {
        w w0 = null;
        A.checkNotNullParameter(s, "query");
        if(!this.z) {
            return;
        }
        if(net.daum.android.cafe.util.z.isEmpty(s)) {
            this.k();
            w w1 = this.y;
            if(w1 == null) {
                A.throwUninitializedPropertyAccessException("binding");
            }
            else {
                w0 = w1;
            }
            w0.viewDimmedArea.setVisibility(0);
            this.m(true);
            this.showRecentKeywordsFragment();
            return;
        }
        this.m(false);
        w w2 = this.y;
        if(w2 == null) {
            A.throwUninitializedPropertyAccessException("binding");
        }
        else {
            w0 = w2;
        }
        w0.viewDimmedArea.setVisibility(8);
        this.j();
        if(((i)this.getSupportFragmentManager().findFragmentByTag(i.TAG)) == null) {
            this.getSupportFragmentManager().beginTransaction().add(T0.frame_search_main, new i(), i.TAG).commitAllowingStateLoss();
            this.l(false);
        }
        this.i().updateCurrentQuery(s);
    }

    public final void setSearchBarFocus(boolean z) {
        this.z = z;
    }

    public final void showRecentKeywordsFragment() {
        this.k();
        this.m(true);
        if(((net.daum.android.cafe.activity.search.suggest.e)this.getSupportFragmentManager().findFragmentByTag(net.daum.android.cafe.activity.search.suggest.e.TAG)) == null) {
            this.getSupportFragmentManager().beginTransaction().add(T0.frame_search_main, new net.daum.android.cafe.activity.search.suggest.e(), net.daum.android.cafe.activity.search.suggest.e.TAG).commitAllowingStateLoss();
            this.l(false);
        }
        SearchActivityViewModel searchActivityViewModel0 = this.i();
        w w0 = this.y;
        if(w0 == null) {
            A.throwUninitializedPropertyAccessException("binding");
            w0 = null;
        }
        searchActivityViewModel0.setRecentKeywordVisible(w0.cbUseRecentQuery.getChecked());
        this.refreshBtnClearRecentQueryVisibility();
    }
}

