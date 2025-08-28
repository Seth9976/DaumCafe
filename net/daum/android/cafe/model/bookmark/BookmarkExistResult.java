package net.daum.android.cafe.model.bookmark;

import net.daum.android.cafe.model.RequestResult;

public class BookmarkExistResult extends RequestResult {
    private int bookmarkId;
    private boolean isExists;
    private String permLink;
    private String userId;

    public BookmarkExistResult() {
        super();
    }

    public int getBookmarkId() {
        return this.bookmarkId;
    }

    public String getUserId() {
        return this.userId;
    }

    public boolean isExists() {
        return this.isExists;
    }

    public void setBookmarkId(int v) {
        this.bookmarkId = v;
    }
}

