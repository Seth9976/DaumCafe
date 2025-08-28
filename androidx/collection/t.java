package androidx.collection;

import A.d;
import B.e;
import U7.a;
import U7.p;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class T extends z {
    public int a;

    public T() {
        this(0, 1, null);
    }

    public T(int v) {
        super(null);
        if(v < 0) {
            d.throwIllegalArgumentException("Capacity must be a positive value.");
        }
        this.c(x0.unloadedCapacity(v));
    }

    public T(int v, int v1, s s0) {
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

    public final int b(long v) {
        int v1 = Long.hashCode(v);
        int v2 = v1 * 0xCC9E2D51 ^ v1 * 0xCC9E2D51 << 16;
        int v3 = this._capacity;
        int v4 = v2 >>> 7 & v3;
        for(int v5 = 0; true; v5 += 8) {
            int v6 = (v4 & 7) << 3;
            long v7 = this.metadata[(v4 >> 3) + 1] << 0x40 - v6 & -((long)v6) >> 0x3F | this.metadata[v4 >> 3] >>> v6;
            long v8 = v7 ^ ((long)(v2 & 0x7F)) * 0x101010101010101L;
            for(long v9 = ~v8 & v8 - 0x101010101010101L & 0x8080808080808080L; v9 != 0L; v9 &= v9 - 1L) {
                int v10 = v4 + (Long.numberOfTrailingZeros(v9) >> 3) & v3;
                if(this.keys[v10] == v) {
                    return v10;
                }
            }
            if(Long.compare(~v7 << 6 & v7 & 0x8080808080808080L, 0L) != 0) {
                int v11 = this.a(v2 >>> 7);
                if(this.a == 0 && (this.metadata[v11 >> 3] >> ((v11 & 7) << 3) & 0xFFL) != 0xFEL) {
                    if(this._capacity <= 8 || Long.compareUnsigned(e.e(this._size, 0x20L), e.e(this._capacity, 25L)) > 0) {
                        this.d(x0.nextCapacity(this._capacity));
                    }
                    else {
                        long[] arr_v = this.metadata;
                        int v12 = this._capacity;
                        long[] arr_v1 = this.keys;
                        int[] arr_v2 = this.values;
                        x0.convertMetadataForCleanup(arr_v, v12);
                        int v13 = -1;
                        int v14 = 0;
                        while(v14 != v12) {
                            int v15 = (v14 & 7) << 3;
                            long v16 = arr_v[v14 >> 3] >> v15 & 0xFFL;
                            if(v16 == 0x80L) {
                                int v17 = v14;
                                ++v14;
                                v13 = v17;
                            }
                            else {
                                if(v16 == 0xFEL) {
                                    int v18 = Long.hashCode(arr_v1[v14]);
                                    int v19 = v18 * 0xCC9E2D51 ^ v18 * 0xCC9E2D51 << 16;
                                    int v20 = this.a(v19 >>> 7);
                                    int v21 = v19 >>> 7 & v12;
                                    if((v20 - v21 & v12) / 8 == (v14 - v21 & v12) / 8) {
                                        arr_v[v14 >> 3] = arr_v[v14 >> 3] & ~(0xFFL << v15) | ((long)(v19 & 0x7F)) << v15;
                                        int v22 = b0.getLastIndex(arr_v);
                                        arr_v[v22] = arr_v[0] & 0xFFFFFFFFFFFFFFL | 0x8000000000000000L;
                                    }
                                    else {
                                        long v23 = arr_v[v20 >> 3];
                                        int v24 = (v20 & 7) << 3;
                                        if((v23 >> v24 & 0xFFL) == 0x80L) {
                                            arr_v[v20 >> 3] = v23 & ~(0xFFL << v24) | ((long)(v19 & 0x7F)) << v24;
                                            arr_v[v14 >> 3] = arr_v[v14 >> 3] & ~(0xFFL << v15) | 0x80L << v15;
                                            arr_v1[v20] = arr_v1[v14];
                                            arr_v1[v14] = 0L;
                                            arr_v2[v20] = arr_v2[v14];
                                            arr_v2[v14] = 0;
                                            v13 = v14;
                                        }
                                        else {
                                            arr_v[v20 >> 3] = ((long)(v19 & 0x7F)) << v24 | v23 & ~(0xFFL << v24);
                                            if(v13 == -1) {
                                                v13 = x0.findEmptySlot(arr_v, v14 + 1, v12);
                                            }
                                            arr_v1[v13] = arr_v1[v20];
                                            arr_v1[v20] = arr_v1[v14];
                                            arr_v1[v14] = arr_v1[v13];
                                            arr_v2[v13] = arr_v2[v20];
                                            arr_v2[v20] = arr_v2[v14];
                                            arr_v2[v14] = arr_v2[v13];
                                            --v14;
                                        }
                                        int v25 = b0.getLastIndex(arr_v);
                                        arr_v[v25] = arr_v[0] & 0xFFFFFFFFFFFFFFL | 0x8000000000000000L;
                                    }
                                }
                                ++v14;
                            }
                        }
                        this.a = x0.loadedCapacity(this.getCapacity()) - this._size;
                    }
                    v11 = this.a(v2 >>> 7);
                }
                int v26 = 1;
                ++this._size;
                int v27 = this.a;
                long[] arr_v3 = this.metadata;
                long v28 = arr_v3[v11 >> 3];
                int v29 = (v11 & 7) << 3;
                if((v28 >> v29 & 0xFFL) != 0x80L) {
                    v26 = 0;
                }
                this.a = v27 - v26;
                int v30 = this._capacity;
                long v31 = ~(0xFFL << v29) & v28 | ((long)(v2 & 0x7F)) << v29;
                arr_v3[v11 >> 3] = v31;
                arr_v3[(v11 - 7 & v30) + (v30 & 7) >> 3] = v31;
                return ~v11;
            }
            v4 = v4 + (v5 + 8) & v3;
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
        this.keys = new long[v1];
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
        long[] arr_v1 = this.keys;
        int[] arr_v2 = this.values;
        int v1 = this._capacity;
        this.c(v);
        long[] arr_v3 = this.metadata;
        long[] arr_v4 = this.keys;
        int[] arr_v5 = this.values;
        int v2 = this._capacity;
        for(int v3 = 0; v3 < v1; ++v3) {
            if((arr_v[v3 >> 3] >> ((v3 & 7) << 3) & 0xFFL) < 0x80L) {
                long v4 = arr_v1[v3];
                int v5 = Long.hashCode(v4);
                int v6 = v5 * 0xCC9E2D51 ^ v5 * 0xCC9E2D51 << 16;
                int v7 = this.a(v6 >>> 7);
                int v8 = (v7 & 7) << 3;
                long v9 = arr_v3[v7 >> 3] & ~(0xFFL << v8) | ((long)(v6 & 0x7F)) << v8;
                arr_v3[v7 >> 3] = v9;
                arr_v3[(v7 - 7 & v2) + (v2 & 7) >> 3] = v9;
                arr_v4[v7] = v4;
                arr_v5[v7] = arr_v2[v3];
            }
        }
    }

    public final int getOrPut(long v, a a0) {
        A.checkNotNullParameter(a0, "defaultValue");
        int v1 = this.findKeyIndex(v);
        if(v1 < 0) {
            int v2 = ((Number)a0.invoke()).intValue();
            this.put(v, v2);
            return v2;
        }
        return this.values[v1];
    }

    public final void minusAssign(long v) {
        this.remove(v);
    }

    public final void minusAssign(B b0) {
        A.checkNotNullParameter(b0, "keys");
        long[] arr_v = b0.content;
        int v = b0._size;
        for(int v1 = 0; v1 < v; ++v1) {
            this.remove(arr_v[v1]);
        }
    }

    public final void minusAssign(E e0) {
        A.checkNotNullParameter(e0, "keys");
        long[] arr_v = e0.elements;
        long[] arr_v1 = e0.metadata;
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

    public final void minusAssign(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "keys");
        for(int v = 0; v < arr_v.length; ++v) {
            this.remove(arr_v[v]);
        }
    }

    public final void plusAssign(z z0) {
        A.checkNotNullParameter(z0, "from");
        this.putAll(z0);
    }

    public final int put(long v, int v1, int v2) {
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

    public final void put(long v, int v1) {
        this.set(v, v1);
    }

    public final void putAll(z z0) {
        A.checkNotNullParameter(z0, "from");
        long[] arr_v = z0.keys;
        int[] arr_v1 = z0.values;
        long[] arr_v2 = z0.metadata;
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

    public final void remove(long v) {
        int v1 = this.findKeyIndex(v);
        if(v1 >= 0) {
            this.removeValueAt(v1);
        }
    }

    public final boolean remove(long v, int v1) {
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
                            if(((Boolean)p0.invoke(((long)this.keys[v5]), ((int)this.values[v5]))).booleanValue()) {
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

    public final void set(long v, int v1) {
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

