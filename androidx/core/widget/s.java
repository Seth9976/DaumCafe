package androidx.core.widget;

import androidx.core.view.r;

public final class s implements r {
    public final NestedScrollView a;

    public s(NestedScrollView nestedScrollView0) {
        super();
        this.a = nestedScrollView0;
    }

    @Override  // androidx.core.view.r
    public float getScaledScrollFactor() {
        return -this.a.getVerticalScrollFactorCompat();
    }

    @Override  // androidx.core.view.r
    public boolean startDifferentialMotionFling(float f) {
        if(f == 0.0f) {
            return false;
        }
        this.stopDifferentialMotionFling();
        this.a.fling(((int)f));
        return true;
    }

    @Override  // androidx.core.view.r
    public void stopDifferentialMotionFling() {
        this.a.e.abortAnimation();
    }
}

