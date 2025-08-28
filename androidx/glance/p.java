package androidx.glance;

public abstract class p extends t {
    public static final int $stable = 8;
    public boolean d;

    public p() {
        super();
    }

    @Override  // androidx.glance.t
    public abstract n copy();

    public final boolean getChecked() {
        return this.d;
    }

    @Override  // androidx.glance.t
    public abstract y getModifier();

    public final void setChecked(boolean z) {
        this.d = z;
    }

    @Override  // androidx.glance.t
    public abstract void setModifier(y arg1);
}

