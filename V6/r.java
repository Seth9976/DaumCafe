package V6;

import android.view.animation.Interpolator;

public final class r implements Interpolator {
    public final int a;

    public r() {
        this.a = 1;
        super();
    }

    @Override  // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return this.a == 0 ? f : f - 1.0f + 1.0f;
    }
}

