package net.daum.android.cafe.activity.search.result.comment;

import q9.b;

public final class h implements b {
    public final SearchCommentResultFragment a;

    public h(SearchCommentResultFragment searchCommentResultFragment0) {
        super();
        this.a = searchCommentResultFragment0;
    }

    @Override  // q9.b
    public void loadNextPage() {
        SearchCommentResultFragment.access$loadNext(this.a);
    }

    @Override  // q9.b
    public void stateNoMoreLoading(boolean z) {
    }
}

