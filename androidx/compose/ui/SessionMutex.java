package androidx.compose.ui;

import U7.l;
import U7.p;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public final class SessionMutex {
    public final AtomicReference a;

    public SessionMutex(AtomicReference atomicReference0) {
        super();
        this.a = atomicReference0;
    }

    public static final SessionMutex box-impl(AtomicReference atomicReference0) {
        return new SessionMutex(atomicReference0);
    }

    public static AtomicReference constructor-impl() {
        return new AtomicReference(null);
    }

    @Override
    public boolean equals(Object object0) {
        return SessionMutex.equals-impl(this.a, object0);
    }

    // 去混淆评级： 低(20)
    public static boolean equals-impl(AtomicReference atomicReference0, Object object0) {
        return object0 instanceof SessionMutex ? A.areEqual(atomicReference0, ((SessionMutex)object0).unbox-impl()) : false;
    }

    public static final boolean equals-impl0(AtomicReference atomicReference0, AtomicReference atomicReference1) {
        return A.areEqual(atomicReference0, atomicReference1);
    }

    public static final Object getCurrentSession-impl(AtomicReference atomicReference0) {
        E e0 = (E)atomicReference0.get();
        return e0 == null ? null : e0.getValue();
    }

    @Override
    public int hashCode() {
        return SessionMutex.hashCode-impl(this.a);
    }

    public static int hashCode-impl(AtomicReference atomicReference0) {
        return atomicReference0.hashCode();
    }

    @Override
    public String toString() {
        return "SessionMutex(currentSessionHolder=" + this.a + ')';
    }

    public static String toString-impl(AtomicReference atomicReference0) [...] // Inlined contents

    public final AtomicReference unbox-impl() {
        return this.a;
    }

    public static final Object withSessionCancellingPrevious-impl(AtomicReference atomicReference0, l l0, p p0, d d0) {
        return W.coroutineScope(new p(l0, atomicReference0, p0, null) {
            final AtomicReference $arg0;
            final p $session;
            final l $sessionInitializer;
            private Object L$0;
            int label;

            {
                this.$sessionInitializer = l0;
                this.$arg0 = atomicReference0;
                this.$session = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.ui.SessionMutex.withSessionCancellingPrevious.2(this.$sessionInitializer, this.$arg0, this.$session, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.ui.SessionMutex.withSessionCancellingPrevious.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                E e2;
                E e0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        e0 = new E(Q0.getJob(v0.getCoroutineContext()), this.$sessionInitializer.invoke(v0));
                        E e1 = (E)this.$arg0.getAndSet(e0);
                        if(e1 != null) {
                            N0 n00 = e1.getJob();
                            if(n00 != null) {
                                this.L$0 = e0;
                                this.label = 1;
                                if(Q0.cancelAndJoin(n00, this) == object1) {
                                    return object1;
                                }
                            }
                        }
                        goto label_16;
                    }
                    case 1: {
                        e0 = (E)this.L$0;
                        r.throwOnFailure(object0);
                        try {
                        label_16:
                            this.L$0 = e0;
                            this.label = 2;
                            object0 = this.$session.invoke(e0.getValue(), this);
                        }
                        catch(Throwable throwable0) {
                            e2 = e0;
                            goto label_31;
                        }
                        if(object0 == object1) {
                            return object1;
                        }
                        e2 = e0;
                        break;
                    }
                    case 2: {
                        e2 = (E)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            break;
                        }
                        catch(Throwable throwable0) {
                        }
                    label_31:
                        AtomicReference atomicReference0 = this.$arg0;
                        while(!atomicReference0.compareAndSet(e2, null) && atomicReference0.get() == e2) {
                        }
                        throw throwable0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                AtomicReference atomicReference1 = this.$arg0;
                while(!atomicReference1.compareAndSet(e2, null) && atomicReference1.get() == e2) {
                }
                return object0;
            }
        }, d0);
    }
}

