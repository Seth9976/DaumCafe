package androidx.glance;

public final class o extends t {
    public static final int $stable = 8;
    public y d;
    public h e;
    public boolean f;

    public o() {
        super();
        this.d = y.Companion;
        this.f = true;
    }

    @Override  // androidx.glance.t
    public n copy() {
        n n0 = new o();
        ((o)n0).setModifier(this.getModifier());
        ((t)n0).setText(this.getText());
        ((t)n0).setStyle(this.getStyle());
        n0.e = this.e;
        n0.f = this.f;
        ((t)n0).setMaxLines(this.getMaxLines());
        return n0;
    }

    public final h getColors() {
        return this.e;
    }

    public final boolean getEnabled() {
        return this.f;
    }

    @Override  // androidx.glance.t
    public y getModifier() {
        return this.d;
    }

    public final void setColors(h h0) {
        this.e = h0;
    }

    public final void setEnabled(boolean z) {
        this.f = z;
    }

    @Override  // androidx.glance.t
    public void setModifier(y y0) {
        this.d = y0;
    }

    @Override
    public String toString() {
        return "EmittableButton(\'" + this.getText() + "\', enabled=" + this.f + ", style=" + this.getStyle() + ", colors=" + this.e + " modifier=" + this.getModifier() + ", maxLines=" + this.getMaxLines() + ')';
    }
}

