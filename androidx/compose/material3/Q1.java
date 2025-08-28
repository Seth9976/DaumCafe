package androidx.compose.material3;

import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class q1 {
    public static final int $stable;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;

    public q1(long v, long v1, long v2, long v3, long v4, long v5, long v6, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
        this.f = v5;
        this.g = v6;
    }

    public final q1 copy-4JmcsL4(long v, long v1, long v2, long v3, long v4, long v5, long v6) {
        long v7 = v == 16L ? this.a : v;
        long v8 = v1 == 16L ? this.b : v1;
        long v9 = v2 == 16L ? this.c : v2;
        long v10 = v3 == 16L ? this.d : v3;
        long v11 = v4 == 16L ? this.e : v4;
        long v12 = v5 == 16L ? this.f : v5;
        return v6 == 16L ? new q1(v7, v8, v9, v10, v11, v12, this.g, null) : new q1(v7, v8, v9, v10, v11, v12, v6, null);
    }

    public static q1 copy-4JmcsL4$default(q1 q10, long v, long v1, long v2, long v3, long v4, long v5, long v6, int v7, Object object0) {
        long v8 = (v7 & 1) == 0 ? v : q10.a;
        long v9 = (v7 & 2) == 0 ? v1 : q10.b;
        long v10 = (v7 & 4) == 0 ? v2 : q10.c;
        long v11 = (v7 & 8) == 0 ? v3 : q10.d;
        long v12 = (v7 & 16) == 0 ? v4 : q10.e;
        long v13 = (v7 & 0x20) == 0 ? v5 : q10.f;
        return (v7 & 0x40) == 0 ? q10.copy-4JmcsL4(v8, v9, v10, v11, v12, v13, v6) : q10.copy-4JmcsL4(v8, v9, v10, v11, v12, v13, q10.g);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof q1) || !b0.equals-impl0(this.a, ((q1)object0).a)) {
            return false;
        }
        if(!b0.equals-impl0(this.d, ((q1)object0).d)) {
            return false;
        }
        if(!b0.equals-impl0(this.b, ((q1)object0).b)) {
            return false;
        }
        if(!b0.equals-impl0(this.e, ((q1)object0).e)) {
            return false;
        }
        if(!b0.equals-impl0(this.c, ((q1)object0).c)) {
            return false;
        }
        return b0.equals-impl0(this.f, ((q1)object0).f) ? b0.equals-impl0(this.g, ((q1)object0).g) : false;
    }

    public final long getDisabledIconColor-0d7_KjU() {
        return this.f;
    }

    public final long getDisabledTextColor-0d7_KjU() {
        return this.g;
    }

    public final long getIndicatorColor-0d7_KjU$material3_release() {
        return this.c;
    }

    public final long getSelectedIconColor-0d7_KjU() {
        return this.a;
    }

    public final long getSelectedIndicatorColor-0d7_KjU() {
        return this.c;
    }

    public final long getSelectedTextColor-0d7_KjU() {
        return this.b;
    }

    public final long getUnselectedIconColor-0d7_KjU() {
        return this.d;
    }

    public final long getUnselectedTextColor-0d7_KjU() {
        return this.e;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.g) + j0.d(j0.d(j0.d(j0.d(j0.d(b0.hashCode-impl(this.a) * 0x1F, 0x1F, this.d), 0x1F, this.b), 0x1F, this.e), 0x1F, this.c), 0x1F, this.f);
    }

    public final long iconColor-WaAFU9c$material3_release(boolean z, boolean z1) {
        if(!z1) {
            return this.f;
        }
        return z ? this.a : this.d;
    }

    public final long textColor-WaAFU9c$material3_release(boolean z, boolean z1) {
        if(!z1) {
            return this.g;
        }
        return z ? this.b : this.e;
    }
}

