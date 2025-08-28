package androidx.compose.material3;

import kotlin.jvm.internal.s;

public final class b2 {
    public static final int $stable;
    public static final a2 Companion;
    public final long a;
    public final long b;
    public final boolean c;
    public final boolean d;

    static {
        b2.Companion = new a2(null);
    }

    public b2(long v, long v1, boolean z, boolean z1, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = z;
        this.d = z1;
    }

    public final boolean getFirstIsSelectionStart() {
        return this.c;
    }

    public final long getGridEndCoordinates-nOcc-ac() {
        return this.b;
    }

    public final long getGridStartCoordinates-nOcc-ac() {
        return this.a;
    }

    public final boolean getLastIsSelectionEnd() {
        return this.d;
    }
}

