package A5;

import android.os.SystemClock;

public abstract class q {
    public q() {
        super();
    }

    public static q create(long v, long v1, long v2) {
        return new a(v, v1, v2);
    }

    public abstract long getElapsedRealtime();

    public abstract long getEpochMillis();

    public abstract long getUptimeMillis();

    public static q now() {
        return q.create(System.currentTimeMillis(), SystemClock.elapsedRealtime(), SystemClock.uptimeMillis());
    }
}

