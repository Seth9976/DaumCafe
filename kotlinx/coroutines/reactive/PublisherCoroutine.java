package kotlinx.coroutines.reactive;

import B.e;
import U7.p;
import U7.q;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.g;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.M;
import kotlin.r;
import kotlinx.coroutines.P;
import kotlinx.coroutines.a;
import kotlinx.coroutines.channels.C;
import kotlinx.coroutines.channels.x;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.l;
import kotlinx.coroutines.selects.i;
import kotlinx.coroutines.selects.j;
import kotlinx.coroutines.selects.n;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;
import oe.c;
import oe.d;

public final class PublisherCoroutine extends a implements y, d {
    private volatile long _nRequested$volatile;
    private volatile boolean cancelled;
    public final c e;
    public final p f;
    public final b g;
    public static final AtomicLongFieldUpdater h;

    static {
        PublisherCoroutine.h = AtomicLongFieldUpdater.newUpdater(PublisherCoroutine.class, "_nRequested$volatile");
    }

    public PublisherCoroutine(m m0, c c0, p p0) {
        super(m0, false, true);
        this.e = c0;
        this.f = p0;
        this.g = MutexKt.Mutex(true);
    }

    @Override  // kotlinx.coroutines.a
    public final void A(Throwable throwable0, boolean z) {
        this.D(throwable0, z);
    }

    public final Throwable B(Object object0) {
        if(object0 != null) {
            if(!this.isActive()) {
                this.E();
                return this.getCancellationException();
            }
            try {
                this.e.onNext(object0);
            }
            catch(Throwable throwable0) {
                this.cancelled = true;
                boolean z = this.close(throwable0);
                this.E();
                if(!z) {
                    this.f.invoke(throwable0, this.getContext());
                    return this.getCancellationException();
                }
                return throwable0;
            }
            while(true) {
                AtomicLongFieldUpdater atomicLongFieldUpdater0 = PublisherCoroutine.h;
                long v = atomicLongFieldUpdater0.get(this);
                if(Long.compare(v, 0L) < 0 || v == 0x7FFFFFFFFFFFFFFFL) {
                    break;
                }
                if(atomicLongFieldUpdater0.compareAndSet(this, v, v - 1L)) {
                    if(v - 1L != 0L) {
                        break;
                    }
                    return null;
                }
            }
            this.E();
            return null;
        }
        this.E();
        throw new NullPointerException("Attempted to emit `null` inside a reactive publisher");
    }

    public final void C(Throwable throwable0, boolean z) {
        try {
            AtomicLongFieldUpdater atomicLongFieldUpdater0 = PublisherCoroutine.h;
            if(atomicLongFieldUpdater0.get(this) != -2L) {
                atomicLongFieldUpdater0.set(this, -2L);
                if(!this.cancelled) {
                    if(throwable0 == null) {
                        goto label_5;
                    }
                    else {
                        goto label_10;
                    }
                    goto label_16;
                }
                goto label_18;
            }
            goto label_24;
        }
        catch(Throwable throwable1) {
            kotlinx.coroutines.sync.a.unlock$default(this.g, null, 1, null);
            throw throwable1;
        }
        try {
        label_5:
            this.e.onComplete();
            goto label_16;
        }
        catch(Throwable throwable2) {
            try {
                P.handleCoroutineException(this.getContext(), throwable2);
                goto label_16;
            }
            catch(Throwable throwable1) {
                kotlinx.coroutines.sync.a.unlock$default(this.g, null, 1, null);
                throw throwable1;
            }
        }
        try {
        label_10:
            this.e.onError(throwable0);
        }
        catch(Throwable throwable3) {
            try {
                if(throwable3 != throwable0) {
                    g.addSuppressed(throwable0, throwable3);
                }
                P.handleCoroutineException(this.getContext(), throwable0);
            }
            catch(Throwable throwable1) {
                kotlinx.coroutines.sync.a.unlock$default(this.g, null, 1, null);
                throw throwable1;
            }
        }
    label_16:
        kotlinx.coroutines.sync.a.unlock$default(this.g, null, 1, null);
        return;
    label_18:
        if(throwable0 != null && !z) {
            try {
                this.f.invoke(throwable0, this.getContext());
            }
            catch(Throwable throwable1) {
                kotlinx.coroutines.sync.a.unlock$default(this.g, null, 1, null);
                throw throwable1;
            }
        }
    label_24:
        kotlinx.coroutines.sync.a.unlock$default(this.g, null, 1, null);
    }

    public final void D(Throwable throwable0, boolean z) {
        while(true) {
            AtomicLongFieldUpdater atomicLongFieldUpdater0 = PublisherCoroutine.h;
            long v = atomicLongFieldUpdater0.get(this);
            if(v == -2L) {
                return;
            }
            int v1 = Long.compare(v, 0L);
            if(v1 < 0) {
                break;
            }
            if(atomicLongFieldUpdater0.compareAndSet(this, v, -1L)) {
                if(v1 == 0) {
                    this.C(throwable0, z);
                    return;
                }
                if(kotlinx.coroutines.sync.a.tryLock$default(this.g, null, 1, null)) {
                    this.C(throwable0, z);
                }
                return;
            }
        }
        throw new IllegalStateException("Check failed.");
    }

    public final void E() {
        kotlinx.coroutines.sync.a.unlock$default(this.g, null, 1, null);
        if(this.isCompleted() && kotlinx.coroutines.sync.a.tryLock$default(this.g, null, 1, null)) {
            this.C(this.j(), this.k());
        }
    }

    public static final b access$getMutex$p(PublisherCoroutine publisherCoroutine0) {
        return publisherCoroutine0.g;
    }

    public static final Object access$processResultSelectSend(PublisherCoroutine publisherCoroutine0, Object object0, Object object1) {
        Throwable throwable0 = publisherCoroutine0.B(object0);
        if(throwable0 != null) {
            throw throwable0;
        }
        return publisherCoroutine0;
    }

    public static final void access$registerSelectForSend(PublisherCoroutine publisherCoroutine0, n n0, Object object0) {
        if(kotlinx.coroutines.sync.a.tryLock$default(publisherCoroutine0.g, null, 1, null)) {
            n0.selectInRegistrationPhase(L.INSTANCE);
            return;
        }
        l.launch$default(publisherCoroutine0, null, null, new PublisherCoroutine.registerSelectForSend.1(publisherCoroutine0, n0, null), 3, null);
    }

    @Override  // oe.d, kotlinx.coroutines.JobSupport
    public void cancel() {
        this.cancelled = true;
        super.cancel(null);
    }

    @Override  // kotlinx.coroutines.channels.y
    public boolean close(Throwable throwable0) {
        return this.cancelCoroutine(throwable0);
    }

    @Override  // kotlinx.coroutines.channels.y
    public C getChannel() {
        return this;
    }

    @Override  // kotlinx.coroutines.channels.y
    public i getOnSend() {
        A.checkNotNull(kotlinx.coroutines.reactive.PublisherCoroutine.onSend.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        Object object0 = M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.reactive.PublisherCoroutine.onSend.1.INSTANCE, 3);
        A.checkNotNull(kotlinx.coroutines.reactive.PublisherCoroutine.onSend.2.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'param\')] kotlin.Any?, @[ParameterName(name = \'clauseResult\')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new j(this, ((q)object0), ((q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.reactive.PublisherCoroutine.onSend.2.INSTANCE, 3)), null, 8, null);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.reactive.PublisherCoroutine.onSend.1 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.reactive.PublisherCoroutine.onSend.1 INSTANCE;

            static {
                kotlinx.coroutines.reactive.PublisherCoroutine.onSend.1.INSTANCE = new kotlinx.coroutines.reactive.PublisherCoroutine.onSend.1();
            }

            public kotlinx.coroutines.reactive.PublisherCoroutine.onSend.1() {
                super(3, PublisherCoroutine.class, "registerSelectForSend", "registerSelectForSend(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((PublisherCoroutine)object0), ((n)object1), object2);
                return L.INSTANCE;
            }

            public final void invoke(PublisherCoroutine publisherCoroutine0, n n0, Object object0) {
                PublisherCoroutine.access$registerSelectForSend(publisherCoroutine0, n0, object0);
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.reactive.PublisherCoroutine.onSend.2 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.reactive.PublisherCoroutine.onSend.2 INSTANCE;

            static {
                kotlinx.coroutines.reactive.PublisherCoroutine.onSend.2.INSTANCE = new kotlinx.coroutines.reactive.PublisherCoroutine.onSend.2();
            }

            public kotlinx.coroutines.reactive.PublisherCoroutine.onSend.2() {
                super(3, PublisherCoroutine.class, "processResultSelectSend", "processResultSelectSend(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((PublisherCoroutine)object0), object1, object2);
            }

            public final Object invoke(PublisherCoroutine publisherCoroutine0, Object object0, Object object1) {
                return PublisherCoroutine.access$processResultSelectSend(publisherCoroutine0, object0, object1);
            }
        }

    }

    public static void getOnSend$annotations() {
    }

    public Void invokeOnClose(U7.l l0) {
        throw new UnsupportedOperationException("PublisherCoroutine doesn\'t support invokeOnClose");
    }

    @Override  // kotlinx.coroutines.channels.y
    public void invokeOnClose(U7.l l0) {
        this.invokeOnClose(l0);
    }

    @Override  // kotlinx.coroutines.channels.y
    public boolean isClosedForSend() {
        return !this.isActive();
    }

    @Override  // kotlinx.coroutines.channels.y
    @f
    public boolean offer(Object object0) {
        return x.offer(this, object0);
    }

    @Override  // kotlinx.coroutines.a
    public void onCompleted(Object object0) {
        L l0 = (L)object0;
        this.D(null, false);
    }

    @Override  // oe.d
    public void request(long v) {
        if(v <= 0L) {
            this.cancelCoroutine(new IllegalArgumentException(e.m(v, "non-positive subscription request ")));
            return;
        }
        do {
            AtomicLongFieldUpdater atomicLongFieldUpdater0 = PublisherCoroutine.h;
            long v1 = atomicLongFieldUpdater0.get(this);
            int v2 = Long.compare(v1, 0L);
            if(v2 < 0) {
                return;
            }
            long v3 = Long.compare(v1 + v, 0L) >= 0 && v != 0x7FFFFFFFFFFFFFFFL ? v1 + v : 0x7FFFFFFFFFFFFFFFL;
            if(v1 == v3) {
                return;
            }
        }
        while(!atomicLongFieldUpdater0.compareAndSet(this, v1, v3));
        if(v2 == 0) {
            this.E();
        }
    }

    @Override  // kotlinx.coroutines.channels.y
    public Object send(Object object0, kotlin.coroutines.d d0) {
        PublisherCoroutine publisherCoroutine0;
        kotlinx.coroutines.reactive.PublisherCoroutine.send.1 publisherCoroutine$send$10;
        if(d0 instanceof kotlinx.coroutines.reactive.PublisherCoroutine.send.1) {
            publisherCoroutine$send$10 = (kotlinx.coroutines.reactive.PublisherCoroutine.send.1)d0;
            int v = publisherCoroutine$send$10.label;
            if((v & 0x80000000) == 0) {
                publisherCoroutine$send$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        PublisherCoroutine.this = publisherCoroutine0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return PublisherCoroutine.this.send(null, this);
                    }
                };
            }
            else {
                publisherCoroutine$send$10.label = v ^ 0x80000000;
            }
        }
        else {
            publisherCoroutine$send$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    PublisherCoroutine.this = publisherCoroutine0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return PublisherCoroutine.this.send(null, this);
                }
            };
        }
        Object object1 = publisherCoroutine$send$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(publisherCoroutine$send$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                publisherCoroutine$send$10.L$0 = this;
                publisherCoroutine$send$10.L$1 = object0;
                publisherCoroutine$send$10.label = 1;
                if(kotlinx.coroutines.sync.a.lock$default(this.g, null, publisherCoroutine$send$10, 1, null) == object2) {
                    return object2;
                }
                publisherCoroutine0 = this;
                break;
            }
            case 1: {
                object0 = publisherCoroutine$send$10.L$1;
                publisherCoroutine0 = (PublisherCoroutine)publisherCoroutine$send$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        Throwable throwable0 = publisherCoroutine0.B(object0);
        if(throwable0 != null) {
            throw throwable0;
        }
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.channels.y
    public Object trySend-JP2dKIU(Object object0) {
        if(!kotlinx.coroutines.sync.a.tryLock$default(this.g, null, 1, null)) {
            return kotlinx.coroutines.channels.r.Companion.failure-PtdJZtk();
        }
        Throwable throwable0 = this.B(object0);
        return throwable0 == null ? kotlinx.coroutines.channels.r.Companion.success-JP2dKIU(L.INSTANCE) : kotlinx.coroutines.channels.r.Companion.closed-JP2dKIU(throwable0);
    }
}

