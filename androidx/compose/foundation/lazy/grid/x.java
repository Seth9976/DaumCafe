package androidx.compose.foundation.lazy.grid;

import Z7.B;
import java.util.List;

public final class x {
    public static final int $stable = 8;
    public final int a;
    public final v[] b;
    public final D c;
    public final List d;
    public final boolean e;
    public final int f;
    public final int g;
    public final int h;

    public x(int v, v[] arr_v, D d0, List list0, boolean z, int v1) {
        super();
        this.a = v;
        this.b = arr_v;
        this.c = d0;
        this.d = list0;
        this.e = z;
        this.f = v1;
        int v3 = 0;
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            v3 = Math.max(v3, arr_v[v2].getMainAxisSize());
        }
        this.g = v3;
        this.h = B.coerceAtLeast(v3 + this.f, 0);
    }

    public final int getIndex() {
        return this.a;
    }

    public final v[] getItems() {
        return this.b;
    }

    public final int getMainAxisSize() {
        return this.g;
    }

    public final int getMainAxisSizeWithSpacings() {
        return this.h;
    }

    public final boolean isEmpty() {
        return this.b.length == 0;
    }

    public final v[] position(int v, int v1, int v2) {
        v[] arr_v = this.b;
        int v3 = 0;
        int v5 = 0;
        for(int v4 = 0; v3 < arr_v.length; ++v4) {
            v v6 = arr_v[v3];
            int v7 = e.getCurrentLineSpan-impl(((e)this.d.get(v4)).unbox-impl());
            v6.position(v, this.c.getPositions()[v5], v1, v2, (this.e ? this.a : v5), (this.e ? v5 : this.a));
            v5 += v7;
            ++v3;
        }
        return arr_v;
    }
}

