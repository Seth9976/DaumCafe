package net.daum.android.cafe.activity.search.result.comment;

import Ra.b;
import Va.e;
import net.daum.android.cafe.activity.search.event.SearchErrorEvent.ErrorEventType;

public final class g implements e {
    public final SearchCommentResultFragment a;

    public g(SearchCommentResultFragment searchCommentResultFragment0) {
        super();
        this.a = searchCommentResultFragment0;
    }

    @Override  // Va.e
    public void onRequestLogin() {
        SearchCommentResultFragment.access$getActivityViewModel(this.a).setErrorEvent(b.Companion.getInstance(SearchErrorEvent.ErrorEventType.RequestLogin));
    }

    @Override  // Va.e
    public void onRequestVerification() {
        SearchCommentResultFragment.access$getActivityViewModel(this.a).setErrorEvent(b.Companion.getInstance(SearchErrorEvent.ErrorEventType.RequestVerification));
    }

    @Override  // Va.e
    public void onRetry() {
        SearchCommentResultFragment.access$loadInit(this.a);
    }
}

