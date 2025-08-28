package net.daum.android.cafe.activity.myfeed;

import U7.a;
import android.content.Context;
import kotlin.L;
import net.daum.android.cafe.activity.search.SearchActivity;

public final class p implements a {
    public final int b;
    public final MyFeedFragment c;

    public p(MyFeedFragment myFeedFragment0, int v) {
        this.b = v;
        this.c = myFeedFragment0;
        super();
    }

    @Override  // U7.a
    public final Object invoke() {
        MyFeedFragment myFeedFragment0 = this.c;
        if(this.b != 0) {
            myFeedFragment0.getClass();
            Context context0 = myFeedFragment0.getContext();
            myFeedFragment0.startActivity(SearchActivity.Companion.newIntent(context0));
            return L.INSTANCE;
        }
        return myFeedFragment0.getViewModelStoreOwner();
    }
}

