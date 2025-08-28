package net.daum.android.cafe.activity.search;

import Ib.w;
import androidx.activity.G;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.extension.M;

public final class e extends G {
    public final SearchActivity a;

    public e(SearchActivity searchActivity0) {
        this.a = searchActivity0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        SearchActivity searchActivity0 = this.a;
        w w0 = null;
        if(SearchActivity.access$isSearchBarFocusing(searchActivity0)) {
            w w1 = searchActivity0.y;
            if(w1 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                w1 = null;
            }
            w1.viewSearchBar.lostFocus();
            w w2 = searchActivity0.y;
            if(w2 == null) {
                A.throwUninitializedPropertyAccessException("binding");
                w2 = null;
            }
            w2.viewSearchBar.hideKeyboard();
            searchActivity0.m(false);
            searchActivity0.k();
            searchActivity0.j();
            if(!searchActivity0.isSearchResultFragmentExists()) {
                w w3 = searchActivity0.y;
                if(w3 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    w0 = w3;
                }
                w0.viewSearchBar.clearText();
            }
        }
        else {
            if(searchActivity0.i().getSearchQuery().length() > 0) {
                searchActivity0.finish();
                return;
            }
            if(searchActivity0.isSearchResultFragmentExists()) {
                w w4 = searchActivity0.y;
                if(w4 == null) {
                    A.throwUninitializedPropertyAccessException("binding");
                }
                else {
                    w0 = w4;
                }
                w0.viewSearchBar.clearText();
                SearchActivity.access$removeSearchResultFragment(searchActivity0);
                return;
            }
            M.onForceBackPressed(searchActivity0.getOnBackPressedDispatcher(), this);
        }
    }
}

