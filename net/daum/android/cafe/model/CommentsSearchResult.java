package net.daum.android.cafe.model;

import java.util.ArrayList;
import java.util.List;

public class CommentsSearchResult extends BasicInfoRequestResult {
    private List comments;

    public CommentsSearchResult() {
        super();
        this.comments = new ArrayList();
    }

    public List getCommentKeyList() {
        return this.comments;
    }

    public void setComments(List list0) {
        this.comments = list0;
    }
}

