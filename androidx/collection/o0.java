package androidx.collection;

import A.d;
import B.e;
import U7.l;
import java.util.Set;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.sequences.t;

public final class o0 extends ScatterSet {
    public int a;

    public o0() {
        this(0, 1, null);
    }

    public o0(int v) {
        super(null);
        if(v < 0) {
            d.throwIllegalArgumentException("Capacity must be a positive value.");
        }
        this.c(x0.unloadedCapacity(v));
    }

    public o0(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 6;
        }
        this(v);
    }

    public final int a(Object object0) {
        int v = object0 == null ? 0 : object0.hashCode();
        int v1 = v * 0xCC9E2D51 ^ v * 0xCC9E2D51 << 16;
        int v2 = this._capacity;
        int v3 = v1 >>> 7 & v2;
        int v4 = 0;
        while(true) {
            int v5 = (v3 & 7) << 3;
            long v6 = this.metadata[(v3 >> 3) + 1] << 0x40 - v5 & -((long)v5) >> 0x3F | this.metadata[v3 >> 3] >>> v5;
            long v7 = v6 ^ ((long)(v1 & 0x7F)) * 0x101010101010101L;
            for(long v8 = ~v7 & v7 - 0x101010101010101L & 0x8080808080808080L; v8 != 0L; v8 &= v8 - 1L) {
                int v9 = v3 + (Long.numberOfTrailingZeros(v8) >> 3) & v2;
                if(A.areEqual(this.elements[v9], object0)) {
                    return v9;
                }
            }
            if((~v6 << 6 & v6 & 0x8080808080808080L) != 0L) {
                int v10 = this.b(v1 >>> 7);
                if(this.a == 0 && (this.metadata[v10 >> 3] >> ((v10 & 7) << 3) & 0xFFL) != 0xFEL) {
                    this.adjustStorage$collection();
                    v10 = this.b(v1 >>> 7);
                }
                ++this._size;
                int v11 = this.a;
                long[] arr_v = this.metadata;
                long v12 = arr_v[v10 >> 3];
                int v13 = (v10 & 7) << 3;
                this.a = v11 - ((v12 >> v13 & 0xFFL) == 0x80L ? 1 : 0);
                int v14 = this._capacity;
                long v15 = ~(0xFFL << v13) & v12 | ((long)(v1 & 0x7F)) << v13;
                arr_v[v10 >> 3] = v15;
                arr_v[(v10 - 7 & v14) + (v14 & 7) >> 3] = v15;
                return v10;
            }
            v4 += 8;
            v3 = v3 + v4 & v2;
        }
    }

    public final boolean add(Object object0) {
        this.elements[this.a(object0)] = object0;
        return false;
    }

    public final boolean addAll(ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "elements");
        this.plusAssign(objectList0);
        return false;
    }

    public final boolean addAll(ScatterSet scatterSet0) {
        A.checkNotNullParameter(scatterSet0, "elements");
        this.plusAssign(scatterSet0);
        return false;
    }

    public final boolean addAll(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "elements");
        this.plusAssign(iterable0);
        return false;
    }

    public final boolean addAll(t t0) {
        A.checkNotNullParameter(t0, "elements");
        this.plusAssign(t0);
        return false;
    }

    public final boolean addAll(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        this.plusAssign(arr_object);
        return false;
    }

    public final void adjustStorage$collection() {
        if(this._capacity > 8 && Long.compareUnsigned(e.e(this._size, 0x20L), e.e(this._capacity, 25L)) <= 0) {
            this.dropDeletes$collection();
            return;
        }
        this.resizeStorage$collection(x0.nextCapacity(this._capacity));
    }

    public final Set asMutableSet() {
        return new n0(this);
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
        this.elements = new Object[v1];
    }

    public final void clear() {
        this._size = 0;
        long[] arr_v = this.metadata;
        if(arr_v != x0.EmptyGroup) {
            G.fill$default(arr_v, 0x8080808080808080L, 0, 0, 6, null);
            int v = this._capacity >> 3;
            this.metadata[v] |= 0xFFL << ((this._capacity & 7) << 3);
        }
        G.fill(this.elements, null, 0, this._capacity);
        this.a = x0.loadedCapacity(this.getCapacity()) - this._size;
    }

    public final void dropDeletes$collection() {
        int v12;
        long[] arr_v = this.metadata;
        int v = this._capacity;
        Object[] arr_object = this.elements;
        x0.convertMetadataForCleanup(arr_v, v);
        int v1 = 0;
        int v2 = -1;
        while(v1 != v) {
            int v3 = (v1 & 7) << 3;
            long v4 = arr_v[v1 >> 3] >> v3 & 0xFFL;
            if(v4 == 0x80L) {
                v2 = v1;
            }
            else if(v4 == 0xFEL) {
                Object object0 = arr_object[v1];
                int v5 = object0 == null ? 0 : object0.hashCode();
                int v6 = v5 * 0xCC9E2D51 ^ v5 * 0xCC9E2D51 << 16;
                int v7 = this.b(v6 >>> 7);
                int v8 = v6 >>> 7 & v;
                if((v7 - v8 & v) / 8 == (v1 - v8 & v) / 8) {
                    arr_v[v1 >> 3] = ((long)(v6 & 0x7F)) << v3 | ~(0xFFL << v3) & arr_v[v1 >> 3];
                    int v9 = b0.getLastIndex(arr_v);
                    arr_v[v9] = arr_v[0] & 0xFFFFFFFFFFFFFFL | 0x8000000000000000L;
                }
                else {
                    long v10 = arr_v[v7 >> 3];
                    int v11 = (v7 & 7) << 3;
                    if((v10 >> v11 & 0xFFL) == 0x80L) {
                        arr_v[v7 >> 3] = ((long)(v6 & 0x7F)) << v11 | v10 & ~(0xFFL << v11);
                        arr_v[v1 >> 3] = arr_v[v1 >> 3] & ~(0xFFL << v3) | 0x80L << v3;
                        arr_object[v7] = arr_object[v1];
                        arr_object[v1] = null;
                        v12 = v1;
                        v2 = v12;
                    }
                    else {
                        arr_v[v7 >> 3] = ((long)(v6 & 0x7F)) << v11 | v10 & ~(0xFFL << v11);
                        if(v2 == -1) {
                            v2 = x0.findEmptySlot(arr_v, v1 + 1, v);
                        }
                        arr_object[v2] = arr_object[v7];
                        arr_object[v7] = arr_object[v1];
                        arr_object[v1] = arr_object[v2];
                        v12 = v1 - 1;
                    }
                    int v13 = b0.getLastIndex(arr_v);
                    arr_v[v13] = arr_v[0] & 0xFFFFFFFFFFFFFFL | 0x8000000000000000L;
                    v1 = v12 + 1;
                    continue;
                }
            }
            ++v1;
        }
        this.a = x0.loadedCapacity(this.getCapacity()) - this._size;
    }

    public final void minusAssign(ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "elements");
        Object[] arr_object = objectList0.content;
        int v = objectList0._size;
        for(int v1 = 0; v1 < v; ++v1) {
            this.minusAssign(arr_object[v1]);
        }
    }

    public final void minusAssign(ScatterSet scatterSet0) {
        A.checkNotNullParameter(scatterSet0, "elements");
        Object[] arr_object = scatterSet0.elements;
        long[] arr_v = scatterSet0.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            this.minusAssign(arr_object[(v1 << 3) + v4]);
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

    public final void minusAssign(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "elements");
        for(Object object0: iterable0) {
            this.minusAssign(object0);
        }
    }

    public final void minusAssign(Object object0) {
        int v11;
        int v = 0;
        int v1 = object0 == null ? 0 : object0.hashCode();
        int v2 = v1 * 0xCC9E2D51 ^ v1 * 0xCC9E2D51 << 16;
        int v3 = this._capacity;
        int v4 = v2 >>> 7;
        while(true) {
            int v5 = v4 & v3;
            int v6 = (v5 & 7) << 3;
            long v7 = this.metadata[(v5 >> 3) + 1] << 0x40 - v6 & -((long)v6) >> 0x3F | this.metadata[v5 >> 3] >>> v6;
            long v8 = ((long)(v2 & 0x7F)) * 0x101010101010101L ^ v7;
            long v9 = ~v8 & v8 - 0x101010101010101L & 0x8080808080808080L;
            while(v9 != 0L) {
                int v10 = (Long.numberOfTrailingZeros(v9) >> 3) + v5 & v3;
                if(A.areEqual(this.elements[v10], object0)) {
                    v11 = v10;
                    goto label_19;
                }
                v9 &= v9 - 1L;
            }
            if((v7 & ~v7 << 6 & 0x8080808080808080L) == 0L) {
                goto label_22;
            }
            else {
                v11 = -1;
            }
        label_19:
            if(v11 >= 0) {
                this.removeElementAt(v11);
            }
            return;
        label_22:
            v += 8;
            v4 = v5 + v;
        }
    }

    public final void minusAssign(t t0) {
        A.checkNotNullParameter(t0, "elements");
        for(Object object0: t0) {
            this.minusAssign(object0);
        }
    }

    public final void minusAssign(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        for(int v = 0; v < arr_object.length; ++v) {
            this.minusAssign(arr_object[v]);
        }
    }

    public final void plusAssign(ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "elements");
        Object[] arr_object = objectList0.content;
        int v = objectList0._size;
        for(int v1 = 0; v1 < v; ++v1) {
            this.plusAssign(arr_object[v1]);
        }
    }

    public final void plusAssign(ScatterSet scatterSet0) {
        A.checkNotNullParameter(scatterSet0, "elements");
        Object[] arr_object = scatterSet0.elements;
        long[] arr_v = scatterSet0.metadata;
        int v = arr_v.length - 2;
        if(v >= 0) {
            int v1 = 0;
            while(true) {
                long v2 = arr_v[v1];
                if((~v2 << 7 & v2 & 0x8080808080808080L) != 0x8080808080808080L) {
                    int v3 = 8 - (~(v1 - v) >>> 0x1F);
                    for(int v4 = 0; v4 < v3; ++v4) {
                        if((0xFFL & v2) < 0x80L) {
                            this.plusAssign(arr_object[(v1 << 3) + v4]);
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

    public final void plusAssign(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "elements");
        for(Object object0: iterable0) {
            this.plusAssign(object0);
        }
    }

    public final void plusAssign(Object object0) {
        this.elements[this.a(object0)] = object0;
    }

    public final void plusAssign(t t0) {
        A.checkNotNullParameter(t0, "elements");
        for(Object object0: t0) {
            this.plusAssign(object0);
        }
    }

    public final void plusAssign(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        for(int v = 0; v < arr_object.length; ++v) {
            this.plusAssign(arr_object[v]);
        }
    }

    public final boolean remove(Object object0) {
        int v10;
        boolean z = false;
        int v = object0 == null ? 0 : object0.hashCode();
        int v1 = v * 0xCC9E2D51 ^ v * 0xCC9E2D51 << 16;
        int v2 = this._capacity;
        int v3 = v1 >>> 7 & v2;
        int v4 = 0;
        while(true) {
            int v5 = (v3 & 7) << 3;
            long v6 = this.metadata[(v3 >> 3) + 1] << 0x40 - v5 & -((long)v5) >> 0x3F | this.metadata[v3 >> 3] >>> v5;
            long v7 = ((long)(v1 & 0x7F)) * 0x101010101010101L ^ v6;
            long v8 = ~v7 & v7 - 0x101010101010101L & 0x8080808080808080L;
            while(v8 != 0L) {
                int v9 = (Long.numberOfTrailingZeros(v8) >> 3) + v3 & v2;
                if(A.areEqual(this.elements[v9], object0)) {
                    v10 = v9;
                    goto label_19;
                }
                v8 &= v8 - 1L;
            }
            if((v6 & ~v6 << 6 & 0x8080808080808080L) == 0L) {
                goto label_23;
            }
            else {
                v10 = -1;
            }
        label_19:
            if(v10 >= 0) {
                z = true;
                this.removeElementAt(v10);
            }
            return z;
        label_23:
            v4 += 8;
            v3 = v3 + v4 & v2;
        }
    }

    public final boolean removeAll(ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "elements");
        this.minusAssign(objectList0);
        return false;
    }

    public final boolean removeAll(ScatterSet scatterSet0) {
        A.checkNotNullParameter(scatterSet0, "elements");
        this.minusAssign(scatterSet0);
        return false;
    }

    public final boolean removeAll(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "elements");
        this.minusAssign(iterable0);
        return false;
    }

    public final boolean removeAll(t t0) {
        A.checkNotNullParameter(t0, "elements");
        this.minusAssign(t0);
        return false;
    }

    public final boolean removeAll(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "elements");
        this.minusAssign(arr_object);
        return false;
    }

    public final void removeElementAt(int v) {
        --this._size;
        long[] arr_v = this.metadata;
        int v1 = this._capacity;
        int v2 = (v & 7) << 3;
        long v3 = arr_v[v >> 3] & ~(0xFFL << v2) | 0xFEL << v2;
        arr_v[v >> 3] = v3;
        arr_v[(v - 7 & v1) + (v1 & 7) >> 3] = v3;
        this.elements[v] = null;
    }

    public final void removeIf(l l0) {
        A.checkNotNullParameter(l0, "predicate");
        Object[] arr_object = this.elements;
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
                            if(((Boolean)l0.invoke(arr_object[v5])).booleanValue()) {
                                this.removeElementAt(v5);
                            }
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

    public final void resizeStorage$collection(int v) {
        long[] arr_v = this.metadata;
        Object[] arr_object = this.elements;
        int v1 = this._capacity;
        this.c(v);
        long[] arr_v1 = this.metadata;
        Object[] arr_object1 = this.elements;
        int v2 = this._capacity;
        for(int v3 = 0; v3 < v1; ++v3) {
            if((arr_v[v3 >> 3] >> ((v3 & 7) << 3) & 0xFFL) < 0x80L) {
                Object object0 = arr_object[v3];
                int v4 = object0 == null ? 0 : object0.hashCode();
                int v5 = v4 * 0xCC9E2D51 ^ v4 * 0xCC9E2D51 << 16;
                int v6 = this.b(v5 >>> 7);
                int v7 = (v6 & 7) << 3;
                long v8 = arr_v1[v6 >> 3] & ~(0xFFL << v7) | ((long)(v5 & 0x7F)) << v7;
                arr_v1[v6 >> 3] = v8;
                arr_v1[(v6 - 7 & v2) + (v2 & 7) >> 3] = v8;
                arr_object1[v6] = object0;
            }
        }
    }

    public final int trim() {
        int v = this._capacity;
        int v1 = x0.normalizeCapacity(x0.unloadedCapacity(this._size));
        if(v1 < v) {
            this.resizeStorage$collection(v1);
            return v - this._capacity;
        }
        return 0;
    }
}

