package androidx.compose.ui.semantics;

import B.e;
import U7.a;
import kotlin.jvm.internal.s;

public final class m {
    public static final int $stable;
    public final a a;
    public final a b;
    public final boolean c;

    public m(a a0, a a1, boolean z) {
        super();
        this.a = a0;
        this.b = a1;
        this.c = z;
    }

    public m(a a0, a a1, boolean z, int v, s s0) {
        if((v & 4) != 0) {
            z = false;
        }
        this(a0, a1, z);
    }

    public final a getMaxValue() {
        return this.b;
    }

    public final boolean getReverseScrolling() {
        return this.c;
    }

    public final a getValue() {
        return this.a;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("ScrollAxisRange(value=");
        stringBuilder0.append(((Number)this.a.invoke()).floatValue());
        stringBuilder0.append(", maxValue=");
        stringBuilder0.append(((Number)this.b.invoke()).floatValue());
        stringBuilder0.append(", reverseScrolling=");
        return e.s(stringBuilder0, this.c, ')');
    }
}

