package androidx.room.coroutines;

import B1.b;
import U7.a;
import U7.p;
import java.util.List;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.sync.SemaphoreImpl;
import kotlinx.coroutines.sync.SemaphoreKt;
import kotlinx.coroutines.sync.d;

public final class Pool {
    public final int a;
    public final a b;
    public final ReentrantLock c;
    public int d;
    public boolean e;
    public final j[] f;
    public final d g;
    public final androidx.collection.j h;

    public Pool(int v, a a0) {
        A.checkNotNullParameter(a0, "connectionFactory");
        super();
        this.a = v;
        this.b = a0;
        this.c = new ReentrantLock();
        this.f = new j[v];
        this.g = SemaphoreKt.Semaphore$default(v, 0, 2, null);
        this.h = new androidx.collection.j(v);
    }

    public final Object acquire(kotlin.coroutines.d d0) {
        Object object2;
        Pool pool0;
        androidx.room.coroutines.Pool.acquire.1 pool$acquire$10;
        if(d0 instanceof androidx.room.coroutines.Pool.acquire.1) {
            pool$acquire$10 = (androidx.room.coroutines.Pool.acquire.1)d0;
            int v = pool$acquire$10.label;
            if((v & 0x80000000) == 0) {
                pool$acquire$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        Pool.this = pool0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return Pool.this.acquire(this);
                    }
                };
            }
            else {
                pool$acquire$10.label = v ^ 0x80000000;
            }
        }
        else {
            pool$acquire$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    Pool.this = pool0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return Pool.this.acquire(this);
                }
            };
        }
        Object object0 = pool$acquire$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pool$acquire$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pool$acquire$10.L$0 = this;
                pool$acquire$10.label = 1;
                if(((SemaphoreImpl)this.g).acquire(pool$acquire$10) == object1) {
                    return object1;
                }
                pool0 = this;
                break;
            }
            case 1: {
                pool0 = (Pool)pool$acquire$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            ReentrantLock reentrantLock0 = pool0.c;
            androidx.collection.j j0 = pool0.h;
            reentrantLock0.lock();
            try {
                if(pool0.e) {
                    B1.a.throwSQLiteException(21, "Connection pool is closed");
                    throw new KotlinNothingValueException();
                }
                if(j0.isEmpty() && pool0.d < pool0.a) {
                    j j1 = new j(((b)pool0.b.invoke()), null, 2, null);
                    int v1 = pool0.d;
                    pool0.d = v1 + 1;
                    pool0.f[v1] = j1;
                    j0.addLast(j1);
                }
                object2 = (j)j0.popFirst();
            }
            catch(Throwable throwable1) {
                reentrantLock0.unlock();
                throw throwable1;
            }
            reentrantLock0.unlock();
            return object2;
        }
        catch(Throwable throwable0) {
            ((SemaphoreImpl)pool0.g).release();
            throw throwable0;
        }
    }

    public final Object acquireWithTimeout-KLykuaI(long v, a a0, kotlin.coroutines.d d0) {
        Ref.ObjectRef ref$ObjectRef2;
        a a1;
        Ref.ObjectRef ref$ObjectRef0;
        Pool pool0;
        androidx.room.coroutines.Pool.acquireWithTimeout.1 pool$acquireWithTimeout$10;
        if(d0 instanceof androidx.room.coroutines.Pool.acquireWithTimeout.1) {
            pool$acquireWithTimeout$10 = (androidx.room.coroutines.Pool.acquireWithTimeout.1)d0;
            int v1 = pool$acquireWithTimeout$10.label;
            if((v1 & 0x80000000) == 0) {
                pool$acquireWithTimeout$10 = new ContinuationImpl(d0) {
                    long J$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        Pool.this = pool0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return Pool.this.acquireWithTimeout-KLykuaI(0L, null, this);
                    }
                };
            }
            else {
                pool$acquireWithTimeout$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            pool$acquireWithTimeout$10 = new ContinuationImpl(d0) {
                long J$0;
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    Pool.this = pool0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return Pool.this.acquireWithTimeout-KLykuaI(0L, null, this);
                }
            };
        }
        Object object0 = pool$acquireWithTimeout$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(pool$acquireWithTimeout$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                pool0 = this;
                goto label_42;
            }
            case 1: {
                v = pool$acquireWithTimeout$10.J$0;
                ref$ObjectRef0 = (Ref.ObjectRef)pool$acquireWithTimeout$10.L$2;
                a1 = (a)pool$acquireWithTimeout$10.L$1;
                pool0 = (Pool)pool$acquireWithTimeout$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                    goto label_55;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            Ref.ObjectRef ref$ObjectRef1 = ref$ObjectRef0;
            a0 = a1;
            androidx.room.coroutines.Pool.acquireWithTimeout.1 pool$acquireWithTimeout$11 = pool$acquireWithTimeout$10;
            Throwable throwable1 = null;
            while(true) {
                try {
                    if(throwable1 instanceof TimeoutCancellationException) {
                        a0.invoke();
                    }
                    else {
                        if(throwable1 != null) {
                            throw throwable1;
                        }
                        Object object2 = ref$ObjectRef1.element;
                        if(object2 != null) {
                            return object2;
                        }
                    }
                    pool$acquireWithTimeout$10 = pool$acquireWithTimeout$11;
                    goto label_42;
                }
                catch(Throwable throwable2) {
                }
                j j0 = (j)ref$ObjectRef1.element;
                if(j0 != null) {
                    pool0.recycle(j0);
                }
                throw throwable2;
            label_42:
                ref$ObjectRef2 = new Ref.ObjectRef();
                try {
                    androidx.room.coroutines.Pool.acquireWithTimeout.2 pool$acquireWithTimeout$20 = new p(pool0, null) {
                        final Ref.ObjectRef $connection;
                        Object L$0;
                        int label;

                        {
                            this.$connection = ref$ObjectRef0;
                            Pool.this = pool0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                            return new androidx.room.coroutines.Pool.acquireWithTimeout.2(this.$connection, Pool.this, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((kotlin.coroutines.d)object1));
                        }

                        public final Object invoke(V v0, kotlin.coroutines.d d0) {
                            return ((androidx.room.coroutines.Pool.acquireWithTimeout.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Ref.ObjectRef ref$ObjectRef1;
                            Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    Ref.ObjectRef ref$ObjectRef0 = this.$connection;
                                    this.L$0 = ref$ObjectRef0;
                                    this.label = 1;
                                    Object object2 = Pool.this.acquire(this);
                                    if(object2 == object1) {
                                        return object1;
                                    }
                                    ref$ObjectRef1 = ref$ObjectRef0;
                                    object0 = object2;
                                    break;
                                }
                                case 1: {
                                    ref$ObjectRef1 = (Ref.ObjectRef)this.L$0;
                                    r.throwOnFailure(object0);
                                    break;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                            ref$ObjectRef1.element = object0;
                            return L.INSTANCE;
                        }
                    };
                    pool$acquireWithTimeout$10.L$0 = pool0;
                    pool$acquireWithTimeout$10.L$1 = a0;
                    pool$acquireWithTimeout$10.L$2 = ref$ObjectRef2;
                    pool$acquireWithTimeout$10.J$0 = v;
                    pool$acquireWithTimeout$10.label = 1;
                    if(TimeoutKt.withTimeout-KLykuaI(v, pool$acquireWithTimeout$20, pool$acquireWithTimeout$10) != object1) {
                        break;
                    }
                    return object1;
                }
                catch(Throwable throwable3) {
                    a1 = a0;
                    ref$ObjectRef0 = ref$ObjectRef2;
                    throwable0 = throwable3;
                }
            label_55:
                ref$ObjectRef1 = ref$ObjectRef0;
                a0 = a1;
                pool$acquireWithTimeout$11 = pool$acquireWithTimeout$10;
                throwable1 = throwable0;
            }
            a1 = a0;
            ref$ObjectRef0 = ref$ObjectRef2;
        }
    }

    public final void close() {
        ReentrantLock reentrantLock0 = this.c;
        reentrantLock0.lock();
        try {
            this.e = true;
            j[] arr_j = this.f;
            for(int v = 0; v < arr_j.length; ++v) {
                j j0 = arr_j[v];
                if(j0 != null) {
                    j0.close();
                }
            }
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
    }

    public final void dump(StringBuilder stringBuilder0) {
        androidx.collection.j j0 = this.h;
        A.checkNotNullParameter(stringBuilder0, "builder");
        ReentrantLock reentrantLock0 = this.c;
        reentrantLock0.lock();
        try {
            List list0 = f0.createListBuilder();
            int v = j0.size();
            int v1 = 0;
            for(int v2 = 0; v2 < v; ++v2) {
                list0.add(j0.get(v2));
            }
            List list1 = f0.build(list0);
            stringBuilder0.append('\t' + this.toString() + " (");
            stringBuilder0.append("capacity=" + this.a + ", ");
            stringBuilder0.append("permits=" + ((SemaphoreImpl)this.g).getAvailablePermits() + ", ");
            stringBuilder0.append("queue=(size=" + list1.size() + ")[" + s0.joinToString$default(list1, null, null, null, 0, null, null, 0x3F, null) + "], ");
            stringBuilder0.append(")");
            stringBuilder0.append('\n');
            j[] arr_j = this.f;
            int v3 = 0;
            while(true) {
                if(v1 >= arr_j.length) {
                    goto label_33;
                }
                j j1 = arr_j[v1];
                ++v3;
                stringBuilder0.append("\t\t[" + v3 + "] - " + (j1 == null ? null : j1.toString()));
                stringBuilder0.append('\n');
                if(j1 != null) {
                    j1.dump(stringBuilder0);
                }
                ++v1;
            }
        }
        catch(Throwable throwable0) {
        }
        reentrantLock0.unlock();
        throw throwable0;
    label_33:
        reentrantLock0.unlock();
    }

    public final int getCapacity() {
        return this.a;
    }

    public final a getConnectionFactory() {
        return this.b;
    }

    public final void recycle(j j0) {
        A.checkNotNullParameter(j0, "connection");
        ReentrantLock reentrantLock0 = this.c;
        reentrantLock0.lock();
        try {
            this.h.addLast(j0);
        }
        catch(Throwable throwable0) {
            reentrantLock0.unlock();
            throw throwable0;
        }
        reentrantLock0.unlock();
        ((SemaphoreImpl)this.g).release();
    }
}

