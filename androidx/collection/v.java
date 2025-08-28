package androidx.collection;

import A.d;
import B.e;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class V extends E {
    public int a;

    public V() {
        this(0, 1, null);
    }

    public V(int v) {
        super(null);
        if(v < 0) {
            d.throwIllegalArgumentException("Capacity must be a positive value.");
        }
        this.c(x0.unloadedCapacity(v));
    }

    public V(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 6;
        }
        this(v);
    }

    public final int a(long v) {
        int v12;
        int v1 = Long.hashCode(v);
        int v2 = v1 * 0xCC9E2D51 ^ v1 * 0xCC9E2D51 << 16;
        int v3 = this._capacity;
        int v4 = v2 >>> 7 & v3;
        int v5 = 0;
        while(true) {
            int v6 = (v4 & 7) << 3;
            long v7 = this.metadata[(v4 >> 3) + 1] << 0x40 - v6 & -((long)v6) >> 0x3F | this.metadata[v4 >> 3] >>> v6;
            long v8 = v7 ^ ((long)(v2 & 0x7F)) * 0x101010101010101L;
            for(long v9 = ~v8 & v8 - 0x101010101010101L & 0x8080808080808080L; v9 != 0L; v9 &= v9 - 1L) {
                int v10 = v4 + (Long.numberOfTrailingZeros(v9) >> 3) & v3;
                if(this.elements[v10] == v) {
                    return v10;
                }
            }
            if(Long.compare(~v7 << 6 & v7 & 0x8080808080808080L, 0L) != 0) {
                int v11 = this.b(v2 >>> 7);
                if(this.a == 0 && (this.metadata[v11 >> 3] >> ((v11 & 7) << 3) & 0xFFL) != 0xFEL) {
                    if(this._capacity <= 8 || Long.compareUnsigned(e.e(this._size, 0x20L), e.e(this._capacity, 25L)) > 0) {
                        v12 = 0;
                        this.e(x0.nextCapacity(this._capacity));
                    }
                    else {
                        long[] arr_v = this.metadata;
                        int v13 = this._capacity;
                        long[] arr_v1 = this.elements;
                        x0.convertMetadataForCleanup(arr_v, v13);
                        int v15 = -1;
                        for(int v14 = 0; v14 != v13; ++v14) {
                            int v16 = (v14 & 7) << 3;
                            long v17 = arr_v[v14 >> 3] >> v16 & 0xFFL;
                            if(v17 == 0x80L) {
                                v15 = v14;
                            }
                            else if(v17 == 0xFEL) {
                                int v18 = Long.hashCode(arr_v1[v14]);
                                int v19 = v18 * 0xCC9E2D51 ^ v18 * 0xCC9E2D51 << 16;
                                int v20 = this.b(v19 >>> 7);
                                int v21 = v19 >>> 7 & v13;
                                if((v20 - v21 & v13) / 8 == (v14 - v21 & v13) / 8) {
                                    arr_v[v14 >> 3] = arr_v[v14 >> 3] & ~(0xFFL << v16) | ((long)(v19 & 0x7F)) << v16;
                                    int v22 = b0.getLastIndex(arr_v);
                                    arr_v[v22] = arr_v[0] & 0xFFFFFFFFFFFFFFL | 0x8000000000000000L;
                                }
                                else {
                                    long v23 = arr_v[v20 >> 3];
                                    int v24 = (v20 & 7) << 3;
                                    if((v23 >> v24 & 0xFFL) == 0x80L) {
                                        arr_v[v20 >> 3] = v23 & ~(0xFFL << v24) | ((long)(v19 & 0x7F)) << v24;
                                        arr_v[v14 >> 3] = arr_v[v14 >> 3] & ~(0xFFL << v16) | 0x80L << v16;
                                        arr_v1[v20] = arr_v1[v14];
                                        arr_v1[v14] = 0L;
                                        v15 = v14;
                                    }
                                    else {
                                        arr_v[v20 >> 3] = ((long)(v19 & 0x7F)) << v24 | v23 & ~(0xFFL << v24);
                                        if(v15 == -1) {
                                            v15 = x0.findEmptySlot(arr_v, v14 + 1, v13);
                                        }
                                        arr_v1[v15] = arr_v1[v20];
                                        arr_v1[v20] = arr_v1[v14];
                                        arr_v1[v14] = arr_v1[v15];
                                        --v14;
                                    }
                                    int v25 = b0.getLastIndex(arr_v);
                                    arr_v[v25] = arr_v[0] & 0xFFFFFFFFFFFFFFL | 0x8000000000000000L;
                                }
                            }
                        }
                        v12 = 0;
                        this.a = x0.loadedCapacity(this.getCapacity()) - this._size;
                    }
                    v11 = this.b(v2 >>> 7);
                }
                else {
                    v12 = 0;
                }
                ++this._size;
                int v26 = this.a;
                long[] arr_v2 = this.metadata;
                long v27 = arr_v2[v11 >> 3];
                int v28 = (v11 & 7) << 3;
                if((v27 >> v28 & 0xFFL) == 0x80L) {
                    v12 = 1;
                }
                this.a = v26 - v12;
                int v29 = this._capacity;
                long v30 = ((long)(v2 & 0x7F)) << v28 | ~(0xFFL << v28) & v27;
                arr_v2[v11 >> 3] = v30;
                arr_v2[(v11 - 7 & v29) + (v29 & 7) >> 3] = v30;
                return v11;
            }
            v5 += 8;
            v4 = v4 + v5 & v3;
        }
    }

    public final boolean add(long v) {
        int v1 = this._size;
        this.elements[this.a(v)] = v;
        return this._size != v1;
    }

    public final boolean addAll(E e0) {
        A.checkNotNullParameter(e0, "elements");
        int v = this._size;
        this.plusAssign(e0);
        return v != this._size;
    }

    public final boolean addAll(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "elements");
        int v = this._size;
        this.plusAssign(arr_v);
        return v != this._size;
    }

    public final int b(int v) {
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
        this.elements = new long[v1];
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
        --this._size;
        long[] arr_v = this.metadata;
        int v1 = this._capacity;
        int v2 = (v & 7) << 3;
        long v3 = arr_v[v >> 3] & ~(0xFFL << v2) | 0xFEL << v2;
        arr_v[v >> 3] = v3;
        arr_v[(v - 7 & v1) + (v1 & 7) >> 3] = v3;
    }

    public final void e(int v) {
        long[] arr_v = this.metadata;
        long[] arr_v1 = this.elements;
        int v1 = this._capacity;
        this.c(v);
        long[] arr_v2 = this.metadata;
        long[] arr_v3 = this.elements;
        int v2 = this._capacity;
        for(int v3 = 0; v3 < v1; ++v3) {
            if((arr_v[v3 >> 3] >> ((v3 & 7) << 3) & 0xFFL) < 0x80L) {
                long v4 = arr_v1[v3];
                int v5 = Long.hashCode(v4);
                int v6 = v5 * 0xCC9E2D51 ^ v5 * 0xCC9E2D51 << 16;
                int v7 = this.b(v6 >>> 7);
                int v8 = (v7 & 7) << 3;
                long v9 = arr_v2[v7 >> 3] & ~(0xFFL << v8) | ((long)(v6 & 0x7F)) << v8;
                arr_v2[v7 >> 3] = v9;
                arr_v2[(v7 - 7 & v2) + (v2 & 7) >> 3] = v9;
                arr_v3[v7] = v4;
            }
        }
    }

    public final void minusAssign(long v) {
        int v11;
        int v1 = Long.hashCode(v);
        int v2 = v1 * 0xCC9E2D51 ^ v1 * 0xCC9E2D51 << 16;
        int v3 = this._capacity;
        int v4 = v2 >>> 7 & v3;
        int v5 = 0;
        while(true) {
            int v6 = (v4 & 7) << 3;
            long v7 = this.metadata[(v4 >> 3) + 1] << 0x40 - v6 & -((long)v6) >> 0x3F | this.metadata[v4 >> 3] >>> v6;
            long v8 = ((long)(v2 & 0x7F)) * 0x101010101010101L ^ v7;
            long v9 = ~v8 & v8 - 0x101010101010101L & 0x8080808080808080L;
            while(v9 != 0L) {
                int v10 = (Long.numberOfTrailingZeros(v9) >> 3) + v4 & v3;
                if(this.elements[v10] == v) {
                    v11 = v10;
                    goto label_18;
                }
                v9 &= v9 - 1L;
            }
            if((v7 & ~v7 << 6 & 0x8080808080808080L) == 0L) {
                goto label_21;
            }
            else {
                v11 = -1;
            }
        label_18:
            if(v11 >= 0) {
                this.d(v11);
            }
            return;
        label_21:
            v5 += 8;
            v4 = v4 + v5 & v3;
        }
    }

    public final void minusAssign(E e0) {
        A.checkNotNullParameter(e0, "elements");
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
                            this.minusAssign(arr_v[(v1 << 3) + v4]);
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
        A.checkNotNullParameter(arr_v, "elements");
        for(int v = 0; v < arr_v.length; ++v) {
            this.minusAssign(arr_v[v]);
        }
    }

    public final void plusAssign(long v) {
        this.elements[this.a(v)] = v;
    }

    public final void plusAssign(E e0) {
        A.checkNotNullParameter(e0, "elements");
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
                            this.plusAssign(arr_v[(v1 << 3) + v4]);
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

    public final void plusAssign(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "elements");
        for(int v = 0; v < arr_v.length; ++v) {
            this.plusAssign(arr_v[v]);
        }
    }

    public final boolean remove(long v) {
        int v11;
        int v1 = Long.hashCode(v);
        int v2 = v1 * 0xCC9E2D51 ^ v1 * 0xCC9E2D51 << 16;
        int v3 = this._capacity;
        int v4 = v2 >>> 7 & v3;
        boolean z = false;
        int v5 = 0;
        while(true) {
            int v6 = (v4 & 7) << 3;
            long v7 = this.metadata[(v4 >> 3) + 1] << 0x40 - v6 & -((long)v6) >> 0x3F | this.metadata[v4 >> 3] >>> v6;
            long v8 = ((long)(v2 & 0x7F)) * 0x101010101010101L ^ v7;
            long v9 = ~v8 & v8 - 0x101010101010101L & 0x8080808080808080L;
            while(v9 != 0L) {
                int v10 = (Long.numberOfTrailingZeros(v9) >> 3) + v4 & v3;
                if(this.elements[v10] == v) {
                    v11 = v10;
                    goto label_19;
                }
                v9 &= v9 - 1L;
            }
            if((v7 & ~v7 << 6 & 0x8080808080808080L) == 0L) {
                goto label_23;
            }
            else {
                v11 = -1;
            }
        label_19:
            if(v11 >= 0) {
                z = true;
                this.d(v11);
            }
            return z;
        label_23:
            v5 += 8;
            v4 = v4 + v5 & v3;
        }
    }

    public final boolean removeAll(E e0) {
        A.checkNotNullParameter(e0, "elements");
        int v = this._size;
        this.minusAssign(e0);
        return v != this._size;
    }

    public final boolean removeAll(long[] arr_v) {
        A.checkNotNullParameter(arr_v, "elements");
        int v = this._size;
        this.minusAssign(arr_v);
        return v != this._size;
    }

    public final int trim() {
        int v = this._capacity;
        int v1 = x0.normalizeCapacity(x0.unloadedCapacity(this._size));
        if(v1 < v) {
            this.e(v1);
            return v - this._capacity;
        }
        return 0;
    }
}

