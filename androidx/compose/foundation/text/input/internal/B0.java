package androidx.compose.foundation.text.input.internal;

import androidx.compose.ui.text.h0;
import androidx.compose.ui.text.i0;

public final class b0 {
    public static final int $stable = 8;
    public int[] a;
    public int b;

    public b0() {
        super();
        this.a = d0.constructor-impl(10);
    }

    public final long a(int v, boolean z) {
        int[] arr_v = this.a;
        int v1 = this.b;
        if(v1 >= 0) {
            if(!z) {
                int v2 = v1 - 1;
                int v3 = v;
                while(-1 < v2) {
                    int v4 = arr_v[v2 * 3];
                    int v5 = arr_v[v2 * 3 + 1];
                    int v6 = arr_v[v2 * 3 + 2];
                    long v7 = b0.b(v, v4, v5, v6, false);
                    long v8 = b0.b(v3, v4, v5, v6, false);
                    v = Math.min(h0.getStart-impl(v7), h0.getStart-impl(v8));
                    v3 = Math.max(h0.getEnd-impl(v7), h0.getEnd-impl(v8));
                    --v2;
                }
                return i0.TextRange(v, v3);
            }
            int v10 = v;
            for(int v9 = 0; v9 < v1; ++v9) {
                int v11 = arr_v[v9 * 3];
                int v12 = arr_v[v9 * 3 + 1];
                int v13 = arr_v[v9 * 3 + 2];
                long v14 = b0.b(v, v11, v12, v13, true);
                long v15 = b0.b(v10, v11, v12, v13, true);
                v = Math.min(h0.getStart-impl(v14), h0.getStart-impl(v15));
                v10 = Math.max(h0.getEnd-impl(v14), h0.getEnd-impl(v15));
            }
            return i0.TextRange(v, v10);
        }
        return i0.TextRange(v, v);
    }

    public static long b(int v, int v1, int v2, int v3, boolean z) {
        int v4 = z ? v2 : v3;
        if(z) {
            v2 = v3;
        }
        if(v < v1) {
            return i0.TextRange(v);
        }
        if(v == v1) {
            return v4 == 0 ? i0.TextRange(v1, v2 + v1) : i0.TextRange(v1);
        }
        if(v < v1 + v4) {
            return v2 == 0 ? i0.TextRange(v1) : i0.TextRange(v1, v2 + v1);
        }
        return i0.TextRange(v - v4 + v2);
    }

    public final long mapFromDest--jx7JFs(int v) {
        return this.a(v, false);
    }

    public final long mapFromSource--jx7JFs(int v) {
        return this.a(v, true);
    }

    public final void recordEditOperation(int v, int v1, int v2) {
        if(v2 < 0) {
            throw new IllegalArgumentException(("Expected newLen to be ≥ 0, was " + v2).toString());
        }
        int v3 = Math.min(v, v1);
        int v4 = Math.max(v3, v1) - v3;
        if(v4 < 2 && v4 == v2) {
            return;
        }
        int v5 = this.b + 1;
        if(v5 > d0.getSize-impl(this.a)) {
            this.a = d0.copyOf-pSmdads(this.a, Math.max(v5 * 2, d0.getSize-impl(this.a) * 2));
        }
        d0.set-impl(this.a, this.b, v3, v4, v2);
        this.b = v5;
    }
}

