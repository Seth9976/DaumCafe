package o2;

import x2.a;

public final class b implements c {
    @Override  // o2.c
    public a getCurrentKeyframe() {
        throw new IllegalStateException("not implemented");
    }

    @Override  // o2.c
    public float getEndProgress() {
        return 1.0f;
    }

    @Override  // o2.c
    public float getStartDelayProgress() {
        return 0.0f;
    }

    @Override  // o2.c
    public boolean isCachedValueEnabled(float f) {
        throw new IllegalStateException("not implemented");
    }

    @Override  // o2.c
    public boolean isEmpty() {
        return true;
    }

    @Override  // o2.c
    public boolean isValueChanged(float f) {
        return false;
    }
}

