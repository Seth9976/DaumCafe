package net.daum.android.cafe.activity.cafe.search;

import G9.d;
import G9.o;
import androidx.activity.G;
import androidx.navigation.fragment.g;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.activity.cafe.search.suggest.c;
import net.daum.android.cafe.activity.cafe.search.suggest.i;

public final class k extends G {
    public final SearchContentsFragment a;

    public k(SearchContentsFragment searchContentsFragment0) {
        this.a = searchContentsFragment0;
        super(true);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        SearchContentsFragment searchContentsFragment0 = this.a;
        d d0 = searchContentsFragment0.w;
        d d1 = null;
        if(d0 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
            d0 = null;
        }
        ((o)d0).clearViewOnBackPressed();
        if(searchContentsFragment0.z) {
            c c0 = searchContentsFragment0.u;
            if(c0 == null) {
                A.throwUninitializedPropertyAccessException("historyView");
                c0 = null;
            }
            if(((i)c0).historyLayoutIsShowing()) {
                ((j)searchContentsFragment0.B).displayStateSearchResult(true);
                return;
            }
        }
        d d2 = searchContentsFragment0.w;
        if(d2 == null) {
            A.throwUninitializedPropertyAccessException("headerView");
        }
        else {
            d1 = d2;
        }
        ((o)d1).hideKeyboard();
        g.findNavController(searchContentsFragment0).popBackStack();
    }
}

