package net.daum.android.cafe.activity.myfeed.bookmark;

import java.util.List;
import ka.e;
import net.daum.android.cafe.model.bookmark.Bookmark;

public final class q implements e {
    public final BookmarkFragment a;

    public q(BookmarkFragment bookmarkFragment0) {
        super();
        this.a = bookmarkFragment0;
    }

    @Override  // ka.e
    public void onClickBtnDelete(int v) {
        BookmarkViewModel.onClickBtnDelete$default(this.a.m(), v, false, 2, null);
    }

    @Override  // ka.e
    public void onClickBtnEditTag(int v) {
        List list0 = (List)this.a.m().getBookmarks().getValue();
        Bookmark bookmark0 = list0 == null ? null : ((Bookmark)list0.get(v));
        BookmarkFragment.access$editBookmarkTag(this.a, bookmark0);
    }

    @Override  // ka.e
    public void onClickBtnMore(int v) {
        this.a.m().onClickedMoreBtn();
    }

    @Override  // ka.e
    public void onClickBtnPin(int v) {
        BookmarkViewModel.onClickBtnPin$default(this.a.m(), v, false, 2, null);
    }

    @Override  // ka.e
    public void onClickItem(int v) {
        BookmarkViewModel.onClickItem$default(this.a.m(), v, false, 2, null);
    }

    @Override  // ka.e
    public void onLongClick(int v) {
        BookmarkViewModel.onLongClickItem$default(this.a.m(), v, false, 2, null);
    }
}

