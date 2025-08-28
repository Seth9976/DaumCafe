package net.daum.android.cafe.activity.myfeed.bookmark;

import Ib.V;
import android.view.View;
import androidx.core.view.ViewGroupKt;
import androidx.lifecycle.Y;
import com.daimajia.swipe.SwipeLayout;
import kotlin.jvm.internal.A;

public final class n implements Y {
    public final BookmarkFragment b;

    public n(BookmarkFragment bookmarkFragment0) {
        super();
        this.b = bookmarkFragment0;
    }

    @Override  // androidx.lifecycle.Y
    public final void onChanged(Object object0) {
        V v0 = this.b.getBinding();
        A.checkNotNullExpressionValue(v0.bookmarksList, "bookmarksList");
        for(Object object1: ViewGroupKt.getChildren(v0.bookmarksList)) {
            View view0 = (View)object1;
            if(view0 instanceof SwipeLayout) {
                ((SwipeLayout)view0).close(true);
            }
        }
    }
}

