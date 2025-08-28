package kotlinx.coroutines.flow;

import O7.d;
import U7.l;
import U7.p;
import U7.q;
import kotlin.L;
import kotlin.Metadata;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.r;
import kotlin.time.g;
import kotlinx.coroutines.TimeoutCancellationException;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.o;
import kotlinx.coroutines.selects.b;
import kotlinx.coroutines.selects.m;

@d(c = "kotlinx.coroutines.flow.FlowKt__DelayKt$timeoutInternal$1", f = "Delay.kt", i = {0, 0}, l = {0x1A0}, m = "invokeSuspend", n = {"downStream", "values"}, s = {"L$0", "L$1"})
@Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u0000*\u00020\u00012\f\u0010\u0003\u001A\b\u0012\u0004\u0012\u00028\u00000\u0002H\u008A@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T", "Lkotlinx/coroutines/V;", "Lkotlinx/coroutines/flow/i;", "downStream", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;Lkotlinx/coroutines/flow/i;)V"}, k = 3, mv = {1, 9, 0})
final class FlowKt__DelayKt.timeoutInternal.1 extends SuspendLambda implements q {
    final h $this_timeoutInternal;
    final long $timeout;
    long J$0;
    private Object L$0;
    Object L$1;
    int label;

    public FlowKt__DelayKt.timeoutInternal.1(long v, h h0, kotlin.coroutines.d d0) {
        this.$timeout = v;
        this.$this_timeoutInternal = h0;
        super(3, d0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((V)object0), ((i)object1), ((kotlin.coroutines.d)object2));
    }

    public final Object invoke(V v0, i i0, kotlin.coroutines.d d0) {
        FlowKt__DelayKt.timeoutInternal.1 flowKt__DelayKt$timeoutInternal$10 = new FlowKt__DelayKt.timeoutInternal.1(this.$timeout, this.$this_timeoutInternal, d0);
        flowKt__DelayKt$timeoutInternal$10.L$0 = v0;
        flowKt__DelayKt$timeoutInternal$10.L$1 = i0;
        return flowKt__DelayKt$timeoutInternal$10.invokeSuspend(L.INSTANCE);
    }

    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object object0) {
        A a1;
        i i1;
        long v2;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(this.label) {
            case 0: {
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                i i0 = (i)this.L$1;
                long v1 = g.Companion.getZERO-UwyO8pc();
                if(g.compareTo-LRDsOJo(this.$timeout, v1) <= 0) {
                    throw new TimeoutCancellationException("Timed out immediately");
                }
                A a0 = j.produceIn(j.buffer$default(this.$this_timeoutInternal, 0, null, 2, null), v0);
                v2 = this.$timeout;
                i1 = i0;
                a1 = a0;
                goto label_20;
            }
            case 1: {
                v2 = this.J$0;
                a1 = (A)this.L$1;
                i1 = (i)this.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        do {
            if(!((Boolean)object0).booleanValue()) {
                return L.INSTANCE;
            }
        label_20:
            m m0 = new m(this.getContext());
            m0.invoke(a1.getOnReceiveCatching(), new p(null) {
                final i $downStream;
                Object L$0;
                int label;

                {
                    this.$downStream = i0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(Object object0, kotlin.coroutines.d d0) {
                    kotlin.coroutines.d d1 = new kotlinx.coroutines.flow.FlowKt__DelayKt.timeoutInternal.1.1.1(this.$downStream, d0);
                    d1.L$0 = object0;
                    return d1;
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke-WpGqRn0(((kotlinx.coroutines.channels.r)object0).unbox-impl(), ((kotlin.coroutines.d)object1));
                }

                public final Object invoke-WpGqRn0(Object object0, kotlin.coroutines.d d0) {
                    return ((kotlinx.coroutines.flow.FlowKt__DelayKt.timeoutInternal.1.1.1)this.create(kotlinx.coroutines.channels.r.box-impl(object0), d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Object object2;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            object2 = ((kotlinx.coroutines.channels.r)this.L$0).unbox-impl();
                            i i0 = this.$downStream;
                            if(!(object2 instanceof kotlinx.coroutines.channels.q)) {
                                this.L$0 = object2;
                                this.label = 1;
                                if(i0.emit(object2, this) == object1) {
                                    return object1;
                                }
                            }
                            break;
                        }
                        case 1: {
                            Object object3 = this.L$0;
                            r.throwOnFailure(object0);
                            object2 = object3;
                            break;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    if(object2 instanceof o) {
                        Throwable throwable0 = kotlinx.coroutines.channels.r.exceptionOrNull-impl(object2);
                        if(throwable0 != null) {
                            throw throwable0;
                        }
                        return O7.a.boxBoolean(false);
                    }
                    return O7.a.boxBoolean(true);
                }
            });
            b.onTimeout-8Mi8wO0(m0, v2, new l(null) {
                final long $timeout;
                int label;

                {
                    this.$timeout = v;
                    super(1, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final kotlin.coroutines.d create(kotlin.coroutines.d d0) {
                    return new kotlinx.coroutines.flow.FlowKt__DelayKt.timeoutInternal.1.1.2(this.$timeout, d0);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((kotlin.coroutines.d)object0));
                }

                public final Object invoke(kotlin.coroutines.d d0) {
                    return ((kotlinx.coroutines.flow.FlowKt__DelayKt.timeoutInternal.1.1.2)this.create(d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    if(this.label != 0) {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                    r.throwOnFailure(object0);
                    throw new TimeoutCancellationException("Timed out waiting for " + g.toString-impl(this.$timeout));
                }
            });
            this.L$0 = i1;
            this.L$1 = a1;
            this.J$0 = v2;
            this.label = 1;
            object0 = m0.doSelect(this);
        }
        while(object0 != object1);
        return object1;
    }
}

