package net.daum.android.cafe.model.bookmark;

import net.daum.android.cafe.model.RequestResult;

public class BookmarkArticleResult extends RequestResult {
    private int bookmarkId;

    public BookmarkArticleResult() {
        super();
    }

    public int getBookmarkId() {
        return this.bookmarkId;
    }
}

