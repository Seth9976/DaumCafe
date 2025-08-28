package androidx.datastore.core;

import U7.p;
import U7.q;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.Result;
import kotlin.collections.h0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.n;
import kotlin.r;
import kotlinx.coroutines.B;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.o1;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public final class DataStoreImpl implements i {
    public static final k Companion;
    public final I a;
    public final e b;
    public final V c;
    public final h d;
    public final b e;
    public int f;
    public N0 g;
    public final o h;
    public final l i;
    public final kotlin.l j;
    public final kotlin.l k;
    public final SimpleActor l;

    static {
        DataStoreImpl.Companion = new k(null);
    }

    public DataStoreImpl(I i0, List list0, e e0, V v0) {
        A.checkNotNullParameter(i0, "storage");
        A.checkNotNullParameter(list0, "initTasksList");
        A.checkNotNullParameter(e0, "corruptionHandler");
        A.checkNotNullParameter(v0, "scope");
        super();
        this.a = i0;
        this.b = e0;
        this.c = v0;
        this.d = j.flow(new p(null) {
            private Object L$0;
            Object L$1;
            int label;

            {
                DataStoreImpl.this = dataStoreImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.datastore.core.DataStoreImpl.data.1(DataStoreImpl.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.flow.i)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.flow.i i0, d d0) {
                return ((androidx.datastore.core.DataStoreImpl.data.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                H h0;
                kotlinx.coroutines.flow.i i1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        kotlinx.coroutines.flow.i i0 = (kotlinx.coroutines.flow.i)this.L$0;
                        this.L$0 = i0;
                        this.label = 1;
                        Object object2 = DataStoreImpl.access$readState(DataStoreImpl.this, false, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        i1 = i0;
                        object0 = object2;
                        goto label_17;
                    }
                    case 1: {
                        i1 = (kotlinx.coroutines.flow.i)this.L$0;
                        r.throwOnFailure(object0);
                    label_17:
                        h0 = (H)object0;
                        if(h0 instanceof f) {
                            this.L$0 = i1;
                            this.L$1 = h0;
                            this.label = 2;
                            if(i1.emit(((f)h0).getValue(), this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            if(h0 instanceof K) {
                                throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                            }
                            if(h0 instanceof C) {
                                throw ((C)h0).getReadException();
                            }
                            if(h0 instanceof s) {
                                return L.INSTANCE;
                            }
                        }
                        break;
                    }
                    case 2: {
                        H h1 = (H)this.L$1;
                        kotlinx.coroutines.flow.i i2 = (kotlinx.coroutines.flow.i)this.L$0;
                        r.throwOnFailure(object0);
                        h0 = h1;
                        i1 = i2;
                        break;
                    }
                    case 3: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                h h2 = j.onCompletion(new m(j.dropWhile(j.takeWhile(j.onStart(DataStoreImpl.access$getInMemoryCache$p(DataStoreImpl.this).getFlow(), new p(null) {
                    int label;

                    {
                        DataStoreImpl.this = dataStoreImpl0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.datastore.core.DataStoreImpl.data.1.1(DataStoreImpl.this, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((kotlinx.coroutines.flow.i)object0), ((d)object1));
                    }

                    public final Object invoke(kotlinx.coroutines.flow.i i0, d d0) {
                        return ((androidx.datastore.core.DataStoreImpl.data.1.1)this.create(i0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return DataStoreImpl.access$incrementCollector(DataStoreImpl.this, this) == object1 ? object1 : L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                }), new p() {
                    Object L$0;
                    int label;

                    {
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.datastore.core.DataStoreImpl.data.1.2(d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, d d0) {
                        return ((androidx.datastore.core.DataStoreImpl.data.1.2)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        return O7.a.boxBoolean(!(((H)this.L$0) instanceof s));
                    }
                }), new p(null) {
                    final H $startState;
                    Object L$0;
                    int label;

                    {
                        this.$startState = h0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.datastore.core.DataStoreImpl.data.1.3(this.$startState, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(H h0, d d0) {
                        return ((androidx.datastore.core.DataStoreImpl.data.1.3)this.create(h0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((H)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        H h0 = (H)this.L$0;
                        return !(h0 instanceof f) || h0.getVersion() > this.$startState.getVersion() ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
                    }
                })), new q(null) {
                    int label;

                    {
                        DataStoreImpl.this = dataStoreImpl0;
                        super(3, d0);
                    }

                    @Override  // U7.q
                    public Object invoke(Object object0, Object object1, Object object2) {
                        return this.invoke(((kotlinx.coroutines.flow.i)object0), ((Throwable)object1), ((d)object2));
                    }

                    public final Object invoke(kotlinx.coroutines.flow.i i0, Throwable throwable0, d d0) {
                        return new androidx.datastore.core.DataStoreImpl.data.1.5(DataStoreImpl.this, d0).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                return DataStoreImpl.access$decrementCollector(DataStoreImpl.this, this) == object1 ? object1 : L.INSTANCE;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                return L.INSTANCE;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                    }
                });
                this.L$0 = null;
                this.L$1 = null;
                this.label = 3;
                return j.emitAll(i1, h2, this) == object1 ? object1 : L.INSTANCE;
            }
        });
        this.e = MutexKt.Mutex$default(false, 1, null);
        this.h = new o();
        this.i = new l(this, list0);
        this.j = n.lazy(new U7.a() {
            {
                DataStoreImpl.this = dataStoreImpl0;
                super(0);
            }

            public final J invoke() {
                return DataStoreImpl.access$getStorage$p(DataStoreImpl.this).createConnection();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        this.k = n.lazy(new U7.a() {
            {
                DataStoreImpl.this = dataStoreImpl0;
                super(0);
            }

            public final u invoke() {
                return DataStoreImpl.this.getStorageConnection$datastore_core_release().getCoordinator();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
        androidx.datastore.core.DataStoreImpl.writeActor.1 dataStoreImpl$writeActor$10 = new U7.l() {
            {
                DataStoreImpl.this = dataStoreImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                if(throwable0 != null) {
                    s s0 = new s(throwable0);
                    DataStoreImpl.access$getInMemoryCache$p(DataStoreImpl.this).tryUpdate(s0);
                }
                if(DataStoreImpl.access$getStorageConnectionDelegate$p(DataStoreImpl.this).isInitialized()) {
                    DataStoreImpl.this.getStorageConnection$datastore_core_release().close();
                }
            }
        };
        androidx.datastore.core.DataStoreImpl.writeActor.3 dataStoreImpl$writeActor$30 = new p(null) {
            Object L$0;
            int label;

            {
                DataStoreImpl.this = dataStoreImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.datastore.core.DataStoreImpl.writeActor.3(DataStoreImpl.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(x x0, d d0) {
                return ((androidx.datastore.core.DataStoreImpl.writeActor.3)this.create(x0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((x)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return DataStoreImpl.access$handleUpdate(DataStoreImpl.this, ((x)this.L$0), this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        this.l = new SimpleActor(v0, dataStoreImpl$writeActor$10, androidx.datastore.core.DataStoreImpl.writeActor.2.INSTANCE, dataStoreImpl$writeActor$30);

        @Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001A\u00020\u0005\"\u0004\b\u0000\u0010\u00002\f\u0010\u0002\u001A\b\u0012\u0004\u0012\u00028\u00000\u00012\b\u0010\u0004\u001A\u0004\u0018\u00010\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "Landroidx/datastore/core/x;", "msg", "", "ex", "Lkotlin/L;", "invoke", "(Landroidx/datastore/core/x;Ljava/lang/Throwable;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.datastore.core.DataStoreImpl.writeActor.2 extends Lambda implements p {
            public static final androidx.datastore.core.DataStoreImpl.writeActor.2 INSTANCE;

            static {
                androidx.datastore.core.DataStoreImpl.writeActor.2.INSTANCE = new androidx.datastore.core.DataStoreImpl.writeActor.2();
            }

            public androidx.datastore.core.DataStoreImpl.writeActor.2() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                this.invoke(((x)object0), ((Throwable)object1));
                return L.INSTANCE;
            }

            public final void invoke(x x0, Throwable throwable0) {
                A.checkNotNullParameter(x0, "msg");
                kotlinx.coroutines.A a0 = x0.getAck();
                if(throwable0 == null) {
                    throwable0 = new CancellationException("DataStore scope was cancelled before updateData could complete");
                }
                ((B)a0).completeExceptionally(throwable0);
            }
        }

    }

    public DataStoreImpl(I i0, List list0, e e0, V v0, int v1, kotlin.jvm.internal.s s0) {
        if((v1 & 2) != 0) {
            list0 = h0.emptyList();
        }
        if((v1 & 4) != 0) {
            e0 = new S0.a();
        }
        if((v1 & 8) != 0) {
            v0 = W.CoroutineScope(androidx.datastore.core.a.ioDispatcher().plus(o1.SupervisorJob$default(null, 1, null)));
        }
        this(i0, list0, e0, v0);
    }

    public final u a() {
        return (u)this.k.getValue();
    }

    public static final Object access$decrementCollector(DataStoreImpl dataStoreImpl0, d d0) {
        b b0;
        DataStoreImpl.decrementCollector.1 dataStoreImpl$decrementCollector$10;
        dataStoreImpl0.getClass();
        if(d0 instanceof DataStoreImpl.decrementCollector.1) {
            dataStoreImpl$decrementCollector$10 = (DataStoreImpl.decrementCollector.1)d0;
            int v = dataStoreImpl$decrementCollector$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreImpl$decrementCollector$10 = new DataStoreImpl.decrementCollector.1(dataStoreImpl0, d0);
            }
            else {
                dataStoreImpl$decrementCollector$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreImpl$decrementCollector$10 = new DataStoreImpl.decrementCollector.1(dataStoreImpl0, d0);
        }
        Object object0 = dataStoreImpl$decrementCollector$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dataStoreImpl$decrementCollector$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                dataStoreImpl$decrementCollector$10.L$0 = dataStoreImpl0;
                b0 = dataStoreImpl0.e;
                dataStoreImpl$decrementCollector$10.L$1 = b0;
                dataStoreImpl$decrementCollector$10.label = 1;
                if(b0.lock(null, dataStoreImpl$decrementCollector$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                b b1 = (b)dataStoreImpl$decrementCollector$10.L$1;
                DataStoreImpl dataStoreImpl1 = (DataStoreImpl)dataStoreImpl$decrementCollector$10.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                dataStoreImpl0 = dataStoreImpl1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        int v1 = dataStoreImpl0.f - 1;
        dataStoreImpl0.f = v1;
        if(v1 == 0) {
            try {
                N0 n00 = dataStoreImpl0.g;
                if(n00 != null) {
                    L0.cancel$default(n00, null, 1, null);
                }
                dataStoreImpl0.g = null;
                goto label_37;
            }
            catch(Throwable throwable0) {
            }
            b0.unlock(null);
            throw throwable0;
        }
    label_37:
        b0.unlock(null);
        return L.INSTANCE;
    }

    public static final Object access$doWithWriteFileLock(DataStoreImpl dataStoreImpl0, boolean z, U7.l l0, d d0) {
        if(z) {
            dataStoreImpl0.getClass();
            return l0.invoke(d0);
        }
        return dataStoreImpl0.a().lock(new DataStoreImpl.doWithWriteFileLock.3(l0, null), d0);
    }

    public static final l access$getReadAndInit$p(DataStoreImpl dataStoreImpl0) {
        return dataStoreImpl0.i;
    }

    public static final I access$getStorage$p(DataStoreImpl dataStoreImpl0) {
        return dataStoreImpl0.a;
    }

    public static final kotlin.l access$getStorageConnectionDelegate$p(DataStoreImpl dataStoreImpl0) {
        return dataStoreImpl0.j;
    }

    public static final Object access$handleUpdate(DataStoreImpl dataStoreImpl0, x x0, d d0) {
        Object object3;
        p p0;
        kotlinx.coroutines.A a1;
        Object object2;
        kotlinx.coroutines.A a0;
        DataStoreImpl.handleUpdate.1 dataStoreImpl$handleUpdate$10;
        dataStoreImpl0.getClass();
        if(d0 instanceof DataStoreImpl.handleUpdate.1) {
            dataStoreImpl$handleUpdate$10 = (DataStoreImpl.handleUpdate.1)d0;
            int v = dataStoreImpl$handleUpdate$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreImpl$handleUpdate$10 = new DataStoreImpl.handleUpdate.1(dataStoreImpl0, d0);
            }
            else {
                dataStoreImpl$handleUpdate$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreImpl$handleUpdate$10 = new DataStoreImpl.handleUpdate.1(dataStoreImpl0, d0);
        }
        Object object0 = dataStoreImpl$handleUpdate$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        boolean z = true;
        switch(dataStoreImpl$handleUpdate$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                a0 = x0.getAck();
                try {
                    H h0 = dataStoreImpl0.h.getCurrentState();
                    if(h0 instanceof f) {
                        dataStoreImpl$handleUpdate$10.L$0 = a0;
                        dataStoreImpl$handleUpdate$10.label = 1;
                        goto label_36;
                    }
                    else {
                        if(!(h0 instanceof C)) {
                            z = h0 instanceof K;
                        }
                        if(!z) {
                            if(!(h0 instanceof s)) {
                                throw new NoWhenBranchMatchedException();
                            }
                            throw ((s)h0).getFinalException();
                        }
                        if(h0 != x0.getLastState()) {
                            A.checkNotNull(h0, "null cannot be cast to non-null type androidx.datastore.core.ReadException<T of androidx.datastore.core.DataStoreImpl.handleUpdate$lambda$2>");
                            throw ((C)h0).getReadException();
                        }
                        dataStoreImpl$handleUpdate$10.L$0 = x0;
                        dataStoreImpl$handleUpdate$10.L$1 = dataStoreImpl0;
                        dataStoreImpl$handleUpdate$10.L$2 = a0;
                        dataStoreImpl$handleUpdate$10.label = 2;
                        if(dataStoreImpl0.b(dataStoreImpl$handleUpdate$10) == object1) {
                            return object1;
                        }
                        goto label_48;
                    }
                    goto label_64;
                }
                catch(Throwable throwable0) {
                    goto label_55;
                }
                try {
                label_36:
                    object2 = dataStoreImpl0.a().lock(new DataStoreImpl.transformAndWrite.2(dataStoreImpl0, x0.getCallerContext(), x0.getTransform(), null), dataStoreImpl$handleUpdate$10);
                    if(object2 == object1) {
                        return object1;
                    }
                    goto label_64;
                }
                catch(Throwable throwable1) {
                    goto label_59;
                }
                return object1;
            }
            case 1: {
                a1 = (kotlinx.coroutines.A)dataStoreImpl$handleUpdate$10.L$0;
                goto label_68;
            }
            case 2: {
                a1 = (kotlinx.coroutines.A)dataStoreImpl$handleUpdate$10.L$2;
                DataStoreImpl dataStoreImpl1 = (DataStoreImpl)dataStoreImpl$handleUpdate$10.L$1;
                x x1 = (x)dataStoreImpl$handleUpdate$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    a0 = a1;
                    dataStoreImpl0 = dataStoreImpl1;
                    x0 = x1;
                }
                catch(Throwable throwable0) {
                    break;
                }
                try {
                label_48:
                    p0 = x0.getTransform();
                    dataStoreImpl$handleUpdate$10.L$0 = a0;
                    dataStoreImpl$handleUpdate$10.L$1 = null;
                    dataStoreImpl$handleUpdate$10.L$2 = null;
                    dataStoreImpl$handleUpdate$10.label = 3;
                }
                catch(Throwable throwable0) {
                label_55:
                    goto label_60;
                }
                try {
                    object2 = dataStoreImpl0.a().lock(new DataStoreImpl.transformAndWrite.2(dataStoreImpl0, x0.getCallerContext(), p0, null), dataStoreImpl$handleUpdate$10);
                    goto label_62;
                }
                catch(Throwable throwable1) {
                label_59:
                    throwable0 = throwable1;
                }
            label_60:
                a1 = a0;
                break;
            label_62:
                if(object2 == object1) {
                    return object1;
                }
            label_64:
                object0 = object2;
                a1 = a0;
                goto label_69;
            }
            case 3: {
                a1 = (kotlinx.coroutines.A)dataStoreImpl$handleUpdate$10.L$0;
                try {
                label_68:
                    r.throwOnFailure(object0);
                label_69:
                    object3 = object0;
                    goto label_73;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        object3 = Result.constructor-impl(r.createFailure(throwable0));
    label_73:
        kotlinx.coroutines.C.completeWith(a1, object3);
        return L.INSTANCE;
    }

    public static final Object access$incrementCollector(DataStoreImpl dataStoreImpl0, d d0) {
        b b0;
        DataStoreImpl.incrementCollector.1 dataStoreImpl$incrementCollector$10;
        dataStoreImpl0.getClass();
        if(d0 instanceof DataStoreImpl.incrementCollector.1) {
            dataStoreImpl$incrementCollector$10 = (DataStoreImpl.incrementCollector.1)d0;
            int v = dataStoreImpl$incrementCollector$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreImpl$incrementCollector$10 = new DataStoreImpl.incrementCollector.1(dataStoreImpl0, d0);
            }
            else {
                dataStoreImpl$incrementCollector$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreImpl$incrementCollector$10 = new DataStoreImpl.incrementCollector.1(dataStoreImpl0, d0);
        }
        Object object0 = dataStoreImpl$incrementCollector$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dataStoreImpl$incrementCollector$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                dataStoreImpl$incrementCollector$10.L$0 = dataStoreImpl0;
                b0 = dataStoreImpl0.e;
                dataStoreImpl$incrementCollector$10.L$1 = b0;
                dataStoreImpl$incrementCollector$10.label = 1;
                if(b0.lock(null, dataStoreImpl$incrementCollector$10) == object1) {
                    return object1;
                }
                break;
            }
            case 1: {
                b b1 = (b)dataStoreImpl$incrementCollector$10.L$1;
                DataStoreImpl dataStoreImpl1 = (DataStoreImpl)dataStoreImpl$incrementCollector$10.L$0;
                r.throwOnFailure(object0);
                b0 = b1;
                dataStoreImpl0 = dataStoreImpl1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        int v1 = dataStoreImpl0.f + 1;
        dataStoreImpl0.f = v1;
        if(v1 == 1) {
            try {
                DataStoreImpl.incrementCollector.2.1 dataStoreImpl$incrementCollector$2$10 = new DataStoreImpl.incrementCollector.2.1(dataStoreImpl0, null);
                dataStoreImpl0.g = kotlinx.coroutines.l.launch$default(dataStoreImpl0.c, null, null, dataStoreImpl$incrementCollector$2$10, 3, null);
            }
            catch(Throwable throwable0) {
                b0.unlock(null);
                throw throwable0;
            }
        }
        b0.unlock(null);
        return L.INSTANCE;
    }

    public static final Object access$readAndInitOrPropagateAndThrowFailure(DataStoreImpl dataStoreImpl0, d d0) {
        return dataStoreImpl0.b(d0);
    }

    public static final Object access$readDataAndUpdateCache(DataStoreImpl dataStoreImpl0, boolean z, d d0) {
        DataStoreImpl dataStoreImpl2;
        H h1;
        DataStoreImpl dataStoreImpl1;
        DataStoreImpl.readDataAndUpdateCache.1 dataStoreImpl$readDataAndUpdateCache$10;
        dataStoreImpl0.getClass();
        if(d0 instanceof DataStoreImpl.readDataAndUpdateCache.1) {
            dataStoreImpl$readDataAndUpdateCache$10 = (DataStoreImpl.readDataAndUpdateCache.1)d0;
            int v = dataStoreImpl$readDataAndUpdateCache$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreImpl$readDataAndUpdateCache$10 = new DataStoreImpl.readDataAndUpdateCache.1(dataStoreImpl0, d0);
            }
            else {
                dataStoreImpl$readDataAndUpdateCache$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreImpl$readDataAndUpdateCache$10 = new DataStoreImpl.readDataAndUpdateCache.1(dataStoreImpl0, d0);
        }
        Object object0 = dataStoreImpl$readDataAndUpdateCache$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dataStoreImpl$readDataAndUpdateCache$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                H h0 = dataStoreImpl0.h.getCurrentState();
                if(h0 instanceof K) {
                    throw new IllegalStateException("This is a bug in DataStore. Please file a bug at: https://issuetracker.google.com/issues/new?component=907884&template=1466542");
                }
                u u0 = dataStoreImpl0.a();
                dataStoreImpl$readDataAndUpdateCache$10.L$0 = dataStoreImpl0;
                dataStoreImpl$readDataAndUpdateCache$10.L$1 = h0;
                dataStoreImpl$readDataAndUpdateCache$10.Z$0 = z;
                dataStoreImpl$readDataAndUpdateCache$10.label = 1;
                Object object2 = u0.getVersion(dataStoreImpl$readDataAndUpdateCache$10);
                if(object2 != object1) {
                    dataStoreImpl1 = dataStoreImpl0;
                    h1 = h0;
                    object0 = object2;
                    goto label_33;
                }
                break;
            }
            case 1: {
                z = dataStoreImpl$readDataAndUpdateCache$10.Z$0;
                h1 = (H)dataStoreImpl$readDataAndUpdateCache$10.L$1;
                dataStoreImpl1 = (DataStoreImpl)dataStoreImpl$readDataAndUpdateCache$10.L$0;
                r.throwOnFailure(object0);
            label_33:
                int v1 = h1 instanceof f ? h1.getVersion() : -1;
                if(h1 instanceof f && ((Number)object0).intValue() == v1) {
                    return h1;
                }
                if(z) {
                    u u1 = dataStoreImpl1.a();
                    DataStoreImpl.readDataAndUpdateCache.3 dataStoreImpl$readDataAndUpdateCache$30 = new DataStoreImpl.readDataAndUpdateCache.3(dataStoreImpl1, null);
                    dataStoreImpl$readDataAndUpdateCache$10.L$0 = dataStoreImpl1;
                    dataStoreImpl$readDataAndUpdateCache$10.L$1 = null;
                    dataStoreImpl$readDataAndUpdateCache$10.label = 2;
                    object0 = u1.lock(dataStoreImpl$readDataAndUpdateCache$30, dataStoreImpl$readDataAndUpdateCache$10);
                    if(object0 != object1) {
                        dataStoreImpl2 = dataStoreImpl1;
                        goto label_60;
                    }
                }
                else {
                    u u2 = dataStoreImpl1.a();
                    DataStoreImpl.readDataAndUpdateCache.4 dataStoreImpl$readDataAndUpdateCache$40 = new DataStoreImpl.readDataAndUpdateCache.4(dataStoreImpl1, v1, null);
                    dataStoreImpl$readDataAndUpdateCache$10.L$0 = dataStoreImpl1;
                    dataStoreImpl$readDataAndUpdateCache$10.L$1 = null;
                    dataStoreImpl$readDataAndUpdateCache$10.label = 3;
                    object0 = u2.tryLock(dataStoreImpl$readDataAndUpdateCache$40, dataStoreImpl$readDataAndUpdateCache$10);
                    if(object0 != object1) {
                        dataStoreImpl2 = dataStoreImpl1;
                        goto label_60;
                    }
                }
                break;
            }
            case 2: {
                dataStoreImpl2 = (DataStoreImpl)dataStoreImpl$readDataAndUpdateCache$10.L$0;
                r.throwOnFailure(object0);
                goto label_60;
            }
            case 3: {
                dataStoreImpl2 = (DataStoreImpl)dataStoreImpl$readDataAndUpdateCache$10.L$0;
                r.throwOnFailure(object0);
            label_60:
                object1 = (H)((Pair)object0).component1();
                if(((Boolean)((Pair)object0).component2()).booleanValue()) {
                    dataStoreImpl2.h.tryUpdate(((H)object1));
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    }

    public static final Object access$readDataFromFileOrDefault(DataStoreImpl dataStoreImpl0, d d0) {
        return StorageConnectionKt.readData(dataStoreImpl0.getStorageConnection$datastore_core_release(), d0);
    }

    public static final Object access$readDataOrHandleCorruption(DataStoreImpl dataStoreImpl0, boolean z, d d0) {
        Ref.ObjectRef ref$ObjectRef2;
        Ref.IntRef ref$IntRef1;
        CorruptionException corruptionException2;
        Object object5;
        Ref.IntRef ref$IntRef0;
        CorruptionException corruptionException1;
        boolean z1;
        DataStoreImpl dataStoreImpl2;
        Ref.ObjectRef ref$ObjectRef0;
        Object object3;
        int v3;
        DataStoreImpl dataStoreImpl1;
        Object object2;
        int v2;
        DataStoreImpl.readDataOrHandleCorruption.1 dataStoreImpl$readDataOrHandleCorruption$10;
        dataStoreImpl0.getClass();
        if(d0 instanceof DataStoreImpl.readDataOrHandleCorruption.1) {
            dataStoreImpl$readDataOrHandleCorruption$10 = (DataStoreImpl.readDataOrHandleCorruption.1)d0;
            int v = dataStoreImpl$readDataOrHandleCorruption$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreImpl$readDataOrHandleCorruption$10 = new DataStoreImpl.readDataOrHandleCorruption.1(dataStoreImpl0, d0);
            }
            else {
                dataStoreImpl$readDataOrHandleCorruption$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreImpl$readDataOrHandleCorruption$10 = new DataStoreImpl.readDataOrHandleCorruption.1(dataStoreImpl0, d0);
        }
        Object object0 = dataStoreImpl$readDataOrHandleCorruption$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        int v1 = 0;
        switch(dataStoreImpl$readDataOrHandleCorruption$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    if(z) {
                        dataStoreImpl$readDataOrHandleCorruption$10.L$0 = dataStoreImpl0;
                        dataStoreImpl$readDataOrHandleCorruption$10.Z$0 = true;
                        dataStoreImpl$readDataOrHandleCorruption$10.label = 1;
                        object0 = StorageConnectionKt.readData(dataStoreImpl0.getStorageConnection$datastore_core_release(), dataStoreImpl$readDataOrHandleCorruption$10);
                        if(object0 != object1) {
                            goto label_33;
                        }
                    }
                    else {
                        u u0 = dataStoreImpl0.a();
                        dataStoreImpl$readDataOrHandleCorruption$10.L$0 = dataStoreImpl0;
                        dataStoreImpl$readDataOrHandleCorruption$10.Z$0 = false;
                        dataStoreImpl$readDataOrHandleCorruption$10.label = 3;
                        object0 = u0.getVersion(dataStoreImpl$readDataOrHandleCorruption$10);
                        if(object0 != object1) {
                            goto label_59;
                        }
                    }
                    return object1;
                }
                catch(CorruptionException corruptionException0) {
                    goto label_72;
                }
                goto label_59;
            }
            case 1: {
                z = dataStoreImpl$readDataOrHandleCorruption$10.Z$0;
                dataStoreImpl0 = (DataStoreImpl)dataStoreImpl$readDataOrHandleCorruption$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_33:
                    v2 = object0 == null ? 0 : object0.hashCode();
                    u u1 = dataStoreImpl0.a();
                    dataStoreImpl$readDataOrHandleCorruption$10.L$0 = dataStoreImpl0;
                    dataStoreImpl$readDataOrHandleCorruption$10.L$1 = object0;
                    dataStoreImpl$readDataOrHandleCorruption$10.Z$0 = z;
                    dataStoreImpl$readDataOrHandleCorruption$10.I$0 = v2;
                    dataStoreImpl$readDataOrHandleCorruption$10.label = 2;
                    object2 = u1.getVersion(dataStoreImpl$readDataOrHandleCorruption$10);
                    if(object2 != object1) {
                        goto label_42;
                    }
                    return object1;
                }
                catch(CorruptionException corruptionException0) {
                    goto label_72;
                }
            label_42:
                dataStoreImpl1 = dataStoreImpl0;
                v3 = v2;
                object3 = object0;
                object0 = object2;
                return new f(object3, v3, ((Number)object0).intValue());
            }
            case 2: {
                v3 = dataStoreImpl$readDataOrHandleCorruption$10.I$0;
                z = dataStoreImpl$readDataOrHandleCorruption$10.Z$0;
                object3 = dataStoreImpl$readDataOrHandleCorruption$10.L$1;
                dataStoreImpl1 = (DataStoreImpl)dataStoreImpl$readDataOrHandleCorruption$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return new f(object3, v3, ((Number)object0).intValue());
                }
                catch(CorruptionException corruptionException0) {
                    dataStoreImpl0 = dataStoreImpl1;
                    goto label_72;
                }
            }
            case 3: {
                z = dataStoreImpl$readDataOrHandleCorruption$10.Z$0;
                dataStoreImpl0 = (DataStoreImpl)dataStoreImpl$readDataOrHandleCorruption$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_59:
                    u u2 = dataStoreImpl0.a();
                    DataStoreImpl.readDataOrHandleCorruption.2 dataStoreImpl$readDataOrHandleCorruption$20 = new DataStoreImpl.readDataOrHandleCorruption.2(dataStoreImpl0, ((Number)object0).intValue(), null);
                    dataStoreImpl$readDataOrHandleCorruption$10.L$0 = dataStoreImpl0;
                    dataStoreImpl$readDataOrHandleCorruption$10.Z$0 = z;
                    dataStoreImpl$readDataOrHandleCorruption$10.label = 4;
                    object0 = u2.tryLock(dataStoreImpl$readDataOrHandleCorruption$20, dataStoreImpl$readDataOrHandleCorruption$10);
                    return object0 != object1 ? ((f)object0) : object1;
                }
                catch(CorruptionException corruptionException0) {
                    goto label_72;
                }
                return (f)object0;
            }
            case 4: {
                z = dataStoreImpl$readDataOrHandleCorruption$10.Z$0;
                dataStoreImpl0 = (DataStoreImpl)dataStoreImpl$readDataOrHandleCorruption$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return (f)object0;
                }
                catch(CorruptionException corruptionException0) {
                }
            label_72:
                ref$ObjectRef0 = new Ref.ObjectRef();
                dataStoreImpl$readDataOrHandleCorruption$10.L$0 = dataStoreImpl0;
                dataStoreImpl$readDataOrHandleCorruption$10.L$1 = corruptionException0;
                dataStoreImpl$readDataOrHandleCorruption$10.L$2 = ref$ObjectRef0;
                dataStoreImpl$readDataOrHandleCorruption$10.L$3 = ref$ObjectRef0;
                dataStoreImpl$readDataOrHandleCorruption$10.Z$0 = z;
                dataStoreImpl$readDataOrHandleCorruption$10.label = 5;
                Object object4 = dataStoreImpl0.b.handleCorruption(corruptionException0, dataStoreImpl$readDataOrHandleCorruption$10);
                if(object4 != object1) {
                    dataStoreImpl2 = dataStoreImpl0;
                    z1 = z;
                    corruptionException1 = corruptionException0;
                    ref$ObjectRef0.element = object4;
                    ref$IntRef0 = new Ref.IntRef();
                    goto label_95;
                }
                return object1;
            }
            case 5: {
                z1 = dataStoreImpl$readDataOrHandleCorruption$10.Z$0;
                Ref.ObjectRef ref$ObjectRef1 = (Ref.ObjectRef)dataStoreImpl$readDataOrHandleCorruption$10.L$3;
                ref$ObjectRef0 = (Ref.ObjectRef)dataStoreImpl$readDataOrHandleCorruption$10.L$2;
                corruptionException1 = (CorruptionException)dataStoreImpl$readDataOrHandleCorruption$10.L$1;
                dataStoreImpl2 = (DataStoreImpl)dataStoreImpl$readDataOrHandleCorruption$10.L$0;
                r.throwOnFailure(object0);
                ref$ObjectRef1.element = object0;
                ref$IntRef0 = new Ref.IntRef();
                try {
                label_95:
                    DataStoreImpl.readDataOrHandleCorruption.3 dataStoreImpl$readDataOrHandleCorruption$30 = new DataStoreImpl.readDataOrHandleCorruption.3(ref$ObjectRef0, dataStoreImpl2, ref$IntRef0, null);
                    dataStoreImpl$readDataOrHandleCorruption$10.L$0 = corruptionException1;
                    dataStoreImpl$readDataOrHandleCorruption$10.L$1 = ref$ObjectRef0;
                    dataStoreImpl$readDataOrHandleCorruption$10.L$2 = ref$IntRef0;
                    dataStoreImpl$readDataOrHandleCorruption$10.L$3 = null;
                    dataStoreImpl$readDataOrHandleCorruption$10.label = 6;
                    if(z1) {
                        dataStoreImpl2.getClass();
                        object5 = dataStoreImpl$readDataOrHandleCorruption$30.invoke(dataStoreImpl$readDataOrHandleCorruption$10);
                    }
                    else {
                        object5 = dataStoreImpl2.a().lock(new DataStoreImpl.doWithWriteFileLock.3(dataStoreImpl$readDataOrHandleCorruption$30, null), dataStoreImpl$readDataOrHandleCorruption$10);
                    }
                }
                catch(Throwable throwable0) {
                    corruptionException2 = corruptionException1;
                    g.addSuppressed(corruptionException2, throwable0);
                    throw corruptionException2;
                }
                if(object5 != object1) {
                    ref$IntRef1 = ref$IntRef0;
                    ref$ObjectRef2 = ref$ObjectRef0;
                    break;
                }
                return object1;
            }
            case 6: {
                ref$IntRef1 = (Ref.IntRef)dataStoreImpl$readDataOrHandleCorruption$10.L$2;
                ref$ObjectRef2 = (Ref.ObjectRef)dataStoreImpl$readDataOrHandleCorruption$10.L$1;
                corruptionException2 = (CorruptionException)dataStoreImpl$readDataOrHandleCorruption$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                }
                g.addSuppressed(corruptionException2, throwable0);
                throw corruptionException2;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Object object6 = ref$ObjectRef2.element;
        if(object6 != null) {
            v1 = object6.hashCode();
        }
        return new f(object6, v1, ref$IntRef1.element);
    }

    public static final Object access$readState(DataStoreImpl dataStoreImpl0, boolean z, d d0) {
        return kotlinx.coroutines.j.withContext(dataStoreImpl0.c.getCoroutineContext(), new DataStoreImpl.readState.2(dataStoreImpl0, z, null), d0);
    }

    public static final Object access$transformAndWrite(DataStoreImpl dataStoreImpl0, p p0, kotlin.coroutines.m m0, d d0) {
        return dataStoreImpl0.a().lock(new DataStoreImpl.transformAndWrite.2(dataStoreImpl0, m0, p0, null), d0);
    }

    public final Object b(d d0) {
        DataStoreImpl dataStoreImpl0;
        int v1;
        DataStoreImpl dataStoreImpl1;
        DataStoreImpl.readAndInitOrPropagateAndThrowFailure.1 dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10;
        if(d0 instanceof DataStoreImpl.readAndInitOrPropagateAndThrowFailure.1) {
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10 = (DataStoreImpl.readAndInitOrPropagateAndThrowFailure.1)d0;
            int v = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10 = new DataStoreImpl.readAndInitOrPropagateAndThrowFailure.1(this, d0);
            }
            else {
                dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10 = new DataStoreImpl.readAndInitOrPropagateAndThrowFailure.1(this, d0);
        }
        Object object0 = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                u u0 = this.a();
                dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.L$0 = this;
                dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.label = 1;
                object0 = u0.getVersion(dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10);
                if(object0 == object1) {
                    return object1;
                }
                dataStoreImpl1 = this;
                break;
            }
            case 1: {
                dataStoreImpl1 = (DataStoreImpl)dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            case 2: {
                v1 = dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.I$0;
                dataStoreImpl0 = (DataStoreImpl)dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return L.INSTANCE;
                }
                catch(Throwable throwable0) {
                    goto label_40;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        int v2 = ((Number)object0).intValue();
        try {
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.L$0 = dataStoreImpl1;
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.I$0 = v2;
            dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10.label = 2;
            return dataStoreImpl1.i.runIfNeeded(dataStoreImpl$readAndInitOrPropagateAndThrowFailure$10) == object1 ? object1 : L.INSTANCE;
        }
        catch(Throwable throwable1) {
            v1 = v2;
            throwable0 = throwable1;
            dataStoreImpl0 = dataStoreImpl1;
        }
    label_40:
        C c0 = new C(throwable0, v1);
        dataStoreImpl0.h.tryUpdate(c0);
        throw throwable0;
    }

    @Override  // androidx.datastore.core.i
    public h getData() {
        return this.d;
    }

    public final J getStorageConnection$datastore_core_release() {
        return (J)this.j.getValue();
    }

    @Override  // androidx.datastore.core.i
    public Object updateData(p p0, d d0) {
        O o0 = (O)d0.getContext().get(M.INSTANCE);
        if(o0 != null) {
            o0.checkNotUpdating(this);
        }
        return kotlinx.coroutines.j.withContext(new O(o0, this), new p(p0, null) {
            final p $transform;
            private Object L$0;
            int label;

            {
                DataStoreImpl.this = dataStoreImpl0;
                this.$transform = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.datastore.core.DataStoreImpl.updateData.2(DataStoreImpl.this, this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.datastore.core.DataStoreImpl.updateData.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        kotlinx.coroutines.A a0 = kotlinx.coroutines.C.CompletableDeferred$default(null, 1, null);
                        H h0 = DataStoreImpl.this.h.getCurrentState();
                        kotlin.coroutines.m m0 = v0.getCoroutineContext();
                        x x0 = new x(this.$transform, a0, h0, m0);
                        DataStoreImpl.this.l.offer(x0);
                        this.label = 1;
                        object0 = ((B)a0).await(this);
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
        }, d0);
    }

    public final Object writeData$datastore_core_release(Object object0, boolean z, d d0) {
        androidx.datastore.core.DataStoreImpl.writeData.1 dataStoreImpl$writeData$10;
        if(d0 instanceof androidx.datastore.core.DataStoreImpl.writeData.1) {
            dataStoreImpl$writeData$10 = (androidx.datastore.core.DataStoreImpl.writeData.1)d0;
            int v = dataStoreImpl$writeData$10.label;
            if((v & 0x80000000) == 0) {
                dataStoreImpl$writeData$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        DataStoreImpl.this = dataStoreImpl0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return DataStoreImpl.this.writeData$datastore_core_release(null, false, this);
                    }
                };
            }
            else {
                dataStoreImpl$writeData$10.label = v ^ 0x80000000;
            }
        }
        else {
            dataStoreImpl$writeData$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    DataStoreImpl.this = dataStoreImpl0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return DataStoreImpl.this.writeData$datastore_core_release(null, false, this);
                }
            };
        }
        Object object1 = dataStoreImpl$writeData$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
        switch(dataStoreImpl$writeData$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                Ref.IntRef ref$IntRef0 = new Ref.IntRef();
                J j0 = this.getStorageConnection$datastore_core_release();
                androidx.datastore.core.DataStoreImpl.writeData.2 dataStoreImpl$writeData$20 = new p(this, object0, z, null) {
                    final Object $newData;
                    final Ref.IntRef $newVersion;
                    final boolean $updateCache;
                    private Object L$0;
                    Object L$1;
                    int label;

                    {
                        this.$newVersion = ref$IntRef0;
                        DataStoreImpl.this = dataStoreImpl0;
                        this.$newData = object0;
                        this.$updateCache = z;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        d d1 = new androidx.datastore.core.DataStoreImpl.writeData.2(this.$newVersion, DataStoreImpl.this, this.$newData, this.$updateCache, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    public final Object invoke(P p0, d d0) {
                        return ((androidx.datastore.core.DataStoreImpl.writeData.2)this.create(p0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((P)object0), ((d)object1));
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        P p1;
                        Ref.IntRef ref$IntRef0;
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                P p0 = (P)this.L$0;
                                ref$IntRef0 = this.$newVersion;
                                u u0 = DataStoreImpl.this.a();
                                this.L$0 = p0;
                                this.L$1 = ref$IntRef0;
                                this.label = 1;
                                Object object2 = u0.incrementAndGetVersion(this);
                                if(object2 == object1) {
                                    return object1;
                                }
                                p1 = p0;
                                object0 = object2;
                                goto label_19;
                            }
                            case 1: {
                                ref$IntRef0 = (Ref.IntRef)this.L$1;
                                p1 = (P)this.L$0;
                                r.throwOnFailure(object0);
                            label_19:
                                ref$IntRef0.element = ((Number)object0).intValue();
                                this.L$0 = null;
                                this.L$1 = null;
                                this.label = 2;
                                if(p1.writeData(this.$newData, this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 2: {
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        if(this.$updateCache) {
                            DataStoreImpl.this.h.tryUpdate(new f(this.$newData, (this.$newData == null ? 0 : this.$newData.hashCode()), this.$newVersion.element));
                        }
                        return L.INSTANCE;
                    }
                };
                dataStoreImpl$writeData$10.L$0 = ref$IntRef0;
                dataStoreImpl$writeData$10.label = 1;
                return j0.writeScope(dataStoreImpl$writeData$20, dataStoreImpl$writeData$10) == object2 ? object2 : O7.a.boxInt(ref$IntRef0.element);
            }
            case 1: {
                Ref.IntRef ref$IntRef1 = (Ref.IntRef)dataStoreImpl$writeData$10.L$0;
                r.throwOnFailure(object1);
                return O7.a.boxInt(ref$IntRef1.element);
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }
}

