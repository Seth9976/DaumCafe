package c7;

import android.view.animation.AccelerateDecelerateInterpolator;

public final class f extends AccelerateDecelerateInterpolator {
    @Override  // android.view.animation.AccelerateDecelerateInterpolator
    public float getInterpolation(float f) {
        return super.getInterpolation(Math.min(1.0f, f * 2.0f));
    }
}

