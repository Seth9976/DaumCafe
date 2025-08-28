package androidx.compose.foundation.layout;

import kotlin.jvm.internal.s;

public final class p0 {
    public static final int $stable;
    public final boolean a;
    public final boolean b;

    public p0() {
        this(false, false, 3, null);
    }

    public p0(boolean z, boolean z1) {
        super();
        this.a = z;
        this.b = z1;
    }

    public p0(boolean z, boolean z1, int v, s s0) {
        if((v & 1) != 0) {
            z = false;
        }
        if((v & 2) != 0) {
            z1 = false;
        }
        this(z, z1);
    }

    public final boolean isLastItemInContainer() {
        return this.b;
    }

    public final boolean isLastItemInLine() {
        return this.a;
    }
}

