package net.daum.android.cafe.activity.search.result.post;

import q9.b;

public final class o implements b {
    public final SearchPostResultFragment a;

    public o(SearchPostResultFragment searchPostResultFragment0) {
        super();
        this.a = searchPostResultFragment0;
    }

    @Override  // q9.b
    public void loadNextPage() {
        SearchPostResultFragment.access$loadNext(this.a);
    }

    @Override  // q9.b
    public void stateNoMoreLoading(boolean z) {
    }
}

