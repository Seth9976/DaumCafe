package androidx.constraintlayout.motion.widget;

import android.view.animation.Interpolator;
import m0.g;

public final class r implements Interpolator {
    public final g a;

    public r(g g0) {
        super();
        this.a = g0;
    }

    @Override  // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return (float)this.a.get(((double)f));
    }
}

