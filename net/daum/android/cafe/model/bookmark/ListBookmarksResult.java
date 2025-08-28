package net.daum.android.cafe.model.bookmark;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class ListBookmarksResult extends RequestResult {
    private List bookmarks;
    private List pins;
    private int totalCount;

    public ListBookmarksResult() {
        super();
        this.bookmarks = new ArrayList();
        this.pins = new ArrayList();
    }

    public List getBookmarks() {
        return this.bookmarks;
    }

    public List getPins() {
        return this.pins;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public boolean isEmptyBookmark() {
        return this.bookmarks.size() == 0;
    }
}

