package net.daum.android.cafe;

import net.daum.android.cafe.db.history.visit.VisitLogSendWorker;

public final class p0 implements a {
    public final MainApplication b;

    public p0(MainApplication mainApplication0) {
        super();
        this.b = mainApplication0;
    }

    @Override  // net.daum.android.cafe.a
    public final void onApplicationStop() {
        this.b.getWorkManager().enqueue(VisitLogSendWorker.Companion.createRequest());
    }
}

