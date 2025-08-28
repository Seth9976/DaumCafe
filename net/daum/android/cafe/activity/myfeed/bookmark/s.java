package net.daum.android.cafe.activity.myfeed.bookmark;

import androidx.activity.G;

public final class s extends G {
    public final BookmarkFragment a;

    public s(BookmarkFragment bookmarkFragment0) {
        this.a = bookmarkFragment0;
        super(false);
    }

    @Override  // androidx.activity.G
    public void handleOnBackPressed() {
        this.a.m().changeListMode();
    }
}

