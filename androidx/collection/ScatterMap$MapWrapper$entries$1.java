package androidx.collection;

import U7.p;
import V7.a;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map.Entry;
import java.util.Set;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.sequences.v;
import kotlin.sequences.x;

public final class ScatterMap.MapWrapper.entries.1 implements a, Set {
    public final w0 b;

    public ScatterMap.MapWrapper.entries.1(w0 w00) {
        super();
        this.b = w00;
    }

    @Override
    public boolean add(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    public boolean add(Map.Entry map$Entry0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean addAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public void clear() {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final boolean contains(Object object0) {
        return object0 instanceof Map.Entry ? this.contains(((Map.Entry)object0)) : false;
    }

    public boolean contains(Map.Entry map$Entry0) {
        A.checkNotNullParameter(map$Entry0, "element");
        Object object0 = map$Entry0.getKey();
        return A.areEqual(this.b.get(object0), map$Entry0.getValue());
    }

    @Override
    public boolean containsAll(Collection collection0) {
        A.checkNotNullParameter(collection0, "elements");
        if(!collection0.isEmpty()) {
            for(Object object0: collection0) {
                Object object1 = ((Map.Entry)object0).getKey();
                if(!A.areEqual(this.b.get(object1), ((Map.Entry)object0).getValue())) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    public int getSize() {
        return this.b._size;
    }

    @Override
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return x.iterator(new p(null) {
            int I$0;
            int I$1;
            int I$2;
            int I$3;
            long J$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                w0.this = w00;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.collection.ScatterMap.MapWrapper.entries.1.iterator.1(w0.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((androidx.collection.ScatterMap.MapWrapper.entries.1.iterator.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                int v2;
                int v1;
                long[] arr_v;
                w0 w00;
                v v0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v0 = (v)this.L$0;
                        w00 = w0.this;
                        arr_v = w00.metadata;
                        v1 = arr_v.length - 2;
                        if(v1 >= 0) {
                            v2 = 0;
                            goto label_44;
                        }
                        break;
                    }
                    case 1: {
                        int v3 = this.I$3;
                        int v4 = this.I$2;
                        long v5 = this.J$0;
                        v2 = this.I$1;
                        int v6 = this.I$0;
                        long[] arr_v1 = (long[])this.L$2;
                        w0 w01 = (w0)this.L$1;
                        v v7 = (v)this.L$0;
                        r.throwOnFailure(object0);
                    alab1:
                        while(true) {
                            while(true) {
                                v5 >>= 8;
                                ++v3;
                            label_22:
                                if(v3 >= v4) {
                                    break alab1;
                                }
                                if((0xFFL & v5) >= 0x80L) {
                                    break;
                                }
                                int v8 = (v2 << 3) + v3;
                                androidx.collection.L l0 = new androidx.collection.L(w01.keys[v8], w01.values[v8]);
                                this.L$0 = v7;
                                this.L$1 = w01;
                                this.L$2 = arr_v1;
                                this.I$0 = v6;
                                this.I$1 = v2;
                                this.J$0 = v5;
                                this.I$2 = v4;
                                this.I$3 = v3;
                                this.label = 1;
                                if(v7.yield(l0, this) != object1) {
                                    break;
                                }
                                return object1;
                            }
                        }
                        if(v4 == 8) {
                            v1 = v6;
                            arr_v = arr_v1;
                            w00 = w01;
                            v0 = v7;
                            while(true) {
                                if(v2 == v1) {
                                    break;
                                }
                                ++v2;
                            label_44:
                                long v9 = arr_v[v2];
                                if((~v9 << 7 & v9 & 0x8080808080808080L) == 0x8080808080808080L) {
                                    continue;
                                }
                                v7 = v0;
                                v3 = 0;
                                w01 = w00;
                                v4 = 8 - (~(v2 - v1) >>> 0x1F);
                                arr_v1 = arr_v;
                                v6 = v1;
                                v5 = v9;
                                goto label_22;
                            }
                        }
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    @Override
    public boolean remove(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean removeAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public boolean retainAll(Collection collection0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public final int size() {
        return this.getSize();
    }

    @Override
    public Object[] toArray() {
        return kotlin.jvm.internal.r.toArray(this);
    }

    @Override
    public Object[] toArray(Object[] arr_object) {
        A.checkNotNullParameter(arr_object, "array");
        return kotlin.jvm.internal.r.toArray(this, arr_object);
    }
}

