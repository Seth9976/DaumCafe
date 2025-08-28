package androidx.compose.foundation.layout;

import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import kotlin.jvm.internal.s;

public final class o0 {
    public static final int $stable = 8;
    public final m0 a;
    public final N0 b;
    public final long c;
    public boolean d;

    public o0(m0 m00, N0 n00, long v, boolean z, int v1, s s0) {
        if((v1 & 8) != 0) {
            z = true;
        }
        this(m00, n00, v, z, null);
    }

    public o0(m0 m00, N0 n00, long v, boolean z, s s0) {
        super();
        this.a = m00;
        this.b = n00;
        this.c = v;
        this.d = z;
    }

    public final m0 getEllipsis() {
        return this.a;
    }

    public final long getEllipsisSize-OO21N7I() {
        return this.c;
    }

    public final boolean getPlaceEllipsisOnLastContentLine() {
        return this.d;
    }

    public final N0 getPlaceable() {
        return this.b;
    }

    public final void setPlaceEllipsisOnLastContentLine(boolean z) {
        this.d = z;
    }
}

