package androidx.compose.runtime.snapshots;

import U7.l;
import U7.p;
import V7.a;
import androidx.compose.animation.j0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.L;
import kotlin.collections.G;
import kotlin.collections.i0;
import kotlin.collections.s0;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.sequences.v;
import kotlin.sequences.x;

public final class SnapshotIdSet implements a, Iterable {
    public static final int $stable;
    public static final q Companion;
    public final long b;
    public final long c;
    public final int d;
    public final int[] e;
    public static final SnapshotIdSet f;

    static {
        SnapshotIdSet.Companion = new q(null);
        SnapshotIdSet.f = new SnapshotIdSet(0L, 0L, 0, null);
    }

    public SnapshotIdSet(long v, long v1, int v2, int[] arr_v) {
        super();
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = arr_v;
    }

    public final SnapshotIdSet and(SnapshotIdSet snapshotIdSet0) {
        SnapshotIdSet snapshotIdSet3;
        SnapshotIdSet snapshotIdSet1 = SnapshotIdSet.f;
        if(A.areEqual(snapshotIdSet0, snapshotIdSet1)) {
            return snapshotIdSet1;
        }
        if(A.areEqual(this, snapshotIdSet1)) {
            return snapshotIdSet1;
        }
        int v = this.d;
        if(snapshotIdSet0.d == v) {
            int[] arr_v = this.e;
            if(snapshotIdSet0.e == arr_v) {
                return (this.b & snapshotIdSet0.b) != 0L || (this.c & snapshotIdSet0.c) != 0L || arr_v != null ? new SnapshotIdSet(this.b & snapshotIdSet0.b, this.c & snapshotIdSet0.c, v, arr_v) : snapshotIdSet1;
            }
        }
        SnapshotIdSet snapshotIdSet2 = snapshotIdSet1;
        int v1 = 0;
        if(this.e == null) {
            int[] arr_v1 = this.e;
            if(arr_v1 != null) {
                for(int v2 = 0; v2 < arr_v1.length; ++v2) {
                    int v3 = arr_v1[v2];
                    if(snapshotIdSet0.get(v3)) {
                        snapshotIdSet2 = snapshotIdSet2.set(v3);
                    }
                }
            }
            snapshotIdSet3 = snapshotIdSet2;
            if(this.c != 0L) {
                for(int v4 = 0; v4 < 0x40; ++v4) {
                    if((this.c & 1L << v4) != 0L) {
                        int v5 = this.d + v4;
                        if(snapshotIdSet0.get(v5)) {
                            snapshotIdSet3 = snapshotIdSet3.set(v5);
                        }
                    }
                }
            }
            if(this.b != 0L) {
                while(v1 < 0x40) {
                    if((this.b & 1L << v1) != 0L) {
                        int v6 = this.d + (v1 + 0x40);
                        if(snapshotIdSet0.get(v6)) {
                            snapshotIdSet3 = snapshotIdSet3.set(v6);
                        }
                    }
                    ++v1;
                }
                return snapshotIdSet3;
            }
        }
        else {
            int[] arr_v2 = snapshotIdSet0.e;
            if(arr_v2 != null) {
                for(int v7 = 0; v7 < arr_v2.length; ++v7) {
                    int v8 = arr_v2[v7];
                    if(this.get(v8)) {
                        snapshotIdSet2 = snapshotIdSet2.set(v8);
                    }
                }
            }
            snapshotIdSet3 = snapshotIdSet2;
            if(snapshotIdSet0.c != 0L) {
                for(int v9 = 0; v9 < 0x40; ++v9) {
                    if((snapshotIdSet0.c & 1L << v9) != 0L) {
                        int v10 = snapshotIdSet0.d + v9;
                        if(this.get(v10)) {
                            snapshotIdSet3 = snapshotIdSet3.set(v10);
                        }
                    }
                }
            }
            if(snapshotIdSet0.b != 0L) {
                while(v1 < 0x40) {
                    if((snapshotIdSet0.b & 1L << v1) != 0L) {
                        int v11 = snapshotIdSet0.d + (v1 + 0x40);
                        if(this.get(v11)) {
                            snapshotIdSet3 = snapshotIdSet3.set(v11);
                        }
                    }
                    ++v1;
                }
            }
        }
        return snapshotIdSet3;
    }

    public final SnapshotIdSet andNot(SnapshotIdSet snapshotIdSet0) {
        SnapshotIdSet snapshotIdSet2;
        SnapshotIdSet snapshotIdSet1 = SnapshotIdSet.f;
        if(snapshotIdSet0 == snapshotIdSet1) {
            return this;
        }
        if(this == snapshotIdSet1) {
            return snapshotIdSet1;
        }
        int v = this.d;
        if(snapshotIdSet0.d == v) {
            int[] arr_v = this.e;
            if(snapshotIdSet0.e == arr_v) {
                return new SnapshotIdSet(this.b & ~snapshotIdSet0.b, ~snapshotIdSet0.c & this.c, v, arr_v);
            }
        }
        int[] arr_v1 = snapshotIdSet0.e;
        if(arr_v1 == null) {
            snapshotIdSet2 = this;
        }
        else {
            snapshotIdSet2 = this;
            for(int v2 = 0; v2 < arr_v1.length; ++v2) {
                snapshotIdSet2 = snapshotIdSet2.clear(arr_v1[v2]);
            }
        }
        if(Long.compare(snapshotIdSet0.c, 0L) != 0) {
            for(int v3 = 0; v3 < 0x40; ++v3) {
                if((snapshotIdSet0.c & 1L << v3) != 0L) {
                    snapshotIdSet2 = snapshotIdSet2.clear(snapshotIdSet0.d + v3);
                }
            }
        }
        if(snapshotIdSet0.b != 0L) {
            for(int v1 = 0; v1 < 0x40; ++v1) {
                if((snapshotIdSet0.b & 1L << v1) != 0L) {
                    snapshotIdSet2 = snapshotIdSet2.clear(snapshotIdSet0.d + (v1 + 0x40));
                }
            }
        }
        return snapshotIdSet2;
    }

    public final SnapshotIdSet clear(int v) {
        int v1 = this.d;
        int v2 = v - v1;
        if(v2 >= 0 && v2 < 0x40) {
            return (this.c & 1L << v2) == 0L ? this : new SnapshotIdSet(this.b, this.c & ~(1L << v2), v1, this.e);
        }
        if(v2 >= 0x40 && v2 < 0x80) {
            long v3 = 1L << v2 - 0x40;
            return (this.b & v3) == 0L ? this : new SnapshotIdSet(this.b & ~v3, this.c, v1, this.e);
        }
        if(v2 < 0) {
            int[] arr_v = this.e;
            if(arr_v != null) {
                int v4 = r.binarySearch(arr_v, v);
                if(v4 >= 0) {
                    int v5 = arr_v.length - 1;
                    if(v5 == 0) {
                        return new SnapshotIdSet(this.b, this.c, this.d, null);
                    }
                    int[] arr_v1 = new int[v5];
                    if(v4 > 0) {
                        G.copyInto(arr_v, arr_v1, 0, 0, v4);
                    }
                    if(v4 < v5) {
                        G.copyInto(arr_v, arr_v1, v4, v4 + 1, arr_v.length);
                    }
                    return new SnapshotIdSet(this.b, this.c, this.d, arr_v1);
                }
            }
        }
        return this;
    }

    public final SnapshotIdSet fastFold(SnapshotIdSet snapshotIdSet0, p p0) {
        int[] arr_v = this.e;
        if(arr_v != null) {
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                snapshotIdSet0 = p0.invoke(snapshotIdSet0, ((int)arr_v[v1]));
            }
        }
        if(Long.compare(this.c, 0L) != 0) {
            for(int v2 = 0; v2 < 0x40; ++v2) {
                if((this.c & 1L << v2) != 0L) {
                    snapshotIdSet0 = p0.invoke(snapshotIdSet0, ((int)(this.d + v2)));
                }
            }
        }
        if(this.b != 0L) {
            for(int v = 0; v < 0x40; ++v) {
                if((this.b & 1L << v) != 0L) {
                    snapshotIdSet0 = p0.invoke(snapshotIdSet0, ((int)(this.d + (v + 0x40))));
                }
            }
        }
        return snapshotIdSet0;
    }

    public final void fastForEach(l l0) {
        int[] arr_v = this.e;
        if(arr_v != null) {
            for(int v1 = 0; v1 < arr_v.length; ++v1) {
                l0.invoke(((int)arr_v[v1]));
            }
        }
        if(Long.compare(this.c, 0L) != 0) {
            for(int v2 = 0; v2 < 0x40; ++v2) {
                if((this.c & 1L << v2) != 0L) {
                    l0.invoke(((int)(this.d + v2)));
                }
            }
        }
        if(this.b != 0L) {
            for(int v = 0; v < 0x40; ++v) {
                if((this.b & 1L << v) != 0L) {
                    l0.invoke(((int)(this.d + (v + 0x40))));
                }
            }
        }
    }

    public final boolean get(int v) {
        int v1 = v - this.d;
        if(v1 >= 0 && v1 < 0x40) {
            return (1L << v1 & this.c) != 0L;
        }
        if(v1 >= 0x40 && v1 < 0x80) {
            return (1L << v1 - 0x40 & this.b) != 0L;
        }
        return v1 <= 0 ? this.e != null && r.binarySearch(this.e, v) >= 0 : false;
    }

    @Override
    public Iterator iterator() {
        return x.sequence(new p(null) {
            int I$0;
            int I$1;
            private Object L$0;
            Object L$1;
            int label;

            {
                SnapshotIdSet.this = snapshotIdSet0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.runtime.snapshots.SnapshotIdSet.iterator.1(SnapshotIdSet.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((androidx.compose.runtime.snapshots.SnapshotIdSet.iterator.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                int v7;
                v v6;
                int v5;
                v v4;
                int v3;
                int[] arr_v1;
                int v2;
                v v1;
                v v0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
            alab2:
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        v0 = (v)this.L$0;
                        int[] arr_v = SnapshotIdSet.this.e;
                        if(arr_v != null) {
                            v1 = v0;
                            v2 = arr_v.length;
                            arr_v1 = arr_v;
                            v3 = 0;
                            goto label_18;
                        }
                        goto label_27;
                    }
                    case 1: {
                        v2 = this.I$1;
                        v3 = this.I$0;
                        arr_v1 = (int[])this.L$1;
                        v1 = (v)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        while(true) {
                            ++v3;
                        label_18:
                            if(v3 >= v2) {
                                break;
                            }
                            this.L$0 = v1;
                            this.L$1 = arr_v1;
                            this.I$0 = v3;
                            this.I$1 = v2;
                            this.label = 1;
                            if(v1.yield(O7.a.boxInt(arr_v1[v3]), this) != object1) {
                                continue;
                            }
                            return object1;
                        }
                        v0 = v1;
                    label_27:
                        if(SnapshotIdSet.this.c != 0L) {
                            v4 = v0;
                            v5 = 0;
                            goto label_35;
                        }
                        goto label_44;
                    }
                    case 2: {
                        v5 = this.I$0;
                        v4 = (v)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                    alab1:
                        while(true) {
                            while(true) {
                                ++v5;
                            label_35:
                                if(v5 >= 0x40) {
                                    break alab1;
                                }
                                if((SnapshotIdSet.this.c & 1L << v5) == 0L) {
                                    break;
                                }
                                this.L$0 = v4;
                                this.L$1 = null;
                                this.I$0 = v5;
                                this.label = 2;
                                if(v4.yield(O7.a.boxInt(SnapshotIdSet.this.d + v5), this) != object1) {
                                    break;
                                }
                                return object1;
                            }
                        }
                        v0 = v4;
                    label_44:
                        if(SnapshotIdSet.this.b != 0L) {
                            v6 = v0;
                            v7 = 0;
                            goto label_53;
                        }
                        break;
                    }
                    case 3: {
                        int v8 = this.I$0;
                        v6 = (v)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        while(true) {
                            v7 = v8;
                            while(true) {
                                ++v7;
                            label_53:
                                if(v7 >= 0x40) {
                                    break alab2;
                                }
                                if((SnapshotIdSet.this.b & 1L << v7) != 0L) {
                                    this.L$0 = v6;
                                    this.L$1 = null;
                                    this.I$0 = v7;
                                    this.label = 3;
                                    if(v6.yield(O7.a.boxInt(SnapshotIdSet.this.d + (v7 + 0x40)), this) == object1) {
                                        return object1;
                                    }
                                    v8 = v7;
                                    break;
                                }
                            }
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        }).iterator();
    }

    public final int lowest(int v) {
        int[] arr_v = this.e;
        if(arr_v != null) {
            return arr_v[0];
        }
        long v1 = this.c;
        int v2 = this.d;
        if(Long.compare(v1, 0L) != 0) {
            return Long.numberOfTrailingZeros(v1) + v2;
        }
        return this.b == 0L ? v : Long.numberOfTrailingZeros(this.b) + (v2 + 0x40);
    }

    public final SnapshotIdSet or(SnapshotIdSet snapshotIdSet0) {
        SnapshotIdSet snapshotIdSet2;
        SnapshotIdSet snapshotIdSet1 = SnapshotIdSet.f;
        if(snapshotIdSet0 == snapshotIdSet1) {
            return this;
        }
        if(this == snapshotIdSet1) {
            return snapshotIdSet0;
        }
        int v = this.d;
        if(snapshotIdSet0.d == v) {
            int[] arr_v = this.e;
            if(snapshotIdSet0.e == arr_v) {
                return new SnapshotIdSet(this.b | snapshotIdSet0.b, this.c | snapshotIdSet0.c, v, arr_v);
            }
        }
        int v1 = 0;
        if(this.e == null) {
            int[] arr_v1 = this.e;
            if(arr_v1 != null) {
                for(int v2 = 0; v2 < arr_v1.length; ++v2) {
                    snapshotIdSet0 = snapshotIdSet0.set(arr_v1[v2]);
                }
            }
            if(this.c != 0L) {
                for(int v3 = 0; v3 < 0x40; ++v3) {
                    if((this.c & 1L << v3) != 0L) {
                        snapshotIdSet0 = snapshotIdSet0.set(this.d + v3);
                    }
                }
            }
            if(this.b != 0L) {
                while(v1 < 0x40) {
                    if((this.b & 1L << v1) != 0L) {
                        snapshotIdSet0 = snapshotIdSet0.set(this.d + (v1 + 0x40));
                    }
                    ++v1;
                }
            }
            return snapshotIdSet0;
        }
        int[] arr_v2 = snapshotIdSet0.e;
        if(arr_v2 == null) {
            snapshotIdSet2 = this;
        }
        else {
            snapshotIdSet2 = this;
            for(int v4 = 0; v4 < arr_v2.length; ++v4) {
                snapshotIdSet2 = snapshotIdSet2.set(arr_v2[v4]);
            }
        }
        if(snapshotIdSet0.c != 0L) {
            for(int v5 = 0; v5 < 0x40; ++v5) {
                if((snapshotIdSet0.c & 1L << v5) != 0L) {
                    snapshotIdSet2 = snapshotIdSet2.set(snapshotIdSet0.d + v5);
                }
            }
        }
        if(snapshotIdSet0.b != 0L) {
            while(v1 < 0x40) {
                if((snapshotIdSet0.b & 1L << v1) != 0L) {
                    snapshotIdSet2 = snapshotIdSet2.set(snapshotIdSet0.d + (v1 + 0x40));
                }
                ++v1;
            }
        }
        return snapshotIdSet2;
    }

    public final SnapshotIdSet set(int v) {
        long v12;
        int v11;
        int v1 = this.d;
        int v2 = v - v1;
        long v3 = this.c;
        if(v2 >= 0 && v2 < 0x40) {
            return (v3 & 1L << v2) == 0L ? new SnapshotIdSet(this.b, v3 | 1L << v2, v1, this.e) : this;
        }
        long v4 = this.b;
        if(v2 >= 0x40 && v2 < 0x80) {
            long v5 = 1L << v2 - 0x40;
            return (v4 & v5) == 0L ? new SnapshotIdSet(v4 | v5, this.c, v1, this.e) : this;
        }
        int[] arr_v = this.e;
        if(v2 < 0x80) {
            if(arr_v == null) {
                return new SnapshotIdSet(this.b, this.c, v1, new int[]{v});
            }
            int v13 = r.binarySearch(arr_v, v);
            if(v13 < 0) {
                int[] arr_v2 = new int[arr_v.length + 1];
                G.copyInto(arr_v, arr_v2, 0, 0, -(v13 + 1));
                G.copyInto(arr_v, arr_v2, -v13, -(v13 + 1), arr_v.length);
                arr_v2[-(v13 + 1)] = v;
                return new SnapshotIdSet(this.b, this.c, this.d, arr_v2);
            }
        }
        else if(!this.get(v)) {
            int v6 = (v + 1) / 0x40 * 0x40;
            int v7 = this.d;
            ArrayList arrayList0 = null;
            long v8;
            for(v8 = v4; true; v8 = 0L) {
                if(v7 >= v6) {
                    v12 = v3;
                    v11 = v7;
                    break;
                }
                if(v3 != 0L) {
                    if(arrayList0 == null) {
                        arrayList0 = new ArrayList();
                        if(arr_v != null) {
                            for(int v9 = 0; v9 < arr_v.length; ++v9) {
                                arrayList0.add(((int)arr_v[v9]));
                            }
                        }
                    }
                    for(int v10 = 0; v10 < 0x40; ++v10) {
                        if((1L << v10 & v3) != 0L) {
                            arrayList0.add(((int)(v10 + v7)));
                        }
                    }
                }
                if(v8 == 0L) {
                    v11 = v6;
                    v12 = 0L;
                    break;
                }
                v7 += 0x40;
                v3 = v8;
            }
            if(arrayList0 != null) {
                int[] arr_v1 = s0.toIntArray(arrayList0);
                return arr_v1 == null ? new SnapshotIdSet(v8, v12, v11, arr_v).set(v) : new SnapshotIdSet(v8, v12, v11, arr_v1).set(v);
            }
            return new SnapshotIdSet(v8, v12, v11, arr_v).set(v);
        }
        return this;
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder0 = new StringBuilder();
        stringBuilder0.append(super.toString());
        stringBuilder0.append(" [");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(this, 10));
        for(Object object0: this) {
            arrayList0.add(String.valueOf(((Number)object0).intValue()));
        }
        return j0.q(stringBuilder0, androidx.compose.runtime.snapshots.a.fastJoinToString$default(arrayList0, null, null, null, 0, null, null, 0x3F, null), ']');
    }
}

