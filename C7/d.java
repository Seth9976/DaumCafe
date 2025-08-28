package c7;

import android.view.animation.AccelerateDecelerateInterpolator;

public final class d extends AccelerateDecelerateInterpolator {
    @Override  // android.view.animation.AccelerateDecelerateInterpolator
    public float getInterpolation(float f) {
        return super.getInterpolation(Math.max(0.0f, (f - 0.5f) * 2.0f));
    }
}

