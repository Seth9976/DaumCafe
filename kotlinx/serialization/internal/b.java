package kotlinx.serialization.internal;

import U7.p;
import kotlin.collections.b0;
import kotlinx.serialization.descriptors.r;

public final class B {
    public final r a;
    public final p b;
    public long c;
    public final long[] d;
    public static final long[] e;

    static {
        new A(null);
        B.e = new long[0];
    }

    public B(r r0, p p0) {
        kotlin.jvm.internal.A.checkNotNullParameter(r0, "descriptor");
        kotlin.jvm.internal.A.checkNotNullParameter(p0, "readIfAbsent");
        super();
        this.a = r0;
        this.b = p0;
        int v = r0.getElementsCount();
        long v1 = 0L;
        if(v <= 0x40) {
            if(v != 0x40) {
                v1 = -1L << v;
            }
            this.c = v1;
            this.d = B.e;
            return;
        }
        this.c = 0L;
        long[] arr_v = new long[v - 1 >>> 6];
        if((v & 0x3F) != 0) {
            arr_v[b0.getLastIndex(arr_v)] = -1L << v;
        }
        this.d = arr_v;
    }

    public final void mark(int v) {
        if(v < 0x40) {
            this.c |= 1L << v;
            return;
        }
        int v1 = (v >>> 6) - 1;
        this.d[v1] |= 1L << (v & 0x3F);
    }

    public final int nextUnmarkedIndex() {
        r r0 = this.a;
        int v = r0.getElementsCount();
        while(true) {
            long v1 = this.c;
            p p0 = this.b;
            if(Long.compare(v1, -1L) == 0) {
                break;
            }
            int v2 = Long.numberOfTrailingZeros(~v1);
            this.c |= 1L << v2;
            if(((Boolean)p0.invoke(r0, v2)).booleanValue()) {
                return v2;
            }
        }
        if(v > 0x40) {
            long[] arr_v = this.d;
            for(int v3 = 0; v3 < arr_v.length; ++v3) {
                int v4 = (v3 + 1) * 0x40;
                long v5 = arr_v[v3];
                while(v5 != -1L) {
                    int v6 = Long.numberOfTrailingZeros(~v5);
                    v5 |= 1L << v6;
                    int v7 = v6 + v4;
                    if(((Boolean)p0.invoke(r0, v7)).booleanValue()) {
                        arr_v[v3] = v5;
                        return v7;
                    }
                    if(false) {
                        break;
                    }
                }
                arr_v[v3] = -1L;
            }
        }
        return -1;
    }
}

