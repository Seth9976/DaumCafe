package androidx.recyclerview.widget;

import android.view.animation.Interpolator;

public final class i0 implements Interpolator {
    @Override  // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return (f - 1.0f) * (f - 1.0f) * (f - 1.0f) * (f - 1.0f) * (f - 1.0f) + 1.0f;
    }
}

