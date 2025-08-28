package net.daum.android.cafe.activity.comment;

import S9.g;
import kotlin.jvm.internal.A;
import net.daum.android.cafe.model.Comments;
import net.daum.android.cafe.model.SearchedComment;
import net.daum.android.cafe.util.z;

public final class y implements g {
    public final CommentsFragment a;

    public y(CommentsFragment commentsFragment0) {
        super();
        this.a = commentsFragment0;
    }

    @Override  // S9.g
    public int findCommentFromLocalData(SearchedComment searchedComment0, int v, boolean z) {
        A.checkNotNullParameter(searchedComment0, "searchedComment");
        CommentsFragment commentsFragment0 = this.a;
        int v1 = commentsFragment0.u.getPositionFromCurrentCommentList(searchedComment0, v, z);
        if(v1 != -1) {
            commentsFragment0.r(v1, true);
        }
        return v1;
    }

    @Override  // S9.g
    public void highlight(String s, boolean z) {
        A.checkNotNullParameter(s, "searchQuery");
        boolean z1 = z.isEmpty(s);
        CommentsFragment commentsFragment0 = this.a;
        if(z1) {
            commentsFragment0.u.clearSearchQuery();
            return;
        }
        commentsFragment0.u.setSearchQuery(s, z);
    }

    @Override  // S9.g
    public void onSearchResult(Comments comments0, boolean z) {
        A.checkNotNullParameter(comments0, "comments");
        this.a.n().onSearchResult(comments0, z);
    }

    @Override  // S9.g
    public void showOrHideRefreshIndicator(boolean z) {
        CommentsFragment.access$showOrHideRefreshIndicator(this.a, z);
    }
}

