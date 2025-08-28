package androidx.glance.layout;

import androidx.glance.y;

public final class n implements androidx.glance.n {
    public static final int $stable = 8;
    public y a;

    public n() {
        super();
        this.a = y.Companion;
    }

    @Override  // androidx.glance.n
    public androidx.glance.n copy() {
        androidx.glance.n n0 = new n();
        ((n)n0).setModifier(this.getModifier());
        return n0;
    }

    @Override  // androidx.glance.n
    public y getModifier() {
        return this.a;
    }

    @Override  // androidx.glance.n
    public void setModifier(y y0) {
        this.a = y0;
    }

    @Override
    public String toString() {
        return "EmittableSpacer(modifier=" + this.getModifier() + ')';
    }
}

