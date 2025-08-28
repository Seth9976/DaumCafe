package Oc;

import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d extends f {
    public static final int $stable;
    public final long b;
    public final boolean c;

    public d(long v, boolean z) {
        super(z, null);
        this.b = v;
        this.c = z;
    }

    public d(long v, boolean z, int v1, s s0) {
        if((v1 & 2) != 0) {
            z = false;
        }
        this(v, z);
    }

    public final long component1() {
        return this.b;
    }

    public final boolean component2() {
        return this.c;
    }

    public final d copy(long v, boolean z) {
        return new d(v, z);
    }

    public static d copy$default(d d0, long v, boolean z, int v1, Object object0) {
        if((v1 & 1) != 0) {
            v = d0.b;
        }
        if((v1 & 2) != 0) {
            z = d0.c;
        }
        return d0.copy(v, z);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof d)) {
            return false;
        }
        return this.b == ((d)object0).b ? this.c == ((d)object0).c : false;
    }

    public final long getTableId() {
        return this.b;
    }

    @Override  // Oc.f
    public boolean getTestNotAllowedUser() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.c) + Long.hashCode(this.b) * 0x1F;
    }

    @Override  // Oc.f
    public String toReportUrl() {
        String s = this.a().appendQueryParameter("tableId", String.valueOf(this.b)).appendQueryParameter("spamReportType", "I").build().toString();
        A.checkNotNullExpressionValue(s, "toString(...)");
        return s;
    }

    @Override
    public String toString() {
        return "Table(tableId=" + this.b + ", testNotAllowedUser=" + this.c + ")";
    }
}

