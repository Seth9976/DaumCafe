package androidx.glance.session;

import U7.l;
import U7.p;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.r;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public abstract class TimerScopeKt {
    public static final void access$update(AtomicReference atomicReference0, l l0) {
        while(true) {
            Object object0 = atomicReference0.get();
            Object object1 = l0.invoke(object0);
        label_2:
            if(atomicReference0.compareAndSet(object0, object1)) {
                break;
            }
            if(atomicReference0.get() != object0) {
                continue;
            }
            if(false) {
                break;
            }
            goto label_2;
        }
    }

    public static final Object noopTimer(p p0, d d0) {
        return W.coroutineScope(new p(p0, null) {
            final p $block;
            private Object L$0;
            int label;

            {
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.session.TimerScopeKt.noopTimer.2(this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.session.TimerScopeKt.noopTimer.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.glance.session.r r0 = new androidx.glance.session.r(((V)this.L$0));
                        this.label = 1;
                        object0 = this.$block.invoke(r0, this);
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

    public static final Object withTimer(o o0, p p0, d d0) {
        return W.coroutineScope(new p(p0, o0, null) {
            final p $block;
            final o $timeSource;
            private Object L$0;
            int label;

            {
                this.$block = p0;
                this.$timeSource = o0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.glance.session.TimerScopeKt.withTimer.2(this.$block, this.$timeSource, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.glance.session.TimerScopeKt.withTimer.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                AtomicReference atomicReference1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        AtomicReference atomicReference0 = new AtomicReference(null);
                        androidx.glance.session.TimerScopeKt.withTimer.2.1 timerScopeKt$withTimer$2$10 = new p(this.$timeSource, v0, atomicReference0, null) {
                            final p $block;
                            final o $timeSource;
                            final AtomicReference $timerJob;
                            final V $timerScope;
                            private Object L$0;
                            int label;

                            {
                                this.$block = p0;
                                this.$timeSource = o0;
                                this.$timerScope = v0;
                                this.$timerJob = atomicReference0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.glance.session.TimerScopeKt.withTimer.2.1(this.$block, this.$timeSource, this.$timerScope, this.$timerJob, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.glance.session.TimerScopeKt.withTimer.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        TimerScopeKt.withTimer.2.1.blockScope.1 timerScopeKt$withTimer$2$1$blockScope$10 = new TimerScopeKt.withTimer.2.1.blockScope.1(((V)this.L$0), this.$timeSource, this.$timerScope, this.$block, this.$timerJob);
                                        this.label = 1;
                                        object0 = this.$block.invoke(timerScopeKt$withTimer$2$1$blockScope$10, this);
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
                        this.L$0 = atomicReference0;
                        this.label = 1;
                        Object object2 = W.coroutineScope(timerScopeKt$withTimer$2$10, this);
                        if(object2 == object1) {
                            return object1;
                        }
                        atomicReference1 = atomicReference0;
                        object0 = object2;
                        break;
                    }
                    case 1: {
                        atomicReference1 = (AtomicReference)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                N0 n00 = (N0)atomicReference1.get();
                if(n00 != null) {
                    L0.cancel$default(n00, null, 1, null);
                }
                return object0;
            }
        }, d0);
    }

    public static Object withTimer$default(o o0, p p0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            o0 = o.Companion.getMonotonic();
        }
        return TimerScopeKt.withTimer(o0, p0, d0);
    }

    public static final Object withTimerOrNull(o o0, p p0, d d0) {
        androidx.glance.session.TimerScopeKt.withTimerOrNull.1 timerScopeKt$withTimerOrNull$10;
        if(d0 instanceof androidx.glance.session.TimerScopeKt.withTimerOrNull.1) {
            timerScopeKt$withTimerOrNull$10 = (androidx.glance.session.TimerScopeKt.withTimerOrNull.1)d0;
            int v = timerScopeKt$withTimerOrNull$10.label;
            if((v & 0x80000000) == 0) {
                timerScopeKt$withTimerOrNull$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return TimerScopeKt.withTimerOrNull(null, null, this);
                    }
                };
            }
            else {
                timerScopeKt$withTimerOrNull$10.label = v ^ 0x80000000;
            }
        }
        else {
            timerScopeKt$withTimerOrNull$10 = new ContinuationImpl(d0) {
                Object L$0;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return TimerScopeKt.withTimerOrNull(null, null, this);
                }
            };
        }
        Object object0 = timerScopeKt$withTimerOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(timerScopeKt$withTimerOrNull$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    timerScopeKt$withTimerOrNull$10.L$0 = p0;
                    timerScopeKt$withTimerOrNull$10.label = 1;
                    object0 = TimerScopeKt.withTimer(o0, p0, timerScopeKt$withTimerOrNull$10);
                    return object0 == object1 ? object1 : object0;
                }
                catch(TimeoutCancellationException timeoutCancellationException0) {
                    goto label_24;
                }
                return object1;
            }
            case 1: {
                p0 = (p)timerScopeKt$withTimerOrNull$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    return object0;
                }
                catch(TimeoutCancellationException timeoutCancellationException0) {
                label_24:
                    if(timeoutCancellationException0.getBlock$glance_release() != p0.hashCode()) {
                        throw timeoutCancellationException0;
                    }
                    return null;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    }

    public static Object withTimerOrNull$default(o o0, p p0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            o0 = o.Companion.getMonotonic();
        }
        return TimerScopeKt.withTimerOrNull(o0, p0, d0);
    }
}

