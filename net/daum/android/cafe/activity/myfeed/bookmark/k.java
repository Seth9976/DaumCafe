package net.daum.android.cafe.activity.myfeed.bookmark;

import A7.a;

public final class k implements a {
    public final int b;
    public final BookmarkFragment c;

    public k(BookmarkFragment bookmarkFragment0, int v) {
        this.b = v;
        this.c = bookmarkFragment0;
        super();
    }

    @Override  // A7.a
    public final void run() {
        BookmarkFragment bookmarkFragment0 = this.c;
        if(this.b != 0) {
            bookmarkFragment0.m().onClickReleaseSelectedItems();
            return;
        }
        bookmarkFragment0.m().onClickRemoveAllInvalidItems();
    }
}

