package net.daum.android.cafe.appwidget.trend;

import androidx.work.J;
import androidx.work.L;
import java.time.Duration;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class l {
    public l(s s0) {
        super();
    }

    public final L createPeriodicRequest() {
        Duration duration0 = Duration.ofMinutes(30L);
        A.checkNotNullExpressionValue(duration0, "ofMinutes(...)");
        return (L)new J(TrendWorker.class, duration0).build();
    }

    public final String getTAG() {
        return TrendWorker.d;
    }
}

