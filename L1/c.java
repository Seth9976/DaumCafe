package L1;

import android.view.animation.Interpolator;

public final class c implements Interpolator {
    @Override  // android.animation.TimeInterpolator
    public float getInterpolation(float f) {
        return (f - 1.0f) * (f - 1.0f) * (f - 1.0f) * (f - 1.0f) * (f - 1.0f) + 1.0f;
    }
}

