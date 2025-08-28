package kotlinx.coroutines.rx2;

import U7.q;
import io.reactivex.exceptions.UndeliverableException;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.m;
import kotlin.f;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.M;
import kotlin.r;
import kotlinx.coroutines.a;
import kotlinx.coroutines.channels.x;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.l;
import kotlinx.coroutines.selects.i;
import kotlinx.coroutines.selects.j;
import kotlinx.coroutines.selects.n;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;
import v7.C;

public final class RxObservableCoroutine extends a implements y {
    private volatile int _signal$volatile;
    public final C e;
    public final b f;
    public static final AtomicIntegerFieldUpdater g;

    static {
        RxObservableCoroutine.g = AtomicIntegerFieldUpdater.newUpdater(RxObservableCoroutine.class, "_signal$volatile");
    }

    public RxObservableCoroutine(m m0, C c0) {
        super(m0, false, true);
        this.e = c0;
        this.f = MutexKt.Mutex$default(false, 1, null);
    }

    @Override  // kotlinx.coroutines.a
    public final void A(Throwable throwable0, boolean z) {
        if(RxObservableCoroutine.g.compareAndSet(this, 0, -1) && kotlinx.coroutines.sync.a.tryLock$default(this.f, null, 1, null)) {
            this.C(throwable0, z);
        }
    }

    public final IllegalStateException B(Object object0) {
        if(!this.isActive()) {
            this.C(this.j(), this.k());
            return this.getCancellationException();
        }
        try {
            this.e.onNext(object0);
        }
        catch(Throwable throwable0) {
            IllegalStateException illegalStateException0 = new UndeliverableException(throwable0);
            boolean z = this.close(illegalStateException0);
            this.D();
            if(!z) {
                g.handleUndeliverableException(illegalStateException0, this.getContext());
                return this.getCancellationException();
            }
            return illegalStateException0;
        }
        this.D();
        return null;
    }

    public final void C(Throwable throwable0, boolean z) {
        b b0;
        try {
            b0 = this.f;
            AtomicIntegerFieldUpdater atomicIntegerFieldUpdater0 = RxObservableCoroutine.g;
            if(atomicIntegerFieldUpdater0.get(this) != -2) {
                atomicIntegerFieldUpdater0.set(this, -2);
                Throwable throwable2 = throwable0 == null ? null : throwable0;
                C c0 = this.e;
                if(throwable2 == null) {
                    try {
                        c0.onComplete();
                    }
                    catch(Exception exception0) {
                        g.handleUndeliverableException(exception0, this.getContext());
                    }
                }
                else if(throwable2 instanceof UndeliverableException && !z) {
                    g.handleUndeliverableException(throwable0, this.getContext());
                }
                else if(throwable2 != this.getCancellationException() || !c0.isDisposed()) {
                    try {
                        c0.onError(throwable0);
                    }
                    catch(Exception exception1) {
                        kotlin.g.addSuppressed(throwable0, exception1);
                        g.handleUndeliverableException(throwable0, this.getContext());
                    }
                }
                goto label_28;
            }
            goto label_30;
        }
        catch(Throwable throwable1) {
            kotlinx.coroutines.sync.a.unlock$default(b0, null, 1, null);
            throw throwable1;
        }
    label_28:
        kotlinx.coroutines.sync.a.unlock$default(b0, null, 1, null);
        return;
    label_30:
        kotlinx.coroutines.sync.a.unlock$default(b0, null, 1, null);
    }

    public final void D() {
        kotlinx.coroutines.sync.a.unlock$default(this.f, null, 1, null);
        if(!this.isActive() && kotlinx.coroutines.sync.a.tryLock$default(this.f, null, 1, null)) {
            this.C(this.j(), this.k());
        }
    }

    public static final b access$getMutex$p(RxObservableCoroutine rxObservableCoroutine0) {
        return rxObservableCoroutine0.f;
    }

    public static final Object access$processResultSelectSend(RxObservableCoroutine rxObservableCoroutine0, Object object0, Object object1) {
        rxObservableCoroutine0.getClass();
        A.checkNotNull(object0, "null cannot be cast to non-null type T of kotlinx.coroutines.rx2.RxObservableCoroutine");
        IllegalStateException illegalStateException0 = rxObservableCoroutine0.B(object0);
        if(illegalStateException0 != null) {
            throw illegalStateException0;
        }
        return rxObservableCoroutine0;
    }

    public static final void access$registerSelectForSend(RxObservableCoroutine rxObservableCoroutine0, n n0, Object object0) {
        if(kotlinx.coroutines.sync.a.tryLock$default(rxObservableCoroutine0.f, null, 1, null)) {
            n0.selectInRegistrationPhase(L.INSTANCE);
            return;
        }
        l.launch$default(rxObservableCoroutine0, null, null, new RxObservableCoroutine.registerSelectForSend.1(rxObservableCoroutine0, n0, null), 3, null);
    }

    @Override  // kotlinx.coroutines.channels.y
    public boolean close(Throwable throwable0) {
        return this.cancelCoroutine(throwable0);
    }

    @Override  // kotlinx.coroutines.channels.y
    public kotlinx.coroutines.channels.C getChannel() {
        return this;
    }

    @Override  // kotlinx.coroutines.channels.y
    public i getOnSend() {
        A.checkNotNull(kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.1.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'select\')] kotlinx.coroutines.selects.SelectInstance<*>, @[ParameterName(name = \'param\')] kotlin.Any?, kotlin.Unit>{ kotlinx.coroutines.selects.SelectKt.RegistrationFunction }");
        Object object0 = M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.1.INSTANCE, 3);
        A.checkNotNull(kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.2.INSTANCE, "null cannot be cast to non-null type kotlin.Function3<@[ParameterName(name = \'clauseObject\')] kotlin.Any, @[ParameterName(name = \'param\')] kotlin.Any?, @[ParameterName(name = \'clauseResult\')] kotlin.Any?, kotlin.Any?>{ kotlinx.coroutines.selects.SelectKt.ProcessResultFunction }");
        return new j(this, ((q)object0), ((q)M.beforeCheckcastToFunctionOfArity(kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.2.INSTANCE, 3)), null, 8, null);

        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.1 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.1 INSTANCE;

            static {
                kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.1.INSTANCE = new kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.1();
            }

            public kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.1() {
                super(3, RxObservableCoroutine.class, "registerSelectForSend", "registerSelectForSend(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;)V", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                this.invoke(((RxObservableCoroutine)object0), ((n)object1), object2);
                return L.INSTANCE;
            }

            public final void invoke(RxObservableCoroutine rxObservableCoroutine0, n n0, Object object0) {
                RxObservableCoroutine.access$registerSelectForSend(rxObservableCoroutine0, n0, object0);
            }
        }


        @Metadata(k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.2 extends FunctionReferenceImpl implements q {
            public static final kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.2 INSTANCE;

            static {
                kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.2.INSTANCE = new kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.2();
            }

            public kotlinx.coroutines.rx2.RxObservableCoroutine.onSend.2() {
                super(3, RxObservableCoroutine.class, "processResultSelectSend", "processResultSelectSend(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", 0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((RxObservableCoroutine)object0), object1, object2);
            }

            public final Object invoke(RxObservableCoroutine rxObservableCoroutine0, Object object0, Object object1) {
                return RxObservableCoroutine.access$processResultSelectSend(rxObservableCoroutine0, object0, object1);
            }
        }

    }

    public static void getOnSend$annotations() {
    }

    public Void invokeOnClose(U7.l l0) {
        throw new UnsupportedOperationException("RxObservableCoroutine doesn\'t support invokeOnClose");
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
        if(RxObservableCoroutine.g.compareAndSet(this, 0, -1) && kotlinx.coroutines.sync.a.tryLock$default(this.f, null, 1, null)) {
            this.C(null, false);
        }
    }

    @Override  // kotlinx.coroutines.channels.y
    public Object send(Object object0, d d0) {
        RxObservableCoroutine rxObservableCoroutine0;
        kotlinx.coroutines.rx2.RxObservableCoroutine.send.1 rxObservableCoroutine$send$10;
        if(d0 instanceof kotlinx.coroutines.rx2.RxObservableCoroutine.send.1) {
            rxObservableCoroutine$send$10 = (kotlinx.coroutines.rx2.RxObservableCoroutine.send.1)d0;
            int v = rxObservableCoroutine$send$10.label;
            if((v & 0x80000000) == 0) {
                rxObservableCoroutine$send$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        RxObservableCoroutine.this = rxObservableCoroutine0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return RxObservableCoroutine.this.send(null, this);
                    }
                };
            }
            else {
                rxObservableCoroutine$send$10.label = v ^ 0x80000000;
            }
        }
        else {
            rxObservableCoroutine$send$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    RxObservableCoroutine.this = rxObservableCoroutine0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return RxObservableCoroutine.this.send(null, this);
                }
            };
        }
        Object object1 = rxObservableCoroutine$send$10.result;
        Object object2 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        switch(rxObservableCoroutine$send$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                rxObservableCoroutine$send$10.L$0 = this;
                rxObservableCoroutine$send$10.L$1 = object0;
                rxObservableCoroutine$send$10.label = 1;
                if(kotlinx.coroutines.sync.a.lock$default(this.f, null, rxObservableCoroutine$send$10, 1, null) == object2) {
                    return object2;
                }
                rxObservableCoroutine0 = this;
                break;
            }
            case 1: {
                object0 = rxObservableCoroutine$send$10.L$1;
                rxObservableCoroutine0 = (RxObservableCoroutine)rxObservableCoroutine$send$10.L$0;
                r.throwOnFailure(object1);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        IllegalStateException illegalStateException0 = rxObservableCoroutine0.B(object0);
        if(illegalStateException0 != null) {
            throw illegalStateException0;
        }
        return L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.channels.y
    public Object trySend-JP2dKIU(Object object0) {
        if(!kotlinx.coroutines.sync.a.tryLock$default(this.f, null, 1, null)) {
            return kotlinx.coroutines.channels.r.Companion.failure-PtdJZtk();
        }
        IllegalStateException illegalStateException0 = this.B(object0);
        return illegalStateException0 == null ? kotlinx.coroutines.channels.r.Companion.success-JP2dKIU(L.INSTANCE) : kotlinx.coroutines.channels.r.Companion.closed-JP2dKIU(illegalStateException0);
    }
}

