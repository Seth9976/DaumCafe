package androidx.compose.ui;

import androidx.compose.ui.unit.LayoutDirection;

public final class j implements e {
    public static final int $stable;
    public final float a;

    public j(float f) {
        super();
        this.a = f;
    }

    @Override  // androidx.compose.ui.e
    public int align(int v, int v1, LayoutDirection layoutDirection0) {
        return Math.round(((layoutDirection0 == LayoutDirection.Ltr ? this.a : this.a * -1.0f) + 1.0f) * (((float)(v1 - v)) / 2.0f));
    }

    public final float component1() {
        return this.a;
    }

    public final j copy(float f) {
        return new j(f);
    }

    public static j copy$default(j j0, float f, int v, Object object0) {
        if((v & 1) != 0) {
            f = j0.a;
        }
        return j0.copy(f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof j ? Float.compare(this.a, ((j)object0).a) == 0 : false;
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

