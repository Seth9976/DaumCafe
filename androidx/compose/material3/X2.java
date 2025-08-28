package androidx.compose.material3;

import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class x2 {
    public static final int $stable;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;
    public final long g;
    public final long h;
    public final long i;
    public final long j;
    public final long k;
    public final long l;
    public final long m;
    public final long n;
    public final long o;
    public final long p;

    public x2(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
        this.f = v5;
        this.g = v6;
        this.h = v7;
        this.i = v8;
        this.j = v9;
        this.k = v10;
        this.l = v11;
        this.m = v12;
        this.n = v13;
        this.o = v14;
        this.p = v15;
    }

    public final long borderColor-WaAFU9c$material3_release(boolean z, boolean z1) {
        if(z) {
            return z1 ? this.c : this.g;
        }
        return z1 ? this.k : this.o;
    }

    public final x2 copy-Q_H9qLU(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15) {
        long v16 = v == 16L ? this.a : v;
        long v17 = v1 == 16L ? this.b : v1;
        long v18 = v2 == 16L ? this.c : v2;
        long v19 = v3 == 16L ? this.d : v3;
        long v20 = v4 == 16L ? this.e : v4;
        long v21 = v5 == 16L ? this.f : v5;
        long v22 = v6 == 16L ? this.g : v6;
        long v23 = v7 == 16L ? this.h : v7;
        long v24 = v8 == 16L ? this.i : v8;
        long v25 = v9 == 16L ? this.j : v9;
        long v26 = v10 == 16L ? this.k : v10;
        long v27 = v11 == 16L ? this.l : v11;
        long v28 = v12 == 16L ? this.m : v12;
        long v29 = v13 == 16L ? this.n : v13;
        long v30 = v14 == 16L ? this.o : v14;
        return v15 == 16L ? new x2(v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, this.p, null) : new x2(v16, v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v15, null);
    }

    public static x2 copy-Q_H9qLU$default(x2 x20, long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, long v10, long v11, long v12, long v13, long v14, long v15, int v16, Object object0) {
        long v17 = (v16 & 1) == 0 ? v : x20.a;
        long v18 = (v16 & 2) == 0 ? v1 : x20.b;
        long v19 = (v16 & 4) == 0 ? v2 : x20.c;
        long v20 = (v16 & 8) == 0 ? v3 : x20.d;
        long v21 = (v16 & 16) == 0 ? v4 : x20.e;
        long v22 = (v16 & 0x20) == 0 ? v5 : x20.f;
        long v23 = (v16 & 0x40) == 0 ? v6 : x20.g;
        long v24 = (v16 & 0x80) == 0 ? v7 : x20.h;
        long v25 = (v16 & 0x100) == 0 ? v8 : x20.i;
        long v26 = (v16 & 0x200) == 0 ? v9 : x20.j;
        long v27 = (v16 & 0x400) == 0 ? v10 : x20.k;
        long v28 = (v16 & 0x800) == 0 ? v11 : x20.l;
        long v29 = (v16 & 0x1000) == 0 ? v12 : x20.m;
        long v30 = (v16 & 0x2000) == 0 ? v13 : x20.n;
        long v31 = (v16 & 0x4000) == 0 ? v14 : x20.o;
        return (v16 & 0x8000) == 0 ? x20.copy-Q_H9qLU(v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, v15) : x20.copy-Q_H9qLU(v17, v18, v19, v20, v21, v22, v23, v24, v25, v26, v27, v28, v29, v30, v31, x20.p);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof x2) || !b0.equals-impl0(this.a, ((x2)object0).a)) {
            return false;
        }
        if(!b0.equals-impl0(this.b, ((x2)object0).b)) {
            return false;
        }
        if(!b0.equals-impl0(this.c, ((x2)object0).c)) {
            return false;
        }
        if(!b0.equals-impl0(this.d, ((x2)object0).d)) {
            return false;
        }
        if(!b0.equals-impl0(this.e, ((x2)object0).e)) {
            return false;
        }
        if(!b0.equals-impl0(this.f, ((x2)object0).f)) {
            return false;
        }
        if(!b0.equals-impl0(this.g, ((x2)object0).g)) {
            return false;
        }
        if(!b0.equals-impl0(this.h, ((x2)object0).h)) {
            return false;
        }
        if(!b0.equals-impl0(this.i, ((x2)object0).i)) {
            return false;
        }
        if(!b0.equals-impl0(this.j, ((x2)object0).j)) {
            return false;
        }
        if(!b0.equals-impl0(this.k, ((x2)object0).k)) {
            return false;
        }
        if(!b0.equals-impl0(this.l, ((x2)object0).l)) {
            return false;
        }
        if(!b0.equals-impl0(this.m, ((x2)object0).m)) {
            return false;
        }
        if(!b0.equals-impl0(this.n, ((x2)object0).n)) {
            return false;
        }
        return b0.equals-impl0(this.o, ((x2)object0).o) ? b0.equals-impl0(this.p, ((x2)object0).p) : false;
    }

    public final long getCheckedBorderColor-0d7_KjU() {
        return this.c;
    }

    public final long getCheckedIconColor-0d7_KjU() {
        return this.d;
    }

    public final long getCheckedThumbColor-0d7_KjU() {
        return this.a;
    }

    public final long getCheckedTrackColor-0d7_KjU() {
        return this.b;
    }

    public final long getDisabledCheckedBorderColor-0d7_KjU() {
        return this.k;
    }

    public final long getDisabledCheckedIconColor-0d7_KjU() {
        return this.l;
    }

    public final long getDisabledCheckedThumbColor-0d7_KjU() {
        return this.i;
    }

    public final long getDisabledCheckedTrackColor-0d7_KjU() {
        return this.j;
    }

    public final long getDisabledUncheckedBorderColor-0d7_KjU() {
        return this.o;
    }

    public final long getDisabledUncheckedIconColor-0d7_KjU() {
        return this.p;
    }

    public final long getDisabledUncheckedThumbColor-0d7_KjU() {
        return this.m;
    }

    public final long getDisabledUncheckedTrackColor-0d7_KjU() {
        return this.n;
    }

    public final long getUncheckedBorderColor-0d7_KjU() {
        return this.g;
    }

    public final long getUncheckedIconColor-0d7_KjU() {
        return this.h;
    }

    public final long getUncheckedThumbColor-0d7_KjU() {
        return this.e;
    }

    public final long getUncheckedTrackColor-0d7_KjU() {
        return this.f;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.p) + j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(b0.hashCode-impl(this.a) * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F, this.e), 0x1F, this.f), 0x1F, this.g), 0x1F, this.h), 0x1F, this.i), 0x1F, this.j), 0x1F, this.k), 0x1F, this.l), 0x1F, this.m), 0x1F, this.n), 0x1F, this.o);
    }

    public final long iconColor-WaAFU9c$material3_release(boolean z, boolean z1) {
        if(z) {
            return z1 ? this.d : this.h;
        }
        return z1 ? this.l : this.p;
    }

    public final long thumbColor-WaAFU9c$material3_release(boolean z, boolean z1) {
        if(z) {
            return z1 ? this.a : this.e;
        }
        return z1 ? this.i : this.m;
    }

    public final long trackColor-WaAFU9c$material3_release(boolean z, boolean z1) {
        if(z) {
            return z1 ? this.b : this.f;
        }
        return z1 ? this.j : this.n;
    }
}

