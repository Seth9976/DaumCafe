package net.daum.android.cafe.appwidget.popular;

import androidx.work.B;
import androidx.work.D;
import androidx.work.J;
import androidx.work.L;
import java.time.Duration;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public final L createPeriodicRequest() {
        Duration duration0 = Duration.ofMinutes(30L);
        A.checkNotNullExpressionValue(duration0, "ofMinutes(...)");
        return (L)new J(PopularWorker.class, duration0).build();
    }

    public final D createRequest() {
        return (D)new B(PopularWorker.class).build();
    }

    public final String getTAG() {
        return PopularWorker.d;
    }
}

