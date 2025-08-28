package net.daum.android.cafe.model.bookmark;

import java.util.ArrayList;
import java.util.List;
import net.daum.android.cafe.model.RequestResult;

public class ListTagsResult extends RequestResult {
    private boolean taggedAllBookmarks;
    private List tags;

    public ListTagsResult() {
        super();
        this.taggedAllBookmarks = false;
        this.tags = new ArrayList();
    }

    public List getTags() {
        return this.tags;
    }

    public boolean isEmptyTags() {
        return this.tags == null || this.tags.size() == 0;
    }

    public boolean isTaggedAllBookmarks() {
        return this.taggedAllBookmarks;
    }
}

