package net.daum.android.cafe.activity.myfeed.bookmark;

import android.view.View.OnClickListener;
import android.view.View;

public final class h implements View.OnClickListener {
    public final int b;
    public final BookmarkFragment c;

    public h(BookmarkFragment bookmarkFragment0, int v) {
        this.b = v;
        this.c = bookmarkFragment0;
        super();
    }

    @Override  // android.view.View$OnClickListener
    public final void onClick(View view0) {
        BookmarkFragment bookmarkFragment0 = this.c;
        if(this.b != 0) {
            bookmarkFragment0.m().reloadAllData();
            return;
        }
        bookmarkFragment0.m().onClickScrollTop();
    }
}

