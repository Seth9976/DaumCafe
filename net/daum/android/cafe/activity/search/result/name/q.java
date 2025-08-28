package net.daum.android.cafe.activity.search.result.name;

import Ra.b;
import Va.e;
import net.daum.android.cafe.activity.search.event.SearchErrorEvent.ErrorEventType;

public final class q implements e {
    public final SearchNameResultFragment a;

    public q(SearchNameResultFragment searchNameResultFragment0) {
        super();
        this.a = searchNameResultFragment0;
    }

    @Override  // Va.e
    public void onRequestLogin() {
        SearchNameResultFragment.access$getActivityViewModel(this.a).setErrorEvent(b.Companion.getInstance(SearchErrorEvent.ErrorEventType.RequestLogin));
    }

    @Override  // Va.e
    public void onRequestVerification() {
        SearchNameResultFragment.access$getActivityViewModel(this.a).setErrorEvent(b.Companion.getInstance(SearchErrorEvent.ErrorEventType.RequestVerification));
    }

    @Override  // Va.e
    public void onRetry() {
        SearchNameResultFragment.access$loadInit(this.a);
    }
}

