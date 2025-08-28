package androidx.core.view;

import android.view.VelocityTracker;

public abstract class n0 {
    public static float a(VelocityTracker velocityTracker0, int v) {
        return velocityTracker0.getAxisVelocity(v);
    }

    public static float b(VelocityTracker velocityTracker0, int v, int v1) {
        return velocityTracker0.getAxisVelocity(v, v1);
    }

    public static boolean c(VelocityTracker velocityTracker0, int v) {
        return velocityTracker0.isAxisSupported(v);
    }
}

