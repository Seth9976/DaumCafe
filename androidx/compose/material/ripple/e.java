package androidx.compose.material.ripple;

public final class e {
    public static final int $stable;
    public final float a;
    public final float b;
    public final float c;
    public final float d;

    public e(float f, float f1, float f2, float f3) {
        super();
        this.a = f;
        this.b = f1;
        this.c = f2;
        this.d = f3;
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof e ? this.a == ((e)object0).a && this.b == ((e)object0).b && this.c == ((e)object0).c && this.d == ((e)object0).d : false;
    }

    public final float getDraggedAlpha() {
        return this.a;
    }

    public final float getFocusedAlpha() {
        return this.b;
    }

    public final float getHoveredAlpha() {
        return this.c;
    }

    public final float getPressedAlpha() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Float.hashCode(this.d) + B.e.a(this.c, B.e.a(this.b, Float.hashCode(this.a) * 0x1F, 0x1F), 0x1F);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("RippleAlpha(draggedAlpha=");
        stringBuilder0.append(this.a);
        stringBuilder0.append(", focusedAlpha=");
        stringBuilder0.append(this.b);
        stringBuilder0.append(", hoveredAlpha=");
        stringBuilder0.append(this.c);
        stringBuilder0.append(", pressedAlpha=");
        return B.e.q(stringBuilder0, this.d, ')');
    }
}

