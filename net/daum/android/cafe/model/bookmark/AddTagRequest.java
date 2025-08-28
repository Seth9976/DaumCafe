package net.daum.android.cafe.model.bookmark;

import java.util.ArrayList;
import java.util.List;

public class AddTagRequest {
    private Long bookmarkId;
    private List tagStrings;

    public AddTagRequest(Long long0, List list0) {
        super();
        new ArrayList();
        this.bookmarkId = long0;
        this.tagStrings = list0;
    }

    public Long getBookmarkId() {
        return this.bookmarkId;
    }
}

