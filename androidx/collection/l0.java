package androidx.collection;

import A.d;
import B.e;
import U7.a;
import U7.p;
import java.util.Map.Entry;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.G;
import kotlin.collections.b0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.sequences.t;

public final class l0 extends w0 {
    public int a;

    public l0() {
        this(0, 1, null);
    }

    public l0(int v) {
        super(null);
        if(v < 0) {
            d.throwIllegalArgumentException("Capacity must be a positive value.");
        }
        this.b(x0.unloadedCapacity(v));
    }

    public l0(int v, int v1, s s0) {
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

    public final Map asMutableMap() {
        return new k0(this);
    }

    public final void b(int v) {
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
        this.keys = new Object[v1];
        this.values = new Object[v1];
    }

    public final void c(int v) {
        int v7;
        long[] arr_v = this.metadata;
        Object[] arr_object = this.keys;
        Object[] arr_object1 = this.values;
        int v1 = this._capacity;
        this.b(v);
        long[] arr_v1 = this.metadata;
        Object[] arr_object2 = this.keys;
        Object[] arr_object3 = this.values;
        int v2 = this._capacity;
        for(int v3 = 0; v3 < v1; v3 = v7 + 1) {
            if((arr_v[v3 >> 3] >> ((v3 & 7) << 3) & 0xFFL) < 0x80L) {
                Object object0 = arr_object[v3];
                int v4 = object0 == null ? 0 : object0.hashCode();
                int v5 = v4 * 0xCC9E2D51 ^ v4 * 0xCC9E2D51 << 16;
                int v6 = this.a(v5 >>> 7);
                v7 = v3;
                int v8 = (v6 & 7) << 3;
                long v9 = ((long)(v5 & 0x7F)) << v8 | arr_v1[v6 >> 3] & ~(0xFFL << v8);
                arr_v1[v6 >> 3] = v9;
                arr_v1[(v6 - 7 & v2) + (v2 & 7) >> 3] = v9;
                arr_object2[v6] = object0;
                arr_object3[v6] = arr_object1[v7];
            }
            else {
                v7 = v3;
            }
        }
    }

    public final void clear() {
        this._size = 0;
        long[] arr_v = this.metadata;
        if(arr_v != x0.EmptyGroup) {
            G.fill$default(arr_v, 0x8080808080808080L, 0, 0, 6, null);
            int v = this._capacity >> 3;
            this.metadata[v] |= 0xFFL << ((this._capacity & 7) << 3);
        }
        G.fill(this.values, null, 0, this._capacity);
        G.fill(this.keys, null, 0, this._capacity);
        this.a = x0.loadedCapacity(this.getCapacity()) - this._size;
    }

    public final Object compute(Object object0, p p0) {
        A.checkNotNullParameter(p0, "computeBlock");
        int v = this.findInsertIndex(object0);
        Object object1 = p0.invoke(object0, (v >= 0 ? null : this.values[v]));
        if(v < 0) {
            this.keys[~v] = object0;
            this.values[~v] = object1;
            return object1;
        }
        this.values[v] = object1;
        return object1;
    }

    public final int findInsertIndex(Object object0) {
        long v13;
        int v31;
        int v29;
        Object[] arr_object3;
        int v28;
        int v27;
        Object[] arr_object2;
        long v23;
        int v = object0 == null ? 0 : object0.hashCode();
        int v1 = v * 0xCC9E2D51 ^ v * 0xCC9E2D51 << 16;
        int v2 = v1 >>> 7;
        int v3 = this._capacity;
        int v4 = v2 & v3;
        int v5 = 0;
        while(true) {
            int v6 = (v4 & 7) << 3;
            long v7 = this.metadata[(v4 >> 3) + 1] << 0x40 - v6 & -((long)v6) >> 0x3F | this.metadata[v4 >> 3] >>> v6;
            long v8 = (long)(v1 & 0x7F);
            long v9 = v7 ^ v8 * 0x101010101010101L;
            for(long v10 = ~v9 & v9 - 0x101010101010101L & 0x8080808080808080L; v10 != 0L; v10 &= v10 - 1L) {
                int v11 = v4 + (Long.numberOfTrailingZeros(v10) >> 3) & v3;
                if(A.areEqual(this.keys[v11], object0)) {
                    return v11;
                }
            }
            if(Long.compare(~v7 << 6 & v7 & 0x8080808080808080L, 0L) != 0) {
                int v12 = this.a(v2);
                if(this.a == 0 && (this.metadata[v12 >> 3] >> ((v12 & 7) << 3) & 0xFFL) != 0xFEL) {
                    if(this._capacity <= 8 || Long.compareUnsigned(e.e(this._size, 0x20L), e.e(this._capacity, 25L)) > 0) {
                        v31 = v2;
                        v13 = v8;
                        this.c(x0.nextCapacity(this._capacity));
                    }
                    else {
                        long[] arr_v = this.metadata;
                        int v14 = this._capacity;
                        Object[] arr_object = this.keys;
                        Object[] arr_object1 = this.values;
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
                                Object object1 = arr_object[v15];
                                int v19 = object1 == null ? 0 : object1.hashCode();
                                int v20 = v19 * 0xCC9E2D51 ^ v19 * 0xCC9E2D51 << 16;
                                int v21 = this.a(v20 >>> 7);
                                int v22 = v20 >>> 7 & v14;
                                if((v21 - v22 & v14) / 8 == (v15 - v22 & v14) / 8) {
                                    v23 = v8;
                                    arr_v[v15 >> 3] = ((long)(v20 & 0x7F)) << v17 | arr_v[v15 >> 3] & ~(0xFFL << v17);
                                    int v24 = b0.getLastIndex(arr_v);
                                    arr_v[v24] = arr_v[0];
                                    ++v15;
                                }
                                else {
                                    v23 = v8;
                                    long v25 = arr_v[v21 >> 3];
                                    int v26 = (v21 & 7) << 3;
                                    if((v25 >> v26 & 0xFFL) == 0x80L) {
                                        arr_object2 = arr_object1;
                                        v27 = v2;
                                        arr_v[v21 >> 3] = ~(0xFFL << v26) & v25 | ((long)(v20 & 0x7F)) << v26;
                                        arr_v[v15 >> 3] = arr_v[v15 >> 3] & ~(0xFFL << v17) | 0x80L << v17;
                                        arr_object[v21] = arr_object[v15];
                                        arr_object[v15] = null;
                                        arr_object2[v21] = arr_object2[v15];
                                        arr_object2[v15] = null;
                                        v28 = v14;
                                        arr_object3 = arr_object;
                                        v29 = v15;
                                    }
                                    else {
                                        arr_object2 = arr_object1;
                                        v27 = v2;
                                        v28 = v14;
                                        arr_object3 = arr_object;
                                        arr_v[v21 >> 3] = ~(0xFFL << v26) & v25 | ((long)(v20 & 0x7F)) << v26;
                                        v29 = v16 == -1 ? x0.findEmptySlot(arr_v, v15 + 1, v28) : v16;
                                        arr_object3[v29] = arr_object3[v21];
                                        arr_object3[v21] = arr_object3[v15];
                                        arr_object3[v15] = arr_object3[v29];
                                        arr_object2[v29] = arr_object2[v21];
                                        arr_object2[v21] = arr_object2[v15];
                                        arr_object2[v15] = arr_object2[v29];
                                        --v15;
                                    }
                                    int v30 = b0.getLastIndex(arr_v);
                                    arr_v[v30] = arr_v[0];
                                    ++v15;
                                    v16 = v29;
                                    v14 = v28;
                                    arr_object = arr_object3;
                                    v2 = v27;
                                    arr_object1 = arr_object2;
                                }
                                v8 = v23;
                            }
                            else {
                                ++v15;
                            }
                        }
                        v31 = v2;
                        v13 = v8;
                        this.a = x0.loadedCapacity(this.getCapacity()) - this._size;
                    }
                    v12 = this.a(v31);
                }
                else {
                    v13 = v8;
                }
                int v32 = 1;
                ++this._size;
                int v33 = this.a;
                long[] arr_v1 = this.metadata;
                long v34 = arr_v1[v12 >> 3];
                int v35 = (v12 & 7) << 3;
                if((v34 >> v35 & 0xFFL) != 0x80L) {
                    v32 = 0;
                }
                this.a = v33 - v32;
                int v36 = this._capacity;
                long v37 = ~(0xFFL << v35) & v34 | v13 << v35;
                arr_v1[v12 >> 3] = v37;
                arr_v1[(v12 - 7 & v36) + (v36 & 7) >> 3] = v37;
                return ~v12;
            }
            v5 += 8;
            v4 = v4 + v5 & v3;
        }
    }

    public final Object getOrPut(Object object0, a a0) {
        A.checkNotNullParameter(a0, "defaultValue");
        Object object1 = this.get(object0);
        if(object1 == null) {
            object1 = a0.invoke();
            this.set(object0, object1);
        }
        return object1;
    }

    public final void minusAssign(ObjectList objectList0) {
        A.checkNotNullParameter(objectList0, "keys");
        Object[] arr_object = objectList0.content;
        int v = objectList0._size;
        for(int v1 = 0; v1 < v; ++v1) {
            this.remove(arr_object[v1]);
        }
    }

    public final void minusAssign(ScatterSet scatterSet0) {
        A.checkNotNullParameter(scatterSet0, "keys");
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
                            this.remove(arr_object[(v1 << 3) + v4]);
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
        A.checkNotNullParameter(iterable0, "keys");
        for(Object object0: iterable0) {
            this.remove(object0);
        }
    }

    public final void minusAssign(Object object0) {
        this.remove(object0);
    }

    public final void minusAssign(t t0) {
        A.checkNotNullParameter(t0, "keys");
        for(Object object0: t0) {
            this.remove(object0);
        }
    }

    public final void minusAssign(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "keys");
        for(int v = 0; v < arr_object.length; ++v) {
            this.remove(arr_object[v]);
        }
    }

    public final void plusAssign(w0 w00) {
        A.checkNotNullParameter(w00, "from");
        this.putAll(w00);
    }

    public final void plusAssign(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "pairs");
        this.putAll(iterable0);
    }

    public final void plusAssign(Map map0) {
        A.checkNotNullParameter(map0, "from");
        this.putAll(map0);
    }

    public final void plusAssign(Pair pair0) {
        A.checkNotNullParameter(pair0, "pair");
        this.set(pair0.getFirst(), pair0.getSecond());
    }

    public final void plusAssign(t t0) {
        A.checkNotNullParameter(t0, "pairs");
        this.putAll(t0);
    }

    public final void plusAssign(Pair[] arr_pair) {
        A.checkNotNullParameter(arr_pair, "pairs");
        this.putAll(arr_pair);
    }

    public final Object put(Object object0, Object object1) {
        int v = this.findInsertIndex(object0);
        if(v < 0) {
            v = ~v;
        }
        Object[] arr_object = this.values;
        Object object2 = arr_object[v];
        this.keys[v] = object0;
        arr_object[v] = object1;
        return object2;
    }

    public final void putAll(w0 w00) {
        A.checkNotNullParameter(w00, "from");
        Object[] arr_object = w00.keys;
        Object[] arr_object1 = w00.values;
        long[] arr_v = w00.metadata;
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
                            this.set(arr_object[v5], arr_object1[v5]);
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

    public final void putAll(Iterable iterable0) {
        A.checkNotNullParameter(iterable0, "pairs");
        for(Object object0: iterable0) {
            this.set(((Pair)object0).component1(), ((Pair)object0).component2());
        }
    }

    public final void putAll(Map map0) {
        A.checkNotNullParameter(map0, "from");
        for(Object object0: map0.entrySet()) {
            this.set(((Map.Entry)object0).getKey(), ((Map.Entry)object0).getValue());
        }
    }

    public final void putAll(t t0) {
        A.checkNotNullParameter(t0, "pairs");
        for(Object object0: t0) {
            this.set(((Pair)object0).component1(), ((Pair)object0).component2());
        }
    }

    public final void putAll(Pair[] arr_pair) {
        A.checkNotNullParameter(arr_pair, "pairs");
        for(int v = 0; v < arr_pair.length; ++v) {
            Pair pair0 = arr_pair[v];
            this.set(pair0.component1(), pair0.component2());
        }
    }

    public final Object remove(Object object0) {
        int v = 0;
        int v1 = object0 == null ? 0 : object0.hashCode();
        int v2 = v1 * 0xCC9E2D51 ^ v1 * 0xCC9E2D51 << 16;
        int v3 = this._capacity;
        for(int v4 = v2 >>> 7; true; v4 = v5 + v) {
            int v5 = v4 & v3;
            int v6 = (v5 & 7) << 3;
            long v7 = this.metadata[(v5 >> 3) + 1] << 0x40 - v6 & -((long)v6) >> 0x3F | this.metadata[v5 >> 3] >>> v6;
            long v8 = ((long)(v2 & 0x7F)) * 0x101010101010101L ^ v7;
            for(long v9 = ~v8 & v8 - 0x101010101010101L & 0x8080808080808080L; v9 != 0L; v9 &= v9 - 1L) {
                int v10 = (Long.numberOfTrailingZeros(v9) >> 3) + v5 & v3;
                if(A.areEqual(this.keys[v10], object0)) {
                    return v10 < 0 ? null : this.removeValueAt(v10);
                }
            }
            if((v7 & ~v7 << 6 & 0x8080808080808080L) != 0L) {
                return null;
            }
            v += 8;
        }
    }

    public final boolean remove(Object object0, Object object1) {
        int v10;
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
                if(A.areEqual(this.keys[v9], object0)) {
                    v10 = v9;
                    goto label_18;
                }
                v8 &= v8 - 1L;
            }
            if((v6 & ~v6 << 6 & 0x8080808080808080L) == 0L) {
                goto label_22;
            }
            else {
                v10 = -1;
            }
        label_18:
            if(v10 >= 0 && A.areEqual(this.values[v10], object1)) {
                this.removeValueAt(v10);
                return true;
            }
            return false;
        label_22:
            v4 += 8;
            v3 = v3 + v4 & v2;
        }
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
                            if(((Boolean)p0.invoke(this.keys[v5], this.values[v5])).booleanValue()) {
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

    public final Object removeValueAt(int v) {
        --this._size;
        long[] arr_v = this.metadata;
        int v1 = this._capacity;
        int v2 = (v & 7) << 3;
        long v3 = arr_v[v >> 3] & ~(0xFFL << v2) | 0xFEL << v2;
        arr_v[v >> 3] = v3;
        arr_v[(v - 7 & v1) + (v1 & 7) >> 3] = v3;
        this.keys[v] = null;
        Object[] arr_object = this.values;
        Object object0 = arr_object[v];
        arr_object[v] = null;
        return object0;
    }

    public final void set(Object object0, Object object1) {
        int v = this.findInsertIndex(object0);
        if(v < 0) {
            v = ~v;
        }
        this.keys[v] = object0;
        this.values[v] = object1;
    }

    public final int trim() {
        int v = this._capacity;
        int v1 = x0.normalizeCapacity(x0.unloadedCapacity(this._size));
        if(v1 < v) {
            this.c(v1);
            return v - this._capacity;
        }
        return 0;
    }
}

