package androidx.compose.runtime.collection;

import U7.p;
import V7.a;
import androidx.collection.ScatterSet;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.r;
import kotlin.sequences.v;
import kotlin.sequences.x;

public final class ScatterSetWrapper implements a, Set {
    public static final int $stable = 8;
    public final ScatterSet b;

    public ScatterSetWrapper(ScatterSet scatterSet0) {
        super();
        this.b = scatterSet0;
    }

    @Override
    public boolean add(Object object0) {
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
    public boolean contains(Object object0) {
        return this.b.contains(object0);
    }

    @Override
    public boolean containsAll(Collection collection0) {
        if(!(collection0 instanceof Collection) || !collection0.isEmpty()) {
            for(Object object0: collection0) {
                if(!this.b.contains(object0)) {
                    return false;
                }
                if(false) {
                    break;
                }
            }
        }
        return true;
    }

    public final ScatterSet getSet$runtime_release() {
        return this.b;
    }

    public int getSize() {
        return this.b.getSize();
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
                ScatterSetWrapper.this = scatterSetWrapper0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.runtime.collection.ScatterSetWrapper.iterator.1(ScatterSetWrapper.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((v)object0), ((d)object1));
            }

            public final Object invoke(v v0, d d0) {
                return ((androidx.compose.runtime.collection.ScatterSetWrapper.iterator.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                int v2;
                int v1;
                long[] arr_v;
                Object[] arr_object;
                v v0;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        v0 = (v)this.L$0;
                        ScatterSet scatterSet0 = ScatterSetWrapper.this.getSet$runtime_release();
                        arr_object = scatterSet0.elements;
                        arr_v = scatterSet0.metadata;
                        v1 = arr_v.length - 2;
                        if(v1 >= 0) {
                            v2 = 0;
                            goto label_43;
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
                        Object[] arr_object1 = (Object[])this.L$1;
                        v v7 = (v)this.L$0;
                        r.throwOnFailure(object0);
                    alab1:
                        while(true) {
                            while(true) {
                                v5 >>= 8;
                                ++v3;
                            label_23:
                                if(v3 >= v4) {
                                    break alab1;
                                }
                                if((0xFFL & v5) >= 0x80L) {
                                    break;
                                }
                                this.L$0 = v7;
                                this.L$1 = arr_object1;
                                this.L$2 = arr_v1;
                                this.I$0 = v6;
                                this.I$1 = v2;
                                this.J$0 = v5;
                                this.I$2 = v4;
                                this.I$3 = v3;
                                this.label = 1;
                                if(v7.yield(arr_object1[(v2 << 3) + v3], this) != object1) {
                                    break;
                                }
                                return object1;
                            }
                        }
                        if(v4 == 8) {
                            v1 = v6;
                            arr_v = arr_v1;
                            arr_object = arr_object1;
                            v0 = v7;
                            while(true) {
                                if(v2 == v1) {
                                    break;
                                }
                                ++v2;
                            label_43:
                                long v8 = arr_v[v2];
                                if((~v8 << 7 & v8 & 0x8080808080808080L) == 0x8080808080808080L) {
                                    continue;
                                }
                                v7 = v0;
                                v3 = 0;
                                arr_v1 = arr_v;
                                v6 = v1;
                                v4 = 8 - (~(v2 - v1) >>> 0x1F);
                                arr_object1 = arr_object;
                                v5 = v8;
                                goto label_23;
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
        return kotlin.jvm.internal.r.toArray(this, arr_object);
    }
}

