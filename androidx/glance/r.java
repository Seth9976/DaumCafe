package androidx.glance;

import androidx.glance.layout.f;

public abstract class r extends s {
    public static final int $stable = 8;
    public f d;

    public r() {
        super(0, false, 3, null);
        this.d = f.Companion.getCenterStart();
    }

    @Override  // androidx.glance.s
    public abstract n copy();

    public final f getAlignment() {
        return this.d;
    }

    @Override  // androidx.glance.s
    public abstract y getModifier();

    public final void setAlignment(f f0) {
        this.d = f0;
    }

    @Override  // androidx.glance.s
    public abstract void setModifier(y arg1);
}

