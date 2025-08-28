package kotlinx.coroutines.reactive;

import kotlin.L;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.W;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.k;
import kotlinx.coroutines.channels.y;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.flow.internal.ChannelFlow;
import kotlinx.coroutines.flow.internal.u;
import oe.b;

public final class g extends ChannelFlow {
    public final b b;

    public g(b b0, m m0, int v, BufferOverflow bufferOverflow0) {
        super(m0, v, bufferOverflow0);
        this.b = b0;
    }

    public g(b b0, m m0, int v, BufferOverflow bufferOverflow0, int v1, s s0) {
        if((v1 & 2) != 0) {
            m0 = EmptyCoroutineContext.INSTANCE;
        }
        if((v1 & 4) != 0) {
            v = -2;
        }
        if((v1 & 8) != 0) {
            bufferOverflow0 = BufferOverflow.SUSPEND;
        }
        this(b0, m0, v, bufferOverflow0);
    }

    public static final Object access$collectImpl(g g0, m m0, i i0, d d0) {
        return g0.d(m0, i0, d0);
    }

    public static final Object access$collectSlowPath(g g0, i i0, d d0) {
        g0.getClass();
        Object object0 = W.coroutineScope(new PublisherAsFlow.collectSlowPath.2(i0, g0, null), d0);
        return object0 != a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final Object b(y y0, d d0) {
        Object object0 = this.d(((kotlinx.coroutines.a)y0).getCoroutineContext(), new u(y0.getChannel()), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public final ChannelFlow c(m m0, int v, BufferOverflow bufferOverflow0) {
        return new g(this.b, m0, v, bufferOverflow0);
    }

    @Override  // kotlinx.coroutines.flow.internal.ChannelFlow
    public Object collect(i i0, d d0) {
        m m0 = d0.getContext();
        kotlin.coroutines.g g0 = (kotlin.coroutines.g)this.context.get(kotlin.coroutines.g.Key);
        if(g0 != null && !A.areEqual(g0, m0.get(kotlin.coroutines.g.Key))) {
            Object object0 = W.coroutineScope(new PublisherAsFlow.collectSlowPath.2(i0, this, null), d0);
            if(object0 != a.getCOROUTINE_SUSPENDED()) {
                object0 = L.INSTANCE;
            }
            return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
        }
        Object object1 = this.d(m0.plus(this.context), i0, d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }

    public final Object d(m m0, i i0, d d0) {
        Object object2;
        g g1;
        i i2;
        long v3;
        i i1;
        long v2;
        g g0;
        ReactiveSubscriber reactiveSubscriber1;
        PublisherAsFlow.collectImpl.1 publisherAsFlow$collectImpl$10;
        if(d0 instanceof PublisherAsFlow.collectImpl.1) {
            publisherAsFlow$collectImpl$10 = (PublisherAsFlow.collectImpl.1)d0;
            int v = publisherAsFlow$collectImpl$10.label;
            if((v & 0x80000000) == 0) {
                publisherAsFlow$collectImpl$10 = new PublisherAsFlow.collectImpl.1(this, d0);
            }
            else {
                publisherAsFlow$collectImpl$10.label = v ^ 0x80000000;
            }
        }
        else {
            publisherAsFlow$collectImpl$10 = new PublisherAsFlow.collectImpl.1(this, d0);
        }
        Object object0 = publisherAsFlow$collectImpl$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(publisherAsFlow$collectImpl$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                long v1 = this.e();
                ReactiveSubscriber reactiveSubscriber0 = new ReactiveSubscriber(this.capacity, this.onBufferOverflow, v1);
                h.injectCoroutineContext(this.b, m0).subscribe(reactiveSubscriber0);
                reactiveSubscriber1 = reactiveSubscriber0;
                g0 = this;
                v2 = 0L;
                i1 = i0;
                goto label_39;
            }
            case 1: {
                v3 = publisherAsFlow$collectImpl$10.J$0;
                reactiveSubscriber1 = (ReactiveSubscriber)publisherAsFlow$collectImpl$10.L$2;
                i2 = (i)publisherAsFlow$collectImpl$10.L$1;
                g1 = (g)publisherAsFlow$collectImpl$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    goto label_51;
                }
                catch(Throwable throwable0) {
                    reactiveSubscriber1.cancel();
                    throw throwable0;
                }
            }
            case 2: {
                v3 = publisherAsFlow$collectImpl$10.J$0;
                reactiveSubscriber1 = (ReactiveSubscriber)publisherAsFlow$collectImpl$10.L$2;
                i2 = (i)publisherAsFlow$collectImpl$10.L$1;
                g1 = (g)publisherAsFlow$collectImpl$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    while(true) {
                    label_33:
                        i1 = i2;
                        v2 = v3 + 1L;
                        if(v2 == g1.e()) {
                            reactiveSubscriber1.makeRequest();
                            v2 = 0L;
                        }
                        g0 = g1;
                    label_39:
                        publisherAsFlow$collectImpl$10.L$0 = g0;
                        publisherAsFlow$collectImpl$10.L$1 = i1;
                        publisherAsFlow$collectImpl$10.L$2 = reactiveSubscriber1;
                        publisherAsFlow$collectImpl$10.J$0 = v2;
                        publisherAsFlow$collectImpl$10.label = 1;
                        object2 = reactiveSubscriber1.takeNextOrNull(publisherAsFlow$collectImpl$10);
                        if(object2 == object1) {
                            break alab1;
                        }
                        goto label_47;
                    }
                }
                catch(Throwable throwable0) {
                    reactiveSubscriber1.cancel();
                    throw throwable0;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        return object1;
    label_47:
        i2 = i1;
        object0 = object2;
        g1 = g0;
        v3 = v2;
    label_51:
        if(object0 == null) {
            reactiveSubscriber1.cancel();
            return L.INSTANCE;
        }
        try {
            Q0.ensureActive(publisherAsFlow$collectImpl$10.getContext());
            publisherAsFlow$collectImpl$10.L$0 = g1;
            publisherAsFlow$collectImpl$10.L$1 = i2;
            publisherAsFlow$collectImpl$10.L$2 = reactiveSubscriber1;
            publisherAsFlow$collectImpl$10.J$0 = v3;
            publisherAsFlow$collectImpl$10.label = 2;
            if(i2.emit(object0, publisherAsFlow$collectImpl$10) != object1) {
                goto label_33;
            }
            return object1;
        }
        catch(Throwable throwable0) {
            reactiveSubscriber1.cancel();
            throw throwable0;
        }
    }

    public final long e() {
        long v = 0x7FFFFFFFFFFFFFFFL;
        if(this.onBufferOverflow == BufferOverflow.SUSPEND) {
            int v1 = this.capacity;
            switch(v1) {
                case -2: {
                    return (long)k.Factory.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core();
                }
                case 0: {
                    return 1L;
                label_7:
                    v = (long)v1;
                    if(v < 1L) {
                        throw new IllegalStateException("Check failed.");
                    }
                    break;
                }
                case 0x7FFFFFFF: {
                    break;
                }
                default: {
                    goto label_7;
                }
            }
        }
        return v;
    }
}

