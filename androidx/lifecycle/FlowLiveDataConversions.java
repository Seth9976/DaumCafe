package androidx.lifecycle;

import U7.p;
import java.time.Duration;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.e1;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;

public abstract class FlowLiveDataConversions {
    public static final h asFlow(S s0) {
        A.checkNotNullParameter(s0, "<this>");
        return j.conflate(j.callbackFlow(new p(s0, null) {
            final S $this_asFlow;
            private Object L$0;
            int label;

            {
                this.$this_asFlow = s0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.lifecycle.FlowLiveDataConversions.asFlow.1(this.$this_asFlow, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((androidx.lifecycle.FlowLiveDataConversions.asFlow.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Throwable throwable0;
                Y y0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y0 = new o(((y)this.L$0));
                        c1 c10 = j0.getMain().getImmediate();
                        androidx.lifecycle.FlowLiveDataConversions.asFlow.1.1 flowLiveDataConversions$asFlow$1$10 = new p(y0, null) {
                            final Y $observer;
                            final S $this_asFlow;
                            int label;

                            {
                                this.$this_asFlow = s0;
                                this.$observer = y0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.lifecycle.FlowLiveDataConversions.asFlow.1.1(this.$this_asFlow, this.$observer, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.lifecycle.FlowLiveDataConversions.asFlow.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                if(this.label != 0) {
                                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                }
                                r.throwOnFailure(object0);
                                this.$this_asFlow.observeForever(this.$observer);
                                return L.INSTANCE;
                            }
                        };
                        this.L$0 = y0;
                        this.label = 1;
                        if(kotlinx.coroutines.j.withContext(c10, flowLiveDataConversions$asFlow$1$10, this) == object1) {
                            return object1;
                        }
                        try {
                        label_23:
                            c1 c11 = j0.getMain().getImmediate();
                            androidx.lifecycle.FlowLiveDataConversions.asFlow.1.2 flowLiveDataConversions$asFlow$1$20 = new p(y0, null) {
                                final Y $observer;
                                final S $this_asFlow;
                                int label;

                                {
                                    this.$this_asFlow = s0;
                                    this.$observer = y0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new androidx.lifecycle.FlowLiveDataConversions.asFlow.1.2(this.$this_asFlow, this.$observer, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((androidx.lifecycle.FlowLiveDataConversions.asFlow.1.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    if(this.label != 0) {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                    r.throwOnFailure(object0);
                                    this.$this_asFlow.observeForever(this.$observer);
                                    return L.INSTANCE;
                                }
                            };
                            this.L$0 = y0;
                            this.label = 2;
                            if(kotlinx.coroutines.j.withContext(c11, flowLiveDataConversions$asFlow$1$20, this) == object1) {
                                return object1;
                            }
                        label_29:
                            this.L$0 = y0;
                            this.label = 3;
                            if(DelayKt.awaitCancellation(this) != object1) {
                                throw new KotlinNothingValueException();
                            }
                            return object1;
                        }
                        catch(Throwable throwable1) {
                            break;
                        }
                    }
                    case 1: {
                        y0 = (Y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_23;
                    }
                    case 2: {
                        y0 = (Y)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            goto label_29;
                        }
                        catch(Throwable throwable1) {
                            break;
                        }
                    }
                    case 3: {
                        y0 = (Y)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            throw new KotlinNothingValueException();
                        }
                        catch(Throwable throwable1) {
                            break;
                        }
                    }
                    case 4: {
                        throwable0 = (Throwable)this.L$0;
                        r.throwOnFailure(object0);
                        throw throwable0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                m m0 = j0.getMain().getImmediate().plus(e1.INSTANCE);
                androidx.lifecycle.FlowLiveDataConversions.asFlow.1.3 flowLiveDataConversions$asFlow$1$30 = new p(y0, null) {
                    final Y $observer;
                    final S $this_asFlow;
                    int label;

                    {
                        this.$this_asFlow = s0;
                        this.$observer = y0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final d create(Object object0, d d0) {
                        return new androidx.lifecycle.FlowLiveDataConversions.asFlow.1.3(this.$this_asFlow, this.$observer, d0);
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((V)object0), ((d)object1));
                    }

                    public final Object invoke(V v0, d d0) {
                        return ((androidx.lifecycle.FlowLiveDataConversions.asFlow.1.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        if(this.label != 0) {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                        r.throwOnFailure(object0);
                        this.$this_asFlow.removeObserver(this.$observer);
                        return L.INSTANCE;
                    }
                };
                this.L$0 = throwable1;
                this.label = 4;
                if(kotlinx.coroutines.j.withContext(m0, flowLiveDataConversions$asFlow$1$30, this) == object1) {
                    return object1;
                }
                throwable0 = throwable1;
                throw throwable0;
            }

            private static final void invokeSuspend$lambda$0(y y0, Object object0) {
                y0.trySend-JP2dKIU(object0);
            }
        }));
    }

    public static final S asLiveData(h h0) {
        A.checkNotNullParameter(h0, "<this>");
        return FlowLiveDataConversions.asLiveData$default(h0, null, 0L, 3, null);
    }

    public static final S asLiveData(h h0, Duration duration0, m m0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(duration0, "timeout");
        A.checkNotNullParameter(m0, "context");
        return FlowLiveDataConversions.asLiveData(h0, m0, c.INSTANCE.toMillis(duration0));
    }

    public static final S asLiveData(h h0, m m0) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(m0, "context");
        return FlowLiveDataConversions.asLiveData$default(h0, m0, 0L, 2, null);
    }

    public static final S asLiveData(h h0, m m0, long v) {
        A.checkNotNullParameter(h0, "<this>");
        A.checkNotNullParameter(m0, "context");
        S s0 = CoroutineLiveDataKt.liveData(m0, v, new p(h0, null) {
            final h $this_asLiveData;
            private Object L$0;
            int label;

            {
                this.$this_asLiveData = h0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.lifecycle.FlowLiveDataConversions.asLiveData.1(this.$this_asLiveData, d0);
                d1.L$0 = object0;
                return d1;
            }

            public final Object invoke(T t0, d d0) {
                return ((androidx.lifecycle.FlowLiveDataConversions.asLiveData.1)this.create(t0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((T)object0), ((d)object1));
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.lifecycle.p p0 = new androidx.lifecycle.p(((T)this.L$0));
                        this.label = 1;
                        return this.$this_asLiveData.collect(p0, this) == object1 ? object1 : L.INSTANCE;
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
        if(h0 instanceof e0) {
            if(s.a.getInstance().isMainThread()) {
                s0.setValue(((e0)h0).getValue());
                return s0;
            }
            s0.postValue(((e0)h0).getValue());
        }
        return s0;
    }

    public static S asLiveData$default(h h0, Duration duration0, m m0, int v, Object object0) {
        if((v & 2) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        return FlowLiveDataConversions.asLiveData(h0, duration0, m0);
    }

    public static S asLiveData$default(h h0, m m0, long v, int v1, Object object0) {
        if((v1 & 1) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 2) != 0) {
            v = 5000L;
        }
        return FlowLiveDataConversions.asLiveData(h0, m0, v);
    }
}

