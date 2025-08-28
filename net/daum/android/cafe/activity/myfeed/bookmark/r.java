package net.daum.android.cafe.activity.myfeed.bookmark;

import java.util.List;
import ka.e;
import net.daum.android.cafe.model.bookmark.Bookmark;

public final class r implements e {
    public final BookmarkFragment a;

    public r(BookmarkFragment bookmarkFragment0) {
        super();
        this.a = bookmarkFragment0;
    }

    @Override  // ka.e
    public void onClickBtnDelete(int v) {
        this.a.m().onClickBtnDelete(v, true);
    }

    @Override  // ka.e
    public void onClickBtnEditTag(int v) {
        List list0 = (List)this.a.m().getPinedBookmarks().getValue();
        Bookmark bookmark0 = list0 == null ? null : ((Bookmark)list0.get(v));
        BookmarkFragment.access$editBookmarkTag(this.a, bookmark0);
    }

    @Override  // ka.e
    public void onClickBtnMore(int v) {
        this.a.m().onClickedMoreBtn();
    }

    @Override  // ka.e
    public void onClickBtnPin(int v) {
        this.a.m().onClickBtnPin(v, true);
    }

    @Override  // ka.e
    public void onClickItem(int v) {
        this.a.m().onClickItem(v, true);
    }

    @Override  // ka.e
    public void onLongClick(int v) {
        this.a.m().onLongClickItem(v, true);
    }
}

