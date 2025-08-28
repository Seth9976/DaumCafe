package androidx.compose.ui;

import androidx.compose.ui.unit.LayoutDirection;

public final class h implements e {
    public static final int $stable;
    public final float a;

    public h(float f) {
        super();
        this.a = f;
    }

    @Override  // androidx.compose.ui.e
    public int align(int v, int v1, LayoutDirection layoutDirection0) {
        return Math.round((this.a + 1.0f) * (((float)(v1 - v)) / 2.0f));
    }

    public final float component1() {
        return this.a;
    }

    public final h copy(float f) {
        return new h(f);
    }

    public static h copy$default(h h0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = h0.a;
        }
        return h0.copy(f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof h ? Float.compare(this.a, ((h)object0).a) == 0 : false;
    }

    public final float getBias() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.a);
    }

    @Override
    public String toString() {
        return B.e.q(new StringBuilder("Horizontal(bias="), this.a, ')');
    }
}

