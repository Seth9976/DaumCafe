package androidx.glance;

import androidx.glance.layout.j;

public final class q implements n {
    public static final int $stable = 8;
    public y a;
    public B b;
    public l c;
    public int d;

    public q() {
        super();
        this.a = y.Companion;
        this.d = j.Companion.getFit-Ae3V0ko();
    }

    @Override  // androidx.glance.n
    public n copy() {
        n n0 = new q();
        ((q)n0).setModifier(this.getModifier());
        n0.b = this.b;
        n0.c = this.c;
        n0.d = this.d;
        return n0;
    }

    public final l getColorFilterParams() {
        return this.c;
    }

    public final int getContentScale-Ae3V0ko() {
        return this.d;
    }

    @Override  // androidx.glance.n
    public y getModifier() {
        return this.a;
    }

    public final B getProvider() {
        return this.b;
    }

    public final void setColorFilterParams(l l0) {
        this.c = l0;
    }

    public final void setContentScale-HwT0Evw(int v) {
        this.d = v;
    }

    @Override  // androidx.glance.n
    public void setModifier(y y0) {
        this.a = y0;
    }

    public final void setProvider(B b0) {
        this.b = b0;
    }

    @Override
    public String toString() {
        return "EmittableImage(modifier=" + this.getModifier() + ", provider=" + this.b + ", colorFilterParams=" + this.c + ", contentScale=" + j.toString-impl(this.d) + ')';
    }
}

