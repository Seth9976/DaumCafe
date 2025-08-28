package androidx.compose.ui.graphics;

import kotlin.jvm.internal.s;

public final class x1 extends P {
    public final long b;

    public x1(long v, s s0) {
        super(null);
        this.b = v;
    }

    @Override  // androidx.compose.ui.graphics.P
    public void applyTo-Pq9zytI(long v, Q0 q00, float f) {
        ((o)q00).setAlpha(1.0f);
        ((o)q00).setColor-8_81llA((f == 1.0f ? this.b : b0.copy-wmQWz5c$default(this.b, b0.getAlpha-impl(this.b) * f, 0.0f, 0.0f, 0.0f, 14, null)));
        if(((o)q00).getShader() != null) {
            ((o)q00).setShader(null);
        }
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof x1 ? b0.equals-impl0(this.b, ((x1)object0).b) : false;
    }

    public final long getValue-0d7_KjU() {
        return this.b;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.b);
    }

    @Override
    public String toString() {
        return "SolidColor(value=" + b0.toString-impl(this.b) + ')';
    }
}

