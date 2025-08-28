package androidx.compose.material3;

import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class j2 {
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

    public j2(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, s s0) {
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
    }

    public final j2 copy--K518z4(long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9) {
        long v10 = v == 16L ? this.a : v;
        long v11 = v1 == 16L ? this.b : v1;
        long v12 = v2 == 16L ? this.c : v2;
        long v13 = v3 == 16L ? this.d : v3;
        long v14 = v4 == 16L ? this.e : v4;
        long v15 = v5 == 16L ? this.f : v5;
        long v16 = v6 == 16L ? this.g : v6;
        long v17 = v7 == 16L ? this.h : v7;
        long v18 = v8 == 16L ? this.i : v8;
        return v9 == 16L ? new j2(v10, v11, v12, v13, v14, v15, v16, v17, v18, this.j, null) : new j2(v10, v11, v12, v13, v14, v15, v16, v17, v18, v9, null);
    }

    public static j2 copy--K518z4$default(j2 j20, long v, long v1, long v2, long v3, long v4, long v5, long v6, long v7, long v8, long v9, int v10, Object object0) {
        long v11 = (v10 & 1) == 0 ? v : j20.a;
        long v12 = (v10 & 2) == 0 ? v1 : j20.b;
        long v13 = (v10 & 4) == 0 ? v2 : j20.c;
        long v14 = (v10 & 8) == 0 ? v3 : j20.d;
        long v15 = (v10 & 16) == 0 ? v4 : j20.e;
        long v16 = (v10 & 0x20) == 0 ? v5 : j20.f;
        long v17 = (v10 & 0x40) == 0 ? v6 : j20.g;
        long v18 = (v10 & 0x80) == 0 ? v7 : j20.h;
        long v19 = (v10 & 0x100) == 0 ? v8 : j20.i;
        return (v10 & 0x200) == 0 ? j20.copy--K518z4(v11, v12, v13, v14, v15, v16, v17, v18, v19, v9) : j20.copy--K518z4(v11, v12, v13, v14, v15, v16, v17, v18, v19, j20.j);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof j2) || !b0.equals-impl0(this.a, ((j2)object0).a)) {
            return false;
        }
        if(!b0.equals-impl0(this.b, ((j2)object0).b)) {
            return false;
        }
        if(!b0.equals-impl0(this.c, ((j2)object0).c)) {
            return false;
        }
        if(!b0.equals-impl0(this.d, ((j2)object0).d)) {
            return false;
        }
        if(!b0.equals-impl0(this.e, ((j2)object0).e)) {
            return false;
        }
        if(!b0.equals-impl0(this.f, ((j2)object0).f)) {
            return false;
        }
        if(!b0.equals-impl0(this.g, ((j2)object0).g)) {
            return false;
        }
        if(!b0.equals-impl0(this.h, ((j2)object0).h)) {
            return false;
        }
        return b0.equals-impl0(this.i, ((j2)object0).i) ? b0.equals-impl0(this.j, ((j2)object0).j) : false;
    }

    public final long getActiveTickColor-0d7_KjU() {
        return this.c;
    }

    public final long getActiveTrackColor-0d7_KjU() {
        return this.b;
    }

    public final long getDisabledActiveTickColor-0d7_KjU() {
        return this.h;
    }

    public final long getDisabledActiveTrackColor-0d7_KjU() {
        return this.g;
    }

    public final long getDisabledInactiveTickColor-0d7_KjU() {
        return this.j;
    }

    public final long getDisabledInactiveTrackColor-0d7_KjU() {
        return this.i;
    }

    public final long getDisabledThumbColor-0d7_KjU() {
        return this.f;
    }

    public final long getInactiveTickColor-0d7_KjU() {
        return this.e;
    }

    public final long getInactiveTrackColor-0d7_KjU() {
        return this.d;
    }

    public final long getThumbColor-0d7_KjU() {
        return this.a;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.j) + j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(j0.d(b0.hashCode-impl(this.a) * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F, this.e), 0x1F, this.f), 0x1F, this.g), 0x1F, this.h), 0x1F, this.i);
    }

    // 去混淆评级： 低(20)
    public final long thumbColor-vNxB06k$material3_release(boolean z) {
        return z ? this.a : this.f;
    }

    public final long tickColor-WaAFU9c$material3_release(boolean z, boolean z1) {
        if(z) {
            return z1 ? this.c : this.e;
        }
        return z1 ? this.h : this.j;
    }

    public final long trackColor-WaAFU9c$material3_release(boolean z, boolean z1) {
        if(z) {
            return z1 ? this.b : this.d;
        }
        return z1 ? this.g : this.i;
    }
}

