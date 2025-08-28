package androidx.compose.ui.input.pointer;

import O.i;
import kotlin.jvm.internal.s;

public final class e {
    public static final int $stable;
    public final long a;
    public final long b;
    public final long c;

    public e(long v, long v1, long v2, s s0) {
        this(v, v1, null);
        this.c = v2;
    }

    public e(long v, long v1, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = i.Companion.getZero-F1C5BW0();
    }

    public final long getOriginalEventPosition-F1C5BW0$ui_release() {
        return this.c;
    }

    public final long getPosition-F1C5BW0() {
        return this.b;
    }

    public final long getUptimeMillis() {
        return this.a;
    }

    @Override
    public String toString() {
        return "HistoricalChange(uptimeMillis=" + this.a + ", position=" + i.toString-impl(this.b) + ')';
    }
}

