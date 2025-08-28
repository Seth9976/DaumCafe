package net.daum.android.cafe.model.bookmark;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class TagBookmarkResult extends RequestResult {
    private Bookmark bookmark;
    private List tags;

    public TagBookmarkResult() {
        super();
        this.tags = new ArrayList();
    }

    public Bookmark getBookmark() {
        return this.bookmark;
    }
}

