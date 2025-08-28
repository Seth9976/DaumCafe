package androidx.recyclerview.widget;

import android.view.animation.Interpolator;

public final class h0 implements Interpolator {
    @Override  // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return f * f * f * f * f;
    }
}

