package net.daum.android.cafe.activity.popular.table;

import android.content.Context;
import androidx.activity.contextaware.d;
import net.daum.android.cafe.k;

public final class c implements d {
    public final PopularTableActivity a;

    public c(PopularTableActivity popularTableActivity0) {
        super();
        this.a = popularTableActivity0;
    }

    @Override  // androidx.activity.contextaware.d
    public void onContextAvailable(Context context0) {
        PopularTableActivity popularTableActivity0 = this.a;
        if(!popularTableActivity0.w) {
            popularTableActivity0.w = true;
            ((k)(((g)popularTableActivity0.generatedComponent()))).injectPopularTableActivity(popularTableActivity0);
        }
    }
}

