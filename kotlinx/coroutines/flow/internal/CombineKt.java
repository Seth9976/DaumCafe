package kotlinx.coroutines.flow.internal;

import U7.a;
import U7.p;
import U7.q;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.L;
import kotlin.Metadata;
import kotlin.collections.G;
import kotlin.collections.x0;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.D;
import kotlinx.coroutines.JobKt__JobKt;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.V;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.B;
import kotlinx.coroutines.channels.C;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ReceiveChannel.DefaultImpls;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.n;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.internal.S;
import kotlinx.coroutines.l;

public abstract class CombineKt {
    public static final Object combineInternal(i i0, h[] arr_h, a a0, q q0, d d0) {
        Object object0 = FlowCoroutineKt.flowScope(new p(arr_h, a0, q0, i0, null) {
            final a $arrayFactory;
            final h[] $flows;
            final i $this_combineInternal;
            final q $transform;
            int I$0;
            int I$1;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$flows = arr_h;
                this.$arrayFactory = a0;
                this.$transform = q0;
                this.$this_combineInternal = i0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.flow.internal.CombineKt.combineInternal.2(this.$flows, this.$arrayFactory, this.$transform, this.$this_combineInternal, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((kotlinx.coroutines.flow.internal.CombineKt.combineInternal.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                int v5;
                Object object2;
                Object[] arr_object1;
                k k1;
                int v3;
                byte[] arr_b;
                int v1;
                Object[] arr_object;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        if(this.$flows.length == 0) {
                            return L.INSTANCE;
                        }
                        arr_object = new Object[this.$flows.length];
                        G.fill$default(arr_object, s.UNINITIALIZED, 0, 0, 6, null);
                        k k0 = n.Channel$default(this.$flows.length, null, null, 6, null);
                        AtomicInteger atomicInteger0 = new AtomicInteger(this.$flows.length);
                        v1 = 0;
                        for(int v2 = 0; v2 < this.$flows.length; ++v2) {
                            l.launch$default(v0, null, null, new p(v2, atomicInteger0, k0, null) {
                                final h[] $flows;
                                final int $i;
                                final AtomicInteger $nonClosed;
                                final k $resultChannel;
                                int label;

                                {
                                    this.$flows = arr_h;
                                    this.$i = v;
                                    this.$nonClosed = atomicInteger0;
                                    this.$resultChannel = k0;
                                    super(2, d0);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final d create(Object object0, d d0) {
                                    return new kotlinx.coroutines.flow.internal.CombineKt.combineInternal.2.1(this.$flows, this.$i, this.$nonClosed, this.$resultChannel, d0);
                                }

                                @Override  // U7.p
                                public Object invoke(Object object0, Object object1) {
                                    return this.invoke(((V)object0), ((d)object1));
                                }

                                public final Object invoke(V v0, d d0) {
                                    return ((kotlinx.coroutines.flow.internal.CombineKt.combineInternal.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                }

                                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                public final Object invokeSuspend(Object object0) {
                                    Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                    switch(this.label) {
                                        case 0: {
                                            r.throwOnFailure(object0);
                                            try {
                                                h h0 = this.$flows[this.$i];
                                                CombineKt.combineInternal.2.1.1 combineKt$combineInternal$2$1$10 = new CombineKt.combineInternal.2.1.1(this.$resultChannel, this.$i);
                                                this.label = 1;
                                                if(h0.collect(combineKt$combineInternal$2$1$10, this) == object1) {
                                                    return object1;
                                                label_9:
                                                    r.throwOnFailure(object0);
                                                }
                                                break;
                                            }
                                            catch(Throwable throwable0) {
                                                goto label_12;
                                            }
                                        }
                                        case 1: {
                                            goto label_9;
                                        label_12:
                                            if(this.$nonClosed.decrementAndGet() == 0) {
                                                B.close$default(this.$resultChannel, null, 1, null);
                                            }
                                            throw throwable0;
                                        }
                                        default: {
                                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                        }
                                    }
                                    if(this.$nonClosed.decrementAndGet() == 0) {
                                        B.close$default(this.$resultChannel, null, 1, null);
                                    }
                                    return L.INSTANCE;
                                }
                            }, 3, null);
                        }
                        arr_b = new byte[this.$flows.length];
                        v3 = this.$flows.length;
                        k1 = k0;
                        goto label_42;
                    }
                    case 1: {
                        int v4 = this.I$1;
                        v3 = this.I$0;
                        byte[] arr_b1 = (byte[])this.L$2;
                        k k2 = (k)this.L$1;
                        arr_object1 = (Object[])this.L$0;
                        r.throwOnFailure(object0);
                        object2 = ((kotlinx.coroutines.channels.r)object0).unbox-impl();
                        v5 = v4;
                        arr_b = arr_b1;
                        k1 = k2;
                        goto label_53;
                    }
                    case 2: 
                    case 3: {
                        int v6 = this.I$1;
                        v3 = this.I$0;
                        byte[] arr_b2 = (byte[])this.L$2;
                        k k3 = (k)this.L$1;
                        arr_object1 = (Object[])this.L$0;
                        r.throwOnFailure(object0);
                        v1 = v6;
                        arr_b = arr_b2;
                        k1 = k3;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    arr_object = arr_object1;
                label_42:
                    v5 = (byte)(v1 + 1);
                    this.L$0 = arr_object;
                    this.L$1 = k1;
                    this.L$2 = arr_b;
                    this.I$0 = v3;
                    this.I$1 = v5;
                    this.label = 1;
                    object2 = k1.receiveCatching-JP2dKIU(this);
                    if(object2 == object1) {
                        return object1;
                    }
                    arr_object1 = arr_object;
                label_53:
                    x0 x00 = (x0)kotlinx.coroutines.channels.r.getOrNull-impl(object2);
                    if(x00 == null) {
                        return L.INSTANCE;
                    }
                    while(true) {
                        int v7 = x00.getIndex();
                        Object object3 = arr_object1[v7];
                        arr_object1[v7] = x00.getValue();
                        if(object3 == s.UNINITIALIZED) {
                            --v3;
                        }
                        if(arr_b[v7] == v5) {
                            break;
                        }
                        arr_b[v7] = (byte)v5;
                        x0 x01 = (x0)kotlinx.coroutines.channels.r.getOrNull-impl(k1.tryReceive-PtdJZtk());
                        if(x01 == null) {
                            break;
                        }
                        x00 = x01;
                    }
                    if(v3 == 0) {
                        Object[] arr_object2 = (Object[])this.$arrayFactory.invoke();
                        if(arr_object2 == null) {
                            this.L$0 = arr_object1;
                            this.L$1 = k1;
                            this.L$2 = arr_b;
                            this.I$0 = 0;
                            this.I$1 = v5;
                            this.label = 2;
                            if(this.$transform.invoke(this.$this_combineInternal, arr_object1, this) == object1) {
                                return object1;
                            }
                        }
                        else {
                            G.copyInto$default(arr_object1, arr_object2, 0, 0, 0, 14, null);
                            this.L$0 = arr_object1;
                            this.L$1 = k1;
                            this.L$2 = arr_b;
                            this.I$0 = 0;
                            this.I$1 = v5;
                            this.label = 3;
                            if(this.$transform.invoke(this.$this_combineInternal, arr_object2, this) == object1) {
                                return object1;
                            }
                        }
                    }
                    v1 = v5;
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final h zipImpl(h h0, h h1, q q0) {
        return new j(h1, h0, q0);

        @O7.d(c = "kotlinx.coroutines.flow.internal.CombineKt$zipImpl$1$1", f = "Combine.kt", i = {0, 0}, l = {0x7B}, m = "invokeSuspend", n = {"second", "collectJob"}, s = {"L$0", "L$1"})
        @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001A\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\u008A@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lkotlinx/coroutines/V;", "Lkotlin/L;", "<anonymous>", "(Lkotlinx/coroutines/V;)V"}, k = 3, mv = {1, 9, 0})
        final class kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1 extends SuspendLambda implements p {
            final h $flow;
            final h $flow2;
            final i $this_unsafeFlow;
            final q $transform;
            private Object L$0;
            Object L$1;
            int label;

            public kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1(h h0, h h1, i i0, q q0, d d0) {
                this.$flow2 = h0;
                this.$flow = h1;
                this.$this_unsafeFlow = i0;
                this.$transform = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1(this.$flow2, this.$flow, this.$this_unsafeFlow, this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                D d2;
                A a2;
                D d1;
                A a1;
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        A a0 = ProduceKt.produce$default(v0, null, 0, new p(null) {
                            final h $flow2;
                            private Object L$0;
                            int label;

                            {
                                this.$flow2 = h0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.second.1(this.$flow2, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((y)object0), ((d)object1));
                            }

                            public final Object invoke(y y0, d d0) {
                                return ((kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.second.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        CombineKt.zipImpl.1.1.second.1.1 combineKt$zipImpl$1$1$second$1$10 = new CombineKt.zipImpl.1.1.second.1.1(((y)this.L$0));
                                        this.label = 1;
                                        return this.$flow2.collect(combineKt$zipImpl$1$1$second$1$10, this) == object1 ? object1 : L.INSTANCE;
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
                        D d0 = JobKt__JobKt.Job$default(null, 1, null);
                        kotlin.jvm.internal.A.checkNotNull(a0, "null cannot be cast to non-null type kotlinx.coroutines.channels.SendChannel<*>");
                        ((C)a0).invokeOnClose(new U7.l() {
                            final D $collectJob;

                            {
                                this.$collectJob = d0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Throwable)object0));
                                return L.INSTANCE;
                            }

                            public final void invoke(Throwable throwable0) {
                                if(((JobSupport)this.$collectJob).isActive()) {
                                    AbortFlowException abortFlowException0 = new AbortFlowException(this.$collectJob);
                                    ((JobSupport)this.$collectJob).cancel(abortFlowException0);
                                }
                            }
                        });
                        try {
                            try {
                                m m0 = v0.getCoroutineContext();
                                Object object2 = S.threadContextElements(m0);
                                m m1 = v0.getCoroutineContext().plus(d0);
                                a1 = a0;
                                d1 = d0;
                                kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.2 combineKt$zipImpl$1$1$20 = new p(m0, object2, a0, this.$this_unsafeFlow, this.$transform, d0, null) {
                                    final Object $cnt;
                                    final D $collectJob;
                                    final h $flow;
                                    final m $scopeContext;
                                    final A $second;
                                    final i $this_unsafeFlow;
                                    final q $transform;
                                    int label;

                                    {
                                        this.$flow = h0;
                                        this.$scopeContext = m0;
                                        this.$cnt = object0;
                                        this.$second = a0;
                                        this.$this_unsafeFlow = i0;
                                        this.$transform = q0;
                                        this.$collectJob = d0;
                                        super(2, d1);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.2(this.$flow, this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, this.$collectJob, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((L)object0), ((d)object1));
                                    }

                                    public final Object invoke(L l0, d d0) {
                                        return ((kotlinx.coroutines.flow.internal.CombineKt.zipImpl.1.1.2)this.create(l0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                CombineKt.zipImpl.1.1.2.1 combineKt$zipImpl$1$1$2$10 = new CombineKt.zipImpl.1.1.2.1(this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, this.$collectJob);
                                                this.label = 1;
                                                return this.$flow.collect(combineKt$zipImpl$1$1$2$10, this) == object1 ? object1 : L.INSTANCE;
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
                                this.L$0 = a0;
                                this.L$1 = d0;
                                this.label = 1;
                                d1 = d0;
                                a1 = a0;
                            }
                            catch(AbortFlowException abortFlowException0) {
                                a1 = a0;
                                a2 = a1;
                                d2 = d1;
                                goto label_41;
                            }
                            try {
                                if(kotlinx.coroutines.flow.internal.d.withContextUndispatched$default(m1, L.INSTANCE, null, combineKt$zipImpl$1$1$20, this, 4, null) == object1) {
                                    return object1;
                                }
                                a2 = a1;
                                break;
                            }
                            catch(AbortFlowException abortFlowException0) {
                            }
                            a2 = a1;
                            d2 = d1;
                            goto label_41;
                        }
                        catch(Throwable throwable0) {
                            a2 = a1;
                            ReceiveChannel.DefaultImpls.cancel$default(a2, null, 1, null);
                            throw throwable0;
                        }
                    }
                    case 1: {
                        d2 = (D)this.L$1;
                        a2 = (A)this.L$0;
                        try {
                            try {
                                r.throwOnFailure(object0);
                                break;
                            }
                            catch(AbortFlowException abortFlowException0) {
                            }
                        label_41:
                            kotlinx.coroutines.flow.internal.n.checkOwnership(abortFlowException0, d2);
                            break;
                        }
                        catch(Throwable throwable0) {
                        }
                        ReceiveChannel.DefaultImpls.cancel$default(a2, null, 1, null);
                        throw throwable0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                ReceiveChannel.DefaultImpls.cancel$default(a2, null, 1, null);
                return L.INSTANCE;
            }
        }

    }
}

