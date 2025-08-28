package net.daum.android.cafe.activity.myfeed.bookmark;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.k1;
import kotlin.jvm.internal.A;
import vb.c;

public final class t extends k1 {
    public final BookmarkFragment a;
    public final RecyclerView b;

    public t(BookmarkFragment bookmarkFragment0, RecyclerView recyclerView0) {
        this.a = bookmarkFragment0;
        this.b = recyclerView0;
        super();
    }

    @Override  // androidx.recyclerview.widget.k1
    public void onScrolled(RecyclerView recyclerView0, int v, int v1) {
        float f;
        A.checkNotNullParameter(recyclerView0, "recyclerView");
        LinearLayout linearLayout0 = this.a.getBinding().bookmarksHeaderEditModeLayout;
        if(recyclerView0.canScrollVertically(-1)) {
            Context context0 = this.b.getContext();
            A.checkNotNullExpressionValue(context0, "getContext(...)");
            f = c.dp2px(2.0f, context0);
        }
        else {
            f = 0.0f;
        }
        linearLayout0.setElevation(f);
    }
}

