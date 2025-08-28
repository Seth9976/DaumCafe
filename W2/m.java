package W2;

import android.annotation.TargetApi;
import android.os.SystemClock;

public abstract class m {
    public static final double a;

    static {
        m.a = 0.000001;
    }

    public static double getElapsedMillis(long v) {
        return ((double)(m.getLogTime() - v)) * m.a;
    }

    @TargetApi(17)
    public static long getLogTime() {
        return SystemClock.elapsedRealtimeNanos();
    }
}

