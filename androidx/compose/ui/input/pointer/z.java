package androidx.compose.ui.input.pointer;

import kotlin.jvm.internal.s;

public final class z {
    public final long a;
    public final long b;
    public final boolean c;
    public final int d;

    public z(long v, long v1, boolean z, int v2, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = z;
        this.d = v2;
    }

    public final boolean getDown() {
        return this.c;
    }

    public final long getPositionOnScreen-F1C5BW0() {
        return this.b;
    }

    public final int getType-T8wyACA() {
        return this.d;
    }

    public final long getUptime() {
        return this.a;
    }
}

