package androidx.room.coroutines;

import B1.c;
import U7.p;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.time.DurationUnit;
import kotlin.time.i;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;
import z1.e;

public final class ConnectionPoolImpl implements g {
    public final Pool b;
    public final Pool c;
    public final ThreadLocal d;
    public final AtomicBoolean e;
    public long f;
    public boolean g;

    public ConnectionPoolImpl(c c0, String s) {
        A.checkNotNullParameter(c0, "driver");
        A.checkNotNullParameter(s, "fileName");
        super();
        this.d = new ThreadLocal();
        this.e = new AtomicBoolean(false);
        this.f = i.toDuration(30, DurationUnit.SECONDS);
        Pool pool0 = new Pool(1, new h(c0, s, 2));
        this.b = pool0;
        this.c = pool0;
    }

    public ConnectionPoolImpl(c c0, String s, int v, int v1) {
        A.checkNotNullParameter(c0, "driver");
        A.checkNotNullParameter(s, "fileName");
        super();
        this.d = new ThreadLocal();
        this.e = new AtomicBoolean(false);
        this.f = i.toDuration(30, DurationUnit.SECONDS);
        if(v <= 0) {
            throw new IllegalArgumentException("Maximum number of readers must be greater than 0");
        }
        if(v1 <= 0) {
            throw new IllegalArgumentException("Maximum number of writers must be greater than 0");
        }
        this.b = new Pool(v, new h(c0, s, 0));
        this.c = new Pool(v1, new h(c0, s, 1));
    }

    @Override  // androidx.room.coroutines.g
    public void close() {
        if(this.e.compareAndSet(false, true)) {
            this.b.close();
            this.c.close();
        }
    }

    public final boolean getThrowOnTimeout$room_runtime_release() {
        return this.g;
    }

    public final long getTimeout-UwyO8pc$room_runtime_release() {
        return this.f;
    }

    public final void setThrowOnTimeout$room_runtime_release(boolean z) {
        this.g = z;
    }

    public final void setTimeout-LRDsOJo$room_runtime_release(long v) {
        this.f = v;
    }

    @Override  // androidx.room.coroutines.g
    public Object useConnection(boolean z, p p0, d d0) {
        Throwable throwable1;
        Ref.ObjectRef ref$ObjectRef1;
        Pool pool0;
        Ref.ObjectRef ref$ObjectRef0;
        m m1;
        ConnectionPoolImpl connectionPoolImpl0;
        p p1;
        Pool pool1;
        Ref.ObjectRef ref$ObjectRef2;
        Object object2;
        m m3;
        androidx.room.coroutines.ConnectionPoolImpl.useConnection.1 connectionPoolImpl$useConnection$10;
        if(d0 instanceof androidx.room.coroutines.ConnectionPoolImpl.useConnection.1) {
            connectionPoolImpl$useConnection$10 = (androidx.room.coroutines.ConnectionPoolImpl.useConnection.1)d0;
            int v = connectionPoolImpl$useConnection$10.label;
            if((v & 0x80000000) == 0) {
                connectionPoolImpl$useConnection$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    boolean Z$0;
                    int label;
                    Object result;

                    {
                        ConnectionPoolImpl.this = connectionPoolImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return ConnectionPoolImpl.this.useConnection(false, null, this);
                    }
                };
            }
            else {
                connectionPoolImpl$useConnection$10.label = v ^ 0x80000000;
            }
        }
        else {
            connectionPoolImpl$useConnection$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                boolean Z$0;
                int label;
                Object result;

                {
                    ConnectionPoolImpl.this = connectionPoolImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return ConnectionPoolImpl.this.useConnection(false, null, this);
                }
            };
        }
        Object object0 = connectionPoolImpl$useConnection$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        boolean z1 = true;
        switch(connectionPoolImpl$useConnection$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(this.e.get()) {
                    throw androidx.compose.ui.contentcapture.a.x(21, "Connection pool is closed");
                }
                ThreadLocal threadLocal0 = this.d;
                PooledConnectionImpl pooledConnectionImpl0 = (PooledConnectionImpl)threadLocal0.get();
                if(pooledConnectionImpl0 == null) {
                    f f0 = (f)connectionPoolImpl$useConnection$10.getContext().get(f.Key);
                    pooledConnectionImpl0 = f0 == null ? null : f0.getConnectionWrapper();
                }
                if(pooledConnectionImpl0 != null) {
                    if(!z && pooledConnectionImpl0.isReadOnly()) {
                        throw androidx.compose.ui.contentcapture.a.x(1, "Cannot upgrade connection from reader to writer");
                    }
                    if(connectionPoolImpl$useConnection$10.getContext().get(f.Key) == null) {
                        m m2 = new f(pooledConnectionImpl0).plus(e.asContextElement(threadLocal0, pooledConnectionImpl0));
                        androidx.room.coroutines.ConnectionPoolImpl.useConnection.2 connectionPoolImpl$useConnection$20 = new p(pooledConnectionImpl0, null) {
                            final p $block;
                            final PooledConnectionImpl $confinedConnection;
                            int label;

                            {
                                this.$block = p0;
                                this.$confinedConnection = pooledConnectionImpl0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.room.coroutines.ConnectionPoolImpl.useConnection.2(this.$block, this.$confinedConnection, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.room.coroutines.ConnectionPoolImpl.useConnection.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        this.label = 1;
                                        object0 = this.$block.invoke(this.$confinedConnection, this);
                                        return object0 == object1 ? object1 : object0;
                                    }
                                    case 1: {
                                        r.throwOnFailure(object0);
                                        return object0;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                            }
                        };
                        connectionPoolImpl$useConnection$10.label = 1;
                        object0 = j.withContext(m2, connectionPoolImpl$useConnection$20, connectionPoolImpl$useConnection$10);
                        return object0 == object1 ? object1 : object0;
                    }
                    connectionPoolImpl$useConnection$10.label = 2;
                    object0 = p0.invoke(pooledConnectionImpl0, connectionPoolImpl$useConnection$10);
                    return object0 == object1 ? object1 : object0;
                }
                Pool pool2 = z ? this.b : this.c;
                ref$ObjectRef1 = new Ref.ObjectRef();
                try {
                    m3 = connectionPoolImpl$useConnection$10.getContext();
                    long v1 = this.f;
                    G9.h h0 = new G9.h(this, z, 1);
                    connectionPoolImpl$useConnection$10.L$0 = this;
                    connectionPoolImpl$useConnection$10.L$1 = p0;
                    connectionPoolImpl$useConnection$10.L$2 = pool2;
                    connectionPoolImpl$useConnection$10.L$3 = ref$ObjectRef1;
                    connectionPoolImpl$useConnection$10.L$4 = m3;
                    connectionPoolImpl$useConnection$10.L$5 = ref$ObjectRef1;
                    connectionPoolImpl$useConnection$10.Z$0 = z;
                    connectionPoolImpl$useConnection$10.label = 3;
                    object2 = pool2.acquireWithTimeout-KLykuaI(v1, h0, connectionPoolImpl$useConnection$10);
                }
                catch(Throwable throwable3) {
                    throwable1 = throwable3;
                    pool0 = pool2;
                    throw throwable1;
                }
                if(object2 == object1) {
                    return object1;
                }
                connectionPoolImpl0 = this;
                p1 = p0;
                ref$ObjectRef2 = ref$ObjectRef1;
                pool1 = pool2;
                object0 = object2;
                m1 = m3;
                try {
                label_85:
                    androidx.room.coroutines.j j0 = ((androidx.room.coroutines.j)object0).markAcquired(m1);
                    if(connectionPoolImpl0.b == connectionPoolImpl0.c || !z) {
                        z1 = false;
                    }
                    ref$ObjectRef2.element = new PooledConnectionImpl(j0, z1);
                    Object object3 = ref$ObjectRef1.element;
                    if(object3 == null) {
                        throw new IllegalArgumentException("Required value was null.");
                    }
                    m m4 = new f(((PooledConnectionImpl)object3)).plus(e.asContextElement(connectionPoolImpl0.d, ((PooledConnectionImpl)object3)));
                    androidx.room.coroutines.ConnectionPoolImpl.useConnection.4 connectionPoolImpl$useConnection$40 = new p(ref$ObjectRef1, null) {
                        final p $block;
                        final Ref.ObjectRef $connection;
                        int label;

                        {
                            this.$block = p0;
                            this.$connection = ref$ObjectRef0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new androidx.room.coroutines.ConnectionPoolImpl.useConnection.4(this.$block, this.$connection, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((V)object0), ((d)object1));
                        }

                        public final Object invoke(V v0, d d0) {
                            return ((androidx.room.coroutines.ConnectionPoolImpl.useConnection.4)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    this.label = 1;
                                    object0 = this.$block.invoke(this.$connection.element, this);
                                    return object0 == object1 ? object1 : object0;
                                }
                                case 1: {
                                    r.throwOnFailure(object0);
                                    return object0;
                                }
                                default: {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                            }
                        }
                    };
                    connectionPoolImpl$useConnection$10.L$0 = pool1;
                    connectionPoolImpl$useConnection$10.L$1 = ref$ObjectRef1;
                    connectionPoolImpl$useConnection$10.L$2 = null;
                    connectionPoolImpl$useConnection$10.L$3 = null;
                    connectionPoolImpl$useConnection$10.L$4 = null;
                    connectionPoolImpl$useConnection$10.L$5 = null;
                    connectionPoolImpl$useConnection$10.label = 4;
                    object0 = j.withContext(m4, connectionPoolImpl$useConnection$40, connectionPoolImpl$useConnection$10);
                    goto label_117;
                }
                catch(Throwable throwable4) {
                    throwable1 = throwable4;
                }
            label_105:
                pool0 = pool1;
                try {
                    throw throwable1;
                }
                catch(Throwable throwable5) {
                    try {
                        PooledConnectionImpl pooledConnectionImpl1 = (PooledConnectionImpl)ref$ObjectRef1.element;
                        if(pooledConnectionImpl1 != null) {
                            pooledConnectionImpl1.markRecycled();
                            pooledConnectionImpl1.getDelegate().markReleased();
                            pool0.recycle(pooledConnectionImpl1.getDelegate());
                        }
                    }
                    catch(Throwable throwable6) {
                        kotlin.g.addSuppressed(throwable1, throwable6);
                    }
                    throw throwable5;
                }
            label_117:
                if(object0 == object1) {
                    return object1;
                }
                ref$ObjectRef0 = ref$ObjectRef1;
                pool0 = pool1;
                try {
                label_121:
                    PooledConnectionImpl pooledConnectionImpl2 = (PooledConnectionImpl)ref$ObjectRef0.element;
                    if(pooledConnectionImpl2 != null) {
                        pooledConnectionImpl2.markRecycled();
                        pooledConnectionImpl2.getDelegate().markReleased();
                        pool0.recycle(pooledConnectionImpl2.getDelegate());
                    }
                }
                catch(Throwable unused_ex) {
                }
                return object0;
            }
            case 1: 
            case 2: {
                r.throwOnFailure(object0);
                return object0;
            }
            case 3: {
                z = connectionPoolImpl$useConnection$10.Z$0;
                ref$ObjectRef2 = (Ref.ObjectRef)connectionPoolImpl$useConnection$10.L$5;
                m m0 = (m)connectionPoolImpl$useConnection$10.L$4;
                Ref.ObjectRef ref$ObjectRef3 = (Ref.ObjectRef)connectionPoolImpl$useConnection$10.L$3;
                pool1 = (Pool)connectionPoolImpl$useConnection$10.L$2;
                p1 = (p)connectionPoolImpl$useConnection$10.L$1;
                connectionPoolImpl0 = (ConnectionPoolImpl)connectionPoolImpl$useConnection$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    m1 = m0;
                    ref$ObjectRef1 = ref$ObjectRef3;
                    goto label_85;
                }
                catch(Throwable throwable2) {
                    throwable1 = throwable2;
                    ref$ObjectRef1 = ref$ObjectRef3;
                    goto label_105;
                }
            }
            case 4: {
                ref$ObjectRef0 = (Ref.ObjectRef)connectionPoolImpl$useConnection$10.L$1;
                pool0 = (Pool)connectionPoolImpl$useConnection$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_121;
                }
                catch(Throwable throwable0) {
                    ref$ObjectRef1 = ref$ObjectRef0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

