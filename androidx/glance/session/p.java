package androidx.glance.session;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.time.DurationUnit;
import kotlin.time.g;
import kotlin.time.i;

public final class p {
    public static final int $stable = 8;
    public final long a;
    public final long b;
    public final long c;
    public final o d;

    public p(long v, long v1, long v2, o o0, int v3, s s0) {
        this(((v3 & 1) == 0 ? v : i.toDuration(45, DurationUnit.SECONDS)), ((v3 & 2) == 0 ? v1 : i.toDuration(5, DurationUnit.SECONDS)), ((v3 & 4) == 0 ? v2 : i.toDuration(5, DurationUnit.SECONDS)), ((v3 & 8) == 0 ? o0 : o.Companion.getMonotonic()), null);
    }

    public p(long v, long v1, long v2, o o0, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = o0;
    }

    public final long component1-UwyO8pc() {
        return this.a;
    }

    public final long component2-UwyO8pc() {
        return this.b;
    }

    public final long component3-UwyO8pc() {
        return this.c;
    }

    public final o component4() {
        return this.d;
    }

    public final p copy-2d-g_3Q(long v, long v1, long v2, o o0) {
        return new p(v, v1, v2, o0, null);
    }

    public static p copy-2d-g_3Q$default(p p0, long v, long v1, long v2, o o0, int v3, Object object0) {
        long v4 = (v3 & 1) == 0 ? v : p0.a;
        long v5 = (v3 & 2) == 0 ? v1 : p0.b;
        long v6 = (v3 & 4) == 0 ? v2 : p0.c;
        return (v3 & 8) == 0 ? p0.copy-2d-g_3Q(v4, v5, v6, o0) : p0.copy-2d-g_3Q(v4, v5, v6, p0.d);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof p)) {
            return false;
        }
        if(!g.equals-impl0(this.a, ((p)object0).a)) {
            return false;
        }
        if(!g.equals-impl0(this.b, ((p)object0).b)) {
            return false;
        }
        return g.equals-impl0(this.c, ((p)object0).c) ? A.areEqual(this.d, ((p)object0).d) : false;
    }

    public final long getAdditionalTime-UwyO8pc() {
        return this.b;
    }

    public final long getIdleTimeout-UwyO8pc() {
        return this.c;
    }

    public final long getInitialTimeout-UwyO8pc() {
        return this.a;
    }

    public final o getTimeSource() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return this.d.hashCode() + (g.hashCode-impl(this.c) + (g.hashCode-impl(this.b) + g.hashCode-impl(this.a) * 0x1F) * 0x1F) * 0x1F;
    }

    @Override
    public String toString() {
        return "TimeoutOptions(initialTimeout=" + g.toString-impl(this.a) + ", additionalTime=" + g.toString-impl(this.b) + ", idleTimeout=" + g.toString-impl(this.c) + ", timeSource=" + this.d + ')';
    }
}

