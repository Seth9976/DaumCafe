package androidx.compose.runtime.internal;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d {
    public static final int $stable = 8;
    public int a;

    public d() {
        this(0, 1, null);
    }

    public d(int v) {
        super();
        this.a = v;
    }

    public d(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        this(v);
    }

    public final int getElement() {
        return this.a;
    }

    public final void setElement(int v) {
        this.a = v;
    }

    @Override
    public String toString() {
        String s = Integer.toString(this.hashCode(), 16);
        A.checkNotNullExpressionValue(s, "toString(this, checkRadix(radix))");
        return "IntRef(element = " + this.a + ")@" + s;
    }
}

