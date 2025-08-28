package androidx.collection;

import A.d;
import B.e;
import U7.a;
import U7.p;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class O extends r {
    public int a;

    public O() {
        this(0, 1, null);
    }

    public O(int v) {
        super(null);
        if(v < 0) {
            d.throwIllegalArgumentException("Capacity must be a positive value.");
        }
        this.c(x0.unloadedCapacity(v));
    }

    public O(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 6;
        }
        this(v);
    }

    public final int a(int v) {
        long v6;
        int v1 = this._capacity;
        int v2 = v & v1;
        int v3 = 0;
        while(true) {
            int v4 = (v2 & 7) << 3;
            long v5 = this.metadata[(v2 >> 3) + 1] << 0x40 - v4 & -((long)v4) >> 0x3F | this.metadata[v2 >> 3] >>> v4;
            v6 = v5 & ~v5 << 7 & 0x8080808080808080L;
            if(v6 != 0L) {
                break;
            }
            v3 += 8;
            v2 = v2 + v3 & v1;
        }
        return v2 + (Long.numberOfTrailingZeros(v6) >> 3) & v1;
    }

    public final int b(int v) {
        int v13;
        long v12;
        int v28;
        int[] arr_v3;
        long v27;
        int v1 = v * 0xCC9E2D51 ^ v * 0xCC9E2D51 << 16;
        int v2 = this._capacity;
        int v3 = v1 >>> 7 & v2;
        int v4 = 0;
        while(true) {
            int v5 = (v3 & 7) << 3;
            long v6 = this.metadata[(v3 >> 3) + 1] << 0x40 - v5 & -((long)v5) >> 0x3F | this.metadata[v3 >> 3] >>> v5;
            long v7 = (long)(v1 & 0x7F);
            long v8 = v6 ^ v7 * 0x101010101010101L;
            for(long v9 = ~v8 & v8 - 0x101010101010101L & 0x8080808080808080L; v9 != 0L; v9 &= v9 - 1L) {
                int v10 = v3 + (Long.numberOfTrailingZeros(v9) >> 3) & v2;
                if(this.keys[v10] == v) {
                    return v10;
                }
            }
            if(Long.compare(~v6 << 6 & v6 & 0x8080808080808080L, 0L) != 0) {
                int v11 = this.a(v1 >>> 7);
                if(this.a == 0 && (this.metadata[v11 >> 3] >> ((v11 & 7) << 3) & 0xFFL) != 0xFEL) {
                    if(this._capacity <= 8 || Long.compareUnsigned(e.e(this._size, 0x20L), e.e(this._capacity, 25L)) > 0) {
                        v12 = v7;
                        v13 = 0;
                        this.d(x0.nextCapacity(this._capacity));
                    }
                    else {
                        long[] arr_v = this.metadata;
                        int v14 = this._capacity;
                        int[] arr_v1 = this.keys;
                        int[] arr_v2 = this.values;
                        x0.convertMetadataForCleanup(arr_v, v14);
                        int v15 = 0;
                        int v16 = -1;
                        while(v15 != v14) {
                            int v17 = (v15 & 7) << 3;
                            long v18 = arr_v[v15 >> 3] >> v17 & 0xFFL;
                            if(v18 == 0x80L) {
                                v16 = v15;
                                ++v15;
                            }
                            else if(v18 == 0xFEL) {
                                int v19 = arr_v1[v15];
                                int v20 = v19 * 0xCC9E2D51 ^ v19 * 0xCC9E2D51 << 16;
                                int v21 = this.a(v20 >>> 7);
                                int v22 = v20 >>> 7 & v14;
                                if((v21 - v22 & v14) / 8 == (v15 - v22 & v14) / 8) {
                                    arr_v[v15 >> 3] = arr_v[v15 >> 3] & ~(0xFFL << v17) | ((long)(v20 & 0x7F)) << v17;
                                    int v23 = b0.getLastIndex(arr_v);
                                    arr_v[v23] = arr_v[0] & 0xFFFFFFFFFFFFFFL | 0x8000000000000000L;
                                    ++v15;
                                }
                                else {
                                    int v24 = v15;
                                    long v25 = arr_v[v21 >> 3];
                                    int v26 = (v21 & 7) << 3;
                                    if((v25 >> v26 & 0xFFL) == 0x80L) {
                                        v27 = v7;
                                        arr_v3 = arr_v1;
                                        arr_v[v21 >> 3] = ~(0xFFL << v26) & v25 | ((long)(v20 & 0x7F)) << v26;
                                        arr_v[v15 >> 3] = arr_v[v15 >> 3] & ~(0xFFL << v17) | 0x80L << v17;
                                        arr_v3[v21] = arr_v3[v24];
                                        arr_v3[v24] = 0;
                                        arr_v2[v21] = arr_v2[v24];
                                        arr_v2[v24] = 0;
                                        v16 = v24;
                                        v28 = v14;
                                    }
                                    else {
                                        arr_v3 = arr_v1;
                                        v27 = v7;
                                        arr_v[v21 >> 3] = ((long)(v20 & 0x7F)) << v26 | ~(0xFFL << v26) & v25;
                                        if(v16 == -1) {
                                            v28 = v14;
                                            v16 = x0.findEmptySlot(arr_v, v24 + 1, v28);
                                        }
                                        else {
                                            v28 = v14;
                                        }
                                        arr_v3[v16] = arr_v3[v21];
                                        arr_v3[v21] = arr_v3[v24];
                                        arr_v3[v24] = arr_v3[v16];
                                        arr_v2[v16] = arr_v2[v21];
                                        arr_v2[v21] = arr_v2[v24];
                                        arr_v2[v24] = arr_v2[v16];
                                        --v24;
                                    }
                                    int v29 = b0.getLastIndex(arr_v);
                                    arr_v[v29] = arr_v[0] & 0xFFFFFFFFFFFFFFL | 0x8000000000000000L;
                                    v15 = v24 + 1;
                                    v14 = v28;
                                    v7 = v27;
                                    arr_v1 = arr_v3;
                                }
                            }
                            else {
                                ++v15;
                            }
                        }
                        v12 = v7;
                        v13 = 0;
                        this.a = x0.loadedCapacity(this.getCapacity()) - this._size;
                    }
                    v11 = this.a(v1 >>> 7);
                }
                else {
                    v12 = v7;
                    v13 = 0;
                }
                ++this._size;
                int v30 = this.a;
                long[] arr_v4 = this.metadata;
                long v31 = arr_v4[v11 >> 3];
                int v32 = (v11 & 7) << 3;
                if((v31 >> v32 & 0xFFL) == 0x80L) {
                    v13 = 1;
                }
                this.a = v30 - v13;
                int v33 = this._capacity;
                long v34 = v12 << v32 | ~(0xFFL << v32) & v31;
                arr_v4[v11 >> 3] = v34;
                arr_v4[(v11 - 7 & v33) + (v33 & 7) >> 3] = v34;
                return ~v11;
            }
            v4 += 8;
            v3 = v3 + v4 & v2;
        }
    }

    public final void c(int v) {
        long[] arr_v;
        int v1 = v <= 0 ? 0 : Math.max(7, x0.normalizeCapacity(v));
        this._capacity = v1;
        if(v1 == 0) {
            arr_v = x0.EmptyGroup;
        }
        else {
            arr_v = new long[(v1 + 15 & -8) >> 3];
            G.fill$default(arr_v, 0x8080808080808080L, 0, 0, 6, null);
        }
        this.metadata = arr_v;
        arr_v[v1 >> 3] |= 0xFFL << ((v1 & 7) << 3);
        this.a = x0.loadedCapacity(this.getCapacity()) - this._size;
        this.keys = new int[v1];
        this.values = new int[v1];
    }

    public final void clear() {
        this._size = 0;
        long[] arr_v = this.metadata;
        if(arr_v != x0.EmptyGroup) {
            G.fill$default(arr_v, 0x8080808080808080L, 0, 0, 6, null);
            int v = this._capacity >> 3;
            this.metadata[v] |= 0xFFL << ((this._capacity & 7) << 3);
        }
        this.a = x0.loadedCapacity(this.getCapacity()) - this._size;
    }

    public final void d(int v) {
        long[] arr_v = this.metadata;
        int[] arr_v1 = this.keys;
        int[] arr_v2 = this.values;
        int v1 = this._capacity;
        this.c(v);
        long[] arr_v3 = this.metadata;
        int[] arr_v4 = this.keys;
        int[] arr_v5 = this.values;
        int v2 = this._capacity;
        for(int v3 = 0; v3 < v1; ++v3) {
            if((arr_v[v3 >> 3] >> ((v3 & 7) << 3) & 0xFFL) < 0x80L) {
                int v4 = arr_v1[v3];
                int v5 = v4 * 0xCC9E2D51 ^ v4 * 0xCC9E2D51 << 16;
                int v6 = this.a(v5 >>> 7);
                int v7 = (v6 & 7) << 3;
                long v8 = arr_v3[v6 >> 3] & ~(0xFFL << v7) | ((long)(v5 & 0x7F)) << v7;
                arr_v3[v6 >> 3] = v8;
                arr_v3[(v6 - 7 & v2) + (v2 & 7) >> 3] = v8;
                arr_v4[v6] = v4;
                arr_v5[v6] = arr_v2[v3];
            }
        }
    }

    public final int getOrPut(int v, a a0) {
        A.checkNotNullParameter(a0, "defaultValue");
        int v1 = this.findKeyIndex(v);
        if(v1 < 0) {
            int v2 = ((Number)a0.invoke()).intValue();
            this.put(v, v2);
            return v2;
        }
        return this.values[v1];
    }

    public final void minusAssign(int v) {
        this.remove(v);
    }

    public final void minusAssign(t t0) {
        A.checkNotNullParameter(t0, "keys");
        int[] arr_v = t0.content;
        int v = t0._size;
        for(int v1 = 0; v1 < v; ++v1) {
            this.remove(arr_v[v1]);
        }
    }

    public final void minusAssign(x x0) {
        A.checkNotNullParameter(x0, "keys");
        int[] arr_v = x0.elements;
        long[] arr_v1 = x0.metadata;
        int v = arr_v1.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v1[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            this.remove(arr_v[(v1 << 3) + v4]);
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                        goto label_17;
                    }
                    break;
                }
            label_17:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
    }

    public final void minusAssign(int[] arr_v) {
        A.checkNotNullParameter(arr_v, "keys");
        for(int v = 0; v < arr_v.length; ++v) {
            this.remove(arr_v[v]);
        }
    }

    public final void plusAssign(r r0) {
        A.checkNotNullParameter(r0, "from");
        this.putAll(r0);
    }

    public final int put(int v, int v1, int v2) {
        int v3 = this.b(v);
        if(v3 < 0) {
            v3 = ~v3;
        }
        else {
            v2 = this.values[v3];
        }
        this.keys[v3] = v;
        this.values[v3] = v1;
        return v2;
    }

    public final void put(int v, int v1) {
        this.set(v, v1);
    }

    public final void putAll(r r0) {
        A.checkNotNullParameter(r0, "from");
        int[] arr_v = r0.keys;
        int[] arr_v1 = r0.values;
        long[] arr_v2 = r0.metadata;
        int v = arr_v2.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v2[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            int v5 = (v1 << 3) + v4;
                            this.set(arr_v[v5], arr_v1[v5]);
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                        goto label_19;
                    }
                    break;
                }
            label_19:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
    }

    public final void remove(int v) {
        int v1 = this.findKeyIndex(v);
        if(v1 >= 0) {
            this.removeValueAt(v1);
        }
    }

    public final boolean remove(int v, int v1) {
        int v2 = this.findKeyIndex(v);
        if(v2 >= 0 && this.values[v2] == v1) {
            this.removeValueAt(v2);
            return true;
        }
        return false;
    }

    public final void removeIf(p p0) {
        A.checkNotNullParameter(p0, "predicate");
        long[] arr_v = this.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            int v5 = (v1 << 3) + v4;
                            if(((Boolean)p0.invoke(((int)this.keys[v5]), ((int)this.values[v5]))).booleanValue()) {
                                this.removeValueAt(v5);
                            }
                        }
                        v2 >>= 8;
                    }
                    if(v3 == 8) {
                        goto label_18;
                    }
                    break;
                }
            label_18:
                if(v1 == v) {
                    break;
                }
                ++v1;
            }
        }
    }

    public final void removeValueAt(int v) {
        --this._size;
        long[] arr_v = this.metadata;
        int v1 = this._capacity;
        int v2 = (v & 7) << 3;
        long v3 = arr_v[v >> 3] & ~(0xFFL << v2) | 0xFEL << v2;
        arr_v[v >> 3] = v3;
        arr_v[(v - 7 & v1) + (v1 & 7) >> 3] = v3;
    }

    public final void set(int v, int v1) {
        int v2 = this.b(v);
        if(v2 < 0) {
            v2 = ~v2;
        }
        this.keys[v2] = v;
        this.values[v2] = v1;
    }

    public final int trim() {
        int v = this._capacity;
        int v1 = x0.normalizeCapacity(x0.unloadedCapacity(this._size));
        if(v1 < v) {
            this.d(v1);
            return v - this._capacity;
        }
        return 0;
    }
}

