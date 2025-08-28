package androidx.compose.ui;

import B.e;

public final class k implements f {
    public static final int $stable;
    public final float a;

    public k(float f) {
        super();
        this.a = f;
    }

    @Override  // androidx.compose.ui.f
    public int align(int v, int v1) {
        return Math.round((this.a + 1.0f) * (((float)(v1 - v)) / 2.0f));
    }

    public final float component1() {
        return this.a;
    }

    public final k copy(float f) {
        return new k(f);
    }

    public static k copy$default(k k0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = k0.a;
        }
        return k0.copy(f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof k ? Float.compare(this.a, ((k)object0).a) == 0 : false;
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
        return e.q(new StringBuilder("Vertical(bias="), this.a, ')');
    }
}

