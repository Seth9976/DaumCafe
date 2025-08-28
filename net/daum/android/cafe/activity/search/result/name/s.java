package net.daum.android.cafe.activity.search.result.name;

import q9.b;

public final class s implements b {
    public final SearchNameResultFragment a;

    public s(SearchNameResultFragment searchNameResultFragment0) {
        super();
        this.a = searchNameResultFragment0;
    }

    @Override  // q9.b
    public void loadNextPage() {
        SearchNameResultFragment.access$loadNext(this.a);
    }

    @Override  // q9.b
    public void stateNoMoreLoading(boolean z) {
    }
}

