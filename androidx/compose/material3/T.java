package androidx.compose.material3;

import androidx.compose.animation.j0;
import androidx.compose.ui.graphics.b0;
import kotlin.jvm.internal.s;

public final class t {
    public static final int $stable;
    public final long a;
    public final long b;
    public final long c;
    public final long d;

    public t(long v, long v1, long v2, long v3, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = v2;
        this.d = v3;
    }

    // 去混淆评级： 低(20)
    public final long containerColor-vNxB06k$material3_release(boolean z) {
        return z ? this.a : this.c;
    }

    // 去混淆评级： 低(20)
    public final long contentColor-vNxB06k$material3_release(boolean z) {
        return z ? this.b : this.d;
    }

    public final t copy-jRlVdoo(long v, long v1, long v2, long v3) {
        long v4 = v == 16L ? this.a : v;
        long v5 = v1 == 16L ? this.b : v1;
        long v6 = v2 == 16L ? this.c : v2;
        return v3 == 16L ? new t(v4, v5, v6, this.d, null) : new t(v4, v5, v6, v3, null);
    }

    public static t copy-jRlVdoo$default(t t0, long v, long v1, long v2, long v3, int v4, Object object0) {
        long v5 = (v4 & 1) == 0 ? v : t0.a;
        long v6 = (v4 & 2) == 0 ? v1 : t0.b;
        long v7 = (v4 & 4) == 0 ? v2 : t0.c;
        return (v4 & 8) == 0 ? t0.copy-jRlVdoo(v5, v6, v7, v3) : t0.copy-jRlVdoo(v5, v6, v7, t0.d);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(object0 == null || !(object0 instanceof t) || !b0.equals-impl0(this.a, ((t)object0).a)) {
            return false;
        }
        if(!b0.equals-impl0(this.b, ((t)object0).b)) {
            return false;
        }
        return b0.equals-impl0(this.c, ((t)object0).c) ? b0.equals-impl0(this.d, ((t)object0).d) : false;
    }

    public final long getContainerColor-0d7_KjU() {
        return this.a;
    }

    public final long getContentColor-0d7_KjU() {
        return this.b;
    }

    public final long getDisabledContainerColor-0d7_KjU() {
        return this.c;
    }

    public final long getDisabledContentColor-0d7_KjU() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.d) + j0.d(j0.d(b0.hashCode-impl(this.a) * 0x1F, 0x1F, this.b), 0x1F, this.c);
    }
}

