package kotlin.collections.builders;

import Z7.B;
import kotlin.jvm.internal.s;

public final class f {
    public f(s s0) {
        super();
    }

    public static final int access$computeHashSize(f f0, int v) {
        f0.getClass();
        return Integer.highestOneBit(B.coerceAtLeast(v, 1) * 3);
    }

    public static final int access$computeShift(f f0, int v) {
        f0.getClass();
        return Integer.numberOfLeadingZeros(v) + 1;
    }

    public final MapBuilder getEmpty$kotlin_stdlib() {
        return MapBuilder.Empty;
    }
}

