package kotlinx.coroutines.flow;

import U7.l;
import U7.p;
import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlin.time.g;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.C;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import kotlinx.coroutines.flow.internal.FlowCoroutineKt;
import kotlinx.coroutines.flow.internal.s;
import kotlinx.coroutines.selects.m;

public abstract class FlowKt__DelayKt {
    public static final h debounce(h h0, long v) {
        int v1 = Long.compare(v, 0L);
        if(v1 < 0) {
            throw new IllegalArgumentException("Debounce timeout should not be negative");
        }
        return v1 == 0 ? h0 : FlowCoroutineKt.scopedFlow(new FlowKt__DelayKt.debounceInternal.1(new l(v) {
            final long $timeoutMillis;

            {
                this.$timeoutMillis = v;
                super(1);
            }

            public final Long invoke(Object object0) {
                return this.$timeoutMillis;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }, h0, null));
    }

    public static final h debounce(h h0, l l0) {
        return FlowCoroutineKt.scopedFlow(new FlowKt__DelayKt.debounceInternal.1(l0, h0, null));
    }

    public static final h debounce-HG0u8IE(h h0, long v) {
        return j.debounce(h0, DelayKt.toDelayMillis-LRDsOJo(v));
    }

    public static final h debounceDuration(h h0, l l0) {
        return FlowCoroutineKt.scopedFlow(new FlowKt__DelayKt.debounceInternal.1(new l(l0) {
            final l $timeout;

            {
                this.$timeout = l0;
                super(1);
            }

            public final Long invoke(Object object0) {
                return DelayKt.toDelayMillis-LRDsOJo(((g)this.$timeout.invoke(object0)).unbox-impl());
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        }, h0, null));
    }

    public static final A fixedPeriodTicker(V v0, long v1) {
        return ProduceKt.produce$default(v0, null, 0, new p(v1, null) {
            final long $delayMillis;
            private Object L$0;
            int label;

            {
                this.$delayMillis = v;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.flow.FlowKt__DelayKt.fixedPeriodTicker.1(this.$delayMillis, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__DelayKt.fixedPeriodTicker.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y0 = (y)this.L$0;
                        this.L$0 = y0;
                        this.label = 1;
                        if(DelayKt.delay(this.$delayMillis, this) != object1) {
                            goto label_18;
                        }
                        return object1;
                    }
                    case 2: {
                        y0 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    case 1: 
                    case 3: {
                        y0 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_18;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                do {
                    this.L$0 = y0;
                    this.label = 3;
                    if(DelayKt.delay(this.$delayMillis, this) == object1) {
                        return object1;
                    }
                label_18:
                    C c0 = y0.getChannel();
                    this.L$0 = y0;
                    this.label = 2;
                }
                while(c0.send(L.INSTANCE, this) != object1);
                return object1;
            }
        }, 1, null);
    }

    public static final h sample(h h0, long v) {
        if(v <= 0L) {
            throw new IllegalArgumentException("Sample period should be positive");
        }
        return FlowCoroutineKt.scopedFlow(new q(v, h0, null) {
            final long $periodMillis;
            final h $this_sample;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$periodMillis = v;
                this.$this_sample = h0;
                super(3, d0);
            }

            @Override  // U7.q
            public Object invoke(Object object0, Object object1, Object object2) {
                return this.invoke(((V)object0), ((i)object1), ((d)object2));
            }

            public final Object invoke(V v0, i i0, d d0) {
                kotlinx.coroutines.flow.FlowKt__DelayKt.sample.2 flowKt__DelayKt$sample$20 = new kotlinx.coroutines.flow.FlowKt__DelayKt.sample.2(this.$periodMillis, this.$this_sample, d0);
                flowKt__DelayKt$sample$20.L$0 = v0;
                flowKt__DelayKt$sample$20.L$1 = i0;
                return flowKt__DelayKt$sample$20.invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Ref.ObjectRef ref$ObjectRef1;
                A a2;
                A a1;
                i i1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        i i0 = (i)this.L$1;
                        A a0 = ProduceKt.produce$default(v0, null, -1, new p(null) {
                            final h $this_sample;
                            private Object L$0;
                            int label;

                            {
                                this.$this_sample = h0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new kotlinx.coroutines.flow.FlowKt__DelayKt.sample.2.values.1(this.$this_sample, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((y)object0), ((d)object1));
                            }

                            public final Object invoke(y y0, d d0) {
                                return ((kotlinx.coroutines.flow.FlowKt__DelayKt.sample.2.values.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        FlowKt__DelayKt.sample.2.values.1.1 flowKt__DelayKt$sample$2$values$1$10 = new FlowKt__DelayKt.sample.2.values.1.1(((y)this.L$0));
                                        this.label = 1;
                                        return this.$this_sample.collect(flowKt__DelayKt$sample$2$values$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                        }, 1, null);
                        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                        i1 = i0;
                        a1 = j.fixedPeriodTicker(v0, this.$periodMillis);
                        a2 = a0;
                        ref$ObjectRef1 = ref$ObjectRef0;
                        break;
                    }
                    case 1: {
                        a1 = (A)this.L$3;
                        ref$ObjectRef1 = (Ref.ObjectRef)this.L$2;
                        a2 = (A)this.L$1;
                        i1 = (i)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(ref$ObjectRef1.element != s.DONE) {
                    m m0 = new m(this.getContext());
                    m0.invoke(a2.getOnReceiveCatching(), new p(a1, null) {
                        final Ref.ObjectRef $lastValue;
                        final A $ticker;
                        Object L$0;
                        int label;

                        {
                            this.$lastValue = ref$ObjectRef0;
                            this.$ticker = a0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            d d1 = new kotlinx.coroutines.flow.FlowKt__DelayKt.sample.2.1.1(this.$lastValue, this.$ticker, d0);
                            d1.L$0 = object0;
                            return d1;
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke-WpGqRn0(((kotlinx.coroutines.channels.r)object0).unbox-impl(), ((d)object1));
                        }

                        public final Object invoke-WpGqRn0(Object object0, d d0) {
                            return ((kotlinx.coroutines.flow.FlowKt__DelayKt.sample.2.1.1)this.create(kotlinx.coroutines.channels.r.box-impl(object0), d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            if(this.label != 0) {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                            r.throwOnFailure(object0);
                            Object object1 = ((kotlinx.coroutines.channels.r)this.L$0).unbox-impl();
                            Ref.ObjectRef ref$ObjectRef0 = this.$lastValue;
                            if(!(object1 instanceof kotlinx.coroutines.channels.q)) {
                                ref$ObjectRef0.element = object1;
                            }
                            A a0 = this.$ticker;
                            if(object1 instanceof kotlinx.coroutines.channels.q) {
                                Throwable throwable0 = kotlinx.coroutines.channels.r.exceptionOrNull-impl(object1);
                                if(throwable0 != null) {
                                    throw throwable0;
                                }
                                a0.cancel(new ChildCancelledException());
                                ref$ObjectRef0.element = s.DONE;
                                return L.INSTANCE;
                            }
                            return L.INSTANCE;
                        }
                    });
                    m0.invoke(a1.getOnReceive(), new p(i1, null) {
                        final i $downstream;
                        final Ref.ObjectRef $lastValue;
                        int label;

                        {
                            this.$lastValue = ref$ObjectRef0;
                            this.$downstream = i0;
                            super(2, d0);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final d create(Object object0, d d0) {
                            return new kotlinx.coroutines.flow.FlowKt__DelayKt.sample.2.1.2(this.$lastValue, this.$downstream, d0);
                        }

                        @Override  // U7.p
                        public Object invoke(Object object0, Object object1) {
                            return this.invoke(((L)object0), ((d)object1));
                        }

                        public final Object invoke(L l0, d d0) {
                            return ((kotlinx.coroutines.flow.FlowKt__DelayKt.sample.2.1.2)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
                        }

                        @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                        public final Object invokeSuspend(Object object0) {
                            Object object1 = a.getCOROUTINE_SUSPENDED();
                            switch(this.label) {
                                case 0: {
                                    r.throwOnFailure(object0);
                                    Ref.ObjectRef ref$ObjectRef0 = this.$lastValue;
                                    Object object2 = ref$ObjectRef0.element;
                                    if(object2 == null) {
                                        return L.INSTANCE;
                                    }
                                    ref$ObjectRef0.element = null;
                                    i i0 = this.$downstream;
                                    if(object2 == s.NULL) {
                                        object2 = null;
                                    }
                                    this.label = 1;
                                    return i0.emit(object2, this) == object1 ? object1 : L.INSTANCE;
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
                    this.L$0 = i1;
                    this.L$1 = a2;
                    this.L$2 = ref$ObjectRef1;
                    this.L$3 = a1;
                    this.label = 1;
                    if(m0.doSelect(this) == object1) {
                        return object1;
                    }
                    if(false) {
                        break;
                    }
                }
                return L.INSTANCE;
            }
        });
    }

    public static final h sample-HG0u8IE(h h0, long v) {
        return j.sample(h0, DelayKt.toDelayMillis-LRDsOJo(v));
    }

    public static final h timeout-HG0u8IE(h h0, long v) {
        return FlowCoroutineKt.scopedFlow(new FlowKt__DelayKt.timeoutInternal.1(v, h0, null));
    }
}

