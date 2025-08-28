package p3;

import android.os.SystemClock;

public final class f implements a {
    public f() {
        super();
    }

    @Override  // p3.a
    public long getTime() {
        return SystemClock.elapsedRealtime();
    }
}

