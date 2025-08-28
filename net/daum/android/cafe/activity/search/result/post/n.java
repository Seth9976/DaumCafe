package net.daum.android.cafe.activity.search.result.post;

import Ra.b;
import Va.e;
import net.daum.android.cafe.activity.search.event.SearchErrorEvent.ErrorEventType;

public final class n implements e {
    public final SearchPostResultFragment a;

    public n(SearchPostResultFragment searchPostResultFragment0) {
        super();
        this.a = searchPostResultFragment0;
    }

    @Override  // Va.e
    public void onRequestLogin() {
        SearchPostResultFragment.access$getActivityViewModel(this.a).setErrorEvent(b.Companion.getInstance(SearchErrorEvent.ErrorEventType.RequestLogin));
    }

    @Override  // Va.e
    public void onRequestVerification() {
        SearchPostResultFragment.access$getActivityViewModel(this.a).setErrorEvent(b.Companion.getInstance(SearchErrorEvent.ErrorEventType.RequestVerification));
    }

    @Override  // Va.e
    public void onRetry() {
        SearchPostResultFragment.access$loadInit(this.a);
    }
}

