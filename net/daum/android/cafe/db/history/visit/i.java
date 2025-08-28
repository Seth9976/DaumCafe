package net.daum.android.cafe.db.history.visit;

import androidx.work.B;
import androidx.work.D;
import kotlin.jvm.internal.s;

public final class i {
    public i(s s0) {
        super();
    }

    public final D createRequest() {
        return (D)new B(VisitLogSendWorker.class).build();
    }
}

