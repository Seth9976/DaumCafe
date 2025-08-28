package androidx.compose.material3;

import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class a1 {
    public static final int $stable;
    public final long a;
    public final long b;
    public final long c;
    public final long d;
    public final long e;
    public final long f;

    public a1(long v, long v1, long v2, long v3, long v4, long v5, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
        this.e = v4;
        this.f = v5;
    }

    public final a1 copy-tNS2XkQ(long v, long v1, long v2, long v3, long v4, long v5) {
        long v6 = v == 16L ? this.a : v;
        long v7 = v1 == 16L ? this.b : v1;
        long v8 = v2 == 16L ? this.c : v2;
        long v9 = v3 == 16L ? this.d : v3;
        long v10 = v4 == 16L ? this.e : v4;
        return v5 == 16L ? new a1(v6, v7, v8, v9, v10, this.f, null) : new a1(v6, v7, v8, v9, v10, v5, null);
    }

    public static a1 copy-tNS2XkQ$default(a1 a10, long v, long v1, long v2, long v3, long v4, long v5, int v6, Object object0) {
        long v7 = (v6 & 1) == 0 ? v : a10.a;
        long v8 = (v6 & 2) == 0 ? v1 : a10.b;
        long v9 = (v6 & 4) == 0 ? v2 : a10.c;
        long v10 = (v6 & 8) == 0 ? v3 : a10.d;
        long v11 = (v6 & 16) == 0 ? v4 : a10.e;
        return (v6 & 0x20) == 0 ? a10.copy-tNS2XkQ(v7, v8, v9, v10, v11, v5) : a10.copy-tNS2XkQ(v7, v8, v9, v10, v11, a10.f);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof a1) || !b0.equals-impl0(this.a, ((a1)object0).a)) {
            return false;
        }
        if(!b0.equals-impl0(this.b, ((a1)object0).b)) {
            return false;
        }
        if(!b0.equals-impl0(this.c, ((a1)object0).c)) {
            return false;
        }
        if(!b0.equals-impl0(this.d, ((a1)object0).d)) {
            return false;
        }
        return b0.equals-impl0(this.e, ((a1)object0).e) ? b0.equals-impl0(this.f, ((a1)object0).f) : false;
    }

    public final long getDisabledLeadingIconColor-0d7_KjU() {
        return this.e;
    }

    public final long getDisabledTextColor-0d7_KjU() {
        return this.d;
    }

    public final long getDisabledTrailingIconColor-0d7_KjU() {
        return this.f;
    }

    public final long getLeadingIconColor-0d7_KjU() {
        return this.b;
    }

    public final long getTextColor-0d7_KjU() {
        return this.a;
    }

    public final long getTrailingIconColor-0d7_KjU() {
        return this.c;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.f) + j0.d(j0.d(j0.d(j0.d(b0.hashCode-impl(this.a) * 0x1F, 0x1F, this.b), 0x1F, this.c), 0x1F, this.d), 0x1F, this.e);
    }

    // 去混淆评级： 低(20)
    public final long leadingIconColor-vNxB06k$material3_release(boolean z) {
        return z ? this.b : this.e;
    }

    // 去混淆评级： 低(20)
    public final long textColor-vNxB06k$material3_release(boolean z) {
        return z ? this.a : this.d;
    }

    // 去混淆评级： 低(20)
    public final long trailingIconColor-vNxB06k$material3_release(boolean z) {
        return z ? this.c : this.f;
    }
}

