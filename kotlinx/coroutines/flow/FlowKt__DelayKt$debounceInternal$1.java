package kotlinx.coroutines.flow;

import O7.d;
import U7.l;
import U7.p;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref.LongRef;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.internal.s;
import kotlinx.coroutines.internal.N;
import kotlinx.coroutines.selects.b;
import kotlinx.coroutines.selects.m;

@d(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$debounceInternal$1", f = "Delay.kt", i = {0, 0, 0, 0, 1, 1, 1}, l = {0xD7, 418}, m = "invokeSuspend", n = {"downstream", "values", "lastValue", "timeoutMillis", "downstream", "values", "lastValue"}, s = {"L$0", "L$1", "L$2", "L$3", "L$0", "L$1", "L$2"})
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008A@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/V;", "Lkotlinx/coroutines/flow/i;", "downstream", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;Lkotlinx/coroutines/flow/i;)V"}, k = 3, mv = {1, 9, 0})
final class FlowKt__DelayKt.debounceInternal.1 extends SuspendLambda implements q {
    final h $this_debounceInternal;
    final l $timeoutMillisSelector;
    private Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    public FlowKt__DelayKt.debounceInternal.1(l l0, h h0, kotlin.coroutines.d d0) {
        this.$timeoutMillisSelector = l0;
        this.$this_debounceInternal = h0;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((V)object0), ((i)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(V v0, i i0, kotlin.coroutines.d d0) {
        FlowKt__DelayKt.debounceInternal.1 flowKt__DelayKt$debounceInternal$10 = new FlowKt__DelayKt.debounceInternal.1(this.$timeoutMillisSelector, this.$this_debounceInternal, d0);
        flowKt__DelayKt$debounceInternal$10.L$0 = v0;
        flowKt__DelayKt$debounceInternal$10.L$1 = i0;
        return flowKt__DelayKt$debounceInternal$10.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        i i2;
        A a2;
        Ref.ObjectRef ref$ObjectRef1;
        Ref.LongRef ref$LongRef0;
        A a1;
        i i1;
        Ref.ObjectRef ref$ObjectRef0;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                i i0 = (i)this.L$1;
                A a0 = ProduceKt.produce$default(v0, null, 0, new p(null) {
                    final h $this_debounceInternal;
                    private Object L$0;
                    int label;

                    {
                        this.$this_debounceInternal = h0;
                        super(2, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                        kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__DelayKt.debounceInternal.1.values.1(this.$this_debounceInternal, d0);
                        d1.L$0 = object0;
                        return d1;
                    }

                    @Override  // U7.p
                    public Object invoke(Object object0, Object object1) {
                        return this.invoke(((y)object0), ((kotlin.coroutines.d)object1));
                    }

                    public final Object invoke(y y0, kotlin.coroutines.d d0) {
                        return ((kotlinx.coroutines.flow.FlowKt__DelayKt.debounceInternal.1.values.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                FlowKt__DelayKt.debounceInternal.1.values.1.1 flowKt__DelayKt$debounceInternal$1$values$1$10 = new FlowKt__DelayKt.debounceInternal.1.values.1.1(((y)this.L$0));
                                this.label = 1;
                                return this.$this_debounceInternal.collect(flowKt__DelayKt$debounceInternal$1$values$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                }, 3, null);
                ref$ObjectRef0 = new Ref.ObjectRef();
                i1 = i0;
                a1 = a0;
                goto label_25;
            }
            case 1: {
                ref$LongRef0 = (Ref.LongRef)this.L$3;
                ref$ObjectRef0 = (Ref.ObjectRef)this.L$2;
                a1 = (A)this.L$1;
                i1 = (i)this.L$0;
                r.throwOnFailure(object0);
                ref$ObjectRef0.element = null;
                goto label_47;
            }
            case 2: {
                ref$ObjectRef1 = (Ref.ObjectRef)this.L$2;
                a2 = (A)this.L$1;
                i2 = (i)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            i1 = i2;
            a1 = a2;
            ref$ObjectRef0 = ref$ObjectRef1;
        label_25:
            if(ref$ObjectRef0.element == s.DONE) {
                break;
            }
            ref$LongRef0 = new Ref.LongRef();
            Object object2 = ref$ObjectRef0.element;
            if(object2 != null) {
                l l0 = this.$timeoutMillisSelector;
                N n0 = s.NULL;
                if(object2 == n0) {
                    object2 = null;
                }
                long v1 = ((Number)l0.invoke(object2)).longValue();
                ref$LongRef0.element = v1;
                if(v1 < 0L) {
                    throw new IllegalArgumentException("Debounce timeout should not be negative");
                }
                if(v1 == 0L) {
                    this.L$0 = i1;
                    this.L$1 = a1;
                    this.L$2 = ref$ObjectRef0;
                    this.L$3 = ref$LongRef0;
                    this.label = 1;
                    if(i1.emit((ref$ObjectRef0.element == n0 ? null : ref$ObjectRef0.element), this) == object1) {
                        return object1;
                    }
                    ref$ObjectRef0.element = null;
                }
            }
        label_47:
            ref$ObjectRef1 = ref$ObjectRef0;
            a2 = a1;
            i2 = i1;
            m m0 = new m(this.getContext());
            if(ref$ObjectRef1.element != null) {
                b.onTimeout(m0, ref$LongRef0.element, new l(ref$ObjectRef1, null) {
                    final i $downstream;
                    final Ref.ObjectRef $lastValue;
                    int label;

                    {
                        this.$downstream = i0;
                        this.$lastValue = ref$ObjectRef0;
                        super(1, d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                        return new kotlinx.coroutines.flow.FlowKt__DelayKt.debounceInternal.1.3.1(this.$downstream, this.$lastValue, d0);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return this.invoke(((kotlin.coroutines.d)object0));
                    }

                    public final Object invoke(kotlin.coroutines.d d0) {
                        return ((kotlinx.coroutines.flow.FlowKt__DelayKt.debounceInternal.1.3.1)this.create(d0)).invokeSuspend(L.INSTANCE);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        Object object1 = a.getCOROUTINE_SUSPENDED();
                        switch(this.label) {
                            case 0: {
                                r.throwOnFailure(object0);
                                this.label = 1;
                                if(this.$downstream.emit((this.$lastValue.element == s.NULL ? null : this.$lastValue.element), this) == object1) {
                                    return object1;
                                }
                                break;
                            }
                            case 1: {
                                r.throwOnFailure(object0);
                                break;
                            }
                            default: {
                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                            }
                        }
                        this.$lastValue.element = null;
                        return L.INSTANCE;
                    }
                });
            }
            m0.invoke(a2.getOnReceiveCatching(), new p(i2, null) {
                final i $downstream;
                final Ref.ObjectRef $lastValue;
                Object L$0;
                Object L$1;
                int label;

                {
                    this.$lastValue = ref$ObjectRef0;
                    this.$downstream = i0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__DelayKt.debounceInternal.1.3.2(this.$lastValue, this.$downstream, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke-WpGqRn0(((kotlinx.coroutines.channels.r)object0).unbox-impl(), ((kotlin.coroutines.d)object1));
                }

                public final Object invoke-WpGqRn0(Object object0, kotlin.coroutines.d d0) {
                    return ((kotlinx.coroutines.flow.FlowKt__DelayKt.debounceInternal.1.3.2)this.create(kotlinx.coroutines.channels.r.box-impl(object0), d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Ref.ObjectRef ref$ObjectRef0;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            Object object2 = ((kotlinx.coroutines.channels.r)this.L$0).unbox-impl();
                            ref$ObjectRef0 = this.$lastValue;
                            if(!(object2 instanceof kotlinx.coroutines.channels.q)) {
                                ref$ObjectRef0.element = object2;
                            }
                            i i0 = this.$downstream;
                            if(!(object2 instanceof kotlinx.coroutines.channels.q)) {
                                return L.INSTANCE;
                            }
                            Throwable throwable0 = kotlinx.coroutines.channels.r.exceptionOrNull-impl(object2);
                            if(throwable0 != null) {
                                throw throwable0;
                            }
                            Object object3 = ref$ObjectRef0.element;
                            if(object3 != null) {
                                if(object3 == s.NULL) {
                                    object3 = null;
                                }
                                this.L$0 = object2;
                                this.L$1 = ref$ObjectRef0;
                                this.label = 1;
                                if(i0.emit(object3, this) == object1) {
                                    return object1;
                                }
                            }
                            break;
                        }
                        case 1: {
                            Ref.ObjectRef ref$ObjectRef1 = (Ref.ObjectRef)this.L$1;
                            r.throwOnFailure(object0);
                            ref$ObjectRef0 = ref$ObjectRef1;
                            break;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    ref$ObjectRef0.element = s.DONE;
                    return L.INSTANCE;
                }
            });
            this.L$0 = i2;
            this.L$1 = a2;
            this.L$2 = ref$ObjectRef1;
            this.L$3 = null;
            this.label = 2;
            if(m0.doSelect(this) != object1) {
                continue;
            }
            return object1;
        }
        return L.INSTANCE;
    }
}

