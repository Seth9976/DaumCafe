package net.daum.android.cafe.activity.search;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class a implements d {
    public final SearchActivity a;

    public a(SearchActivity searchActivity0) {
        super();
        this.a = searchActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        SearchActivity searchActivity0 = this.a;
        if(!searchActivity0.w) {
            searchActivity0.w = true;
            ((k)(((n)searchActivity0.generatedComponent()))).injectSearchActivity(searchActivity0);
        }
    }
}

