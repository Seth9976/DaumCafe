package androidx.compose.runtime;

import java.util.Arrays;
import kotlin.jvm.internal.A;

public final class g {
    public static final int $stable = 8;
    public long a;
    public long b;
    public long[] c;

    public g() {
        super();
    }

    public final boolean get(int v) {
        if(v < 0 || v >= this.getSize()) {
            throw new IllegalStateException(("Index " + v + " out of bound").toString());
        }
        if(v < 0x40) {
            return (1L << v & this.a) != 0L;
        }
        if(v < 0x80) {
            return (1L << v - 0x40 & this.b) != 0L;
        }
        long[] arr_v = this.c;
        if(arr_v == null) {
            return false;
        }
        int v1 = v / 0x40 - 2;
        return v1 < arr_v.length ? (1L << v % 0x40 & arr_v[v1]) != 0L : false;
    }

    public final int getSize() {
        return this.c == null ? 0x80 : (this.c.length + 2) * 0x40;
    }

    public final int nextClear(int v) {
        int v1 = this.getSize();
        while(v < v1) {
            if(!this.get(v)) {
                return v;
            }
            ++v;
        }
        return 0x7FFFFFFF;
    }

    public final int nextSet(int v) {
        int v1 = this.getSize();
        while(v < v1) {
            if(this.get(v)) {
                return v;
            }
            ++v;
        }
        return 0x7FFFFFFF;
    }

    public final void set(int v, boolean z) {
        if(v < 0x40) {
            this.a = z ? this.a | 1L << v : this.a & ~(1L << v);
            return;
        }
        if(v < 0x80) {
            long v1 = 1L << v - 0x40;
            this.b = z ? this.b | v1 : this.b & ~v1;
            return;
        }
        int v2 = v / 0x40 - 2;
        long v3 = 1L << v % 0x40;
        long[] arr_v = this.c;
        if(arr_v == null) {
            arr_v = new long[v / 0x40 - 1];
            this.c = arr_v;
        }
        if(v2 >= arr_v.length) {
            arr_v = Arrays.copyOf(arr_v, v / 0x40 - 1);
            A.checkNotNullExpressionValue(arr_v, "copyOf(this, newSize)");
            this.c = arr_v;
        }
        long v4 = arr_v[v2];
        arr_v[v2] = z ? v3 | v4 : ~v3 & v4;
    }

    public final void setRange(int v, int v1) {
        while(v < v1) {
            this.set(v, true);
            ++v;
        }
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder("BitVector [");
        int v = this.getSize();
        boolean z = true;
        for(int v1 = 0; v1 < v; ++v1) {
            if(this.get(v1)) {
                if(!z) {
                    stringBuilder0.append(", ");
                }
                stringBuilder0.append(v1);
                z = false;
            }
        }
        stringBuilder0.append(']');
        String s = stringBuilder0.toString();
        A.checkNotNullExpressionValue(s, "StringBuilder().apply(builderAction).toString()");
        return s;
    }
}

