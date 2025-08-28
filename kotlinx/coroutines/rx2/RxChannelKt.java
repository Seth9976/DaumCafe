package kotlinx.coroutines.rx2;

import U7.l;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.r;
import kotlinx.coroutines.channels.A;
import kotlinx.coroutines.channels.g;
import kotlinx.coroutines.channels.m;
import kotlinx.coroutines.channels.t;
import v7.F;
import v7.H;
import v7.q;
import v7.w;

public abstract class RxChannelKt {
    public static final Object collect(F f0, l l0, d d0) {
        Object object2;
        g g0;
        l l1;
        A a1;
        m m1;
        m m0;
        A a0;
        kotlinx.coroutines.rx2.RxChannelKt.collect.2 rxChannelKt$collect$20;
        if(d0 instanceof kotlinx.coroutines.rx2.RxChannelKt.collect.2) {
            rxChannelKt$collect$20 = (kotlinx.coroutines.rx2.RxChannelKt.collect.2)d0;
            int v = rxChannelKt$collect$20.label;
            if((v & 0x80000000) == 0) {
                rxChannelKt$collect$20 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return RxChannelKt.collect(null, null, this);
                    }
                };
            }
            else {
                rxChannelKt$collect$20.label = v ^ 0x80000000;
            }
        }
        else {
            rxChannelKt$collect$20 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return RxChannelKt.collect(null, null, this);
                }
            };
        }
        Object object0 = rxChannelKt$collect$20.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(rxChannelKt$collect$20.label) {
            case 0: {
                r.throwOnFailure(object0);
                a0 = RxChannelKt.toChannel(f0);
                try {
                    m0 = a0.iterator();
                    break;
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
            }
            case 1: {
                m1 = (m)rxChannelKt$collect$20.L$2;
                a1 = (A)rxChannelKt$collect$20.L$1;
                l1 = (l)rxChannelKt$collect$20.L$0;
                r.throwOnFailure(object0);
                while(true) {
                label_21:
                    if(!((Boolean)object0).booleanValue()) {
                        t.cancelConsumed(a1, null);
                        return L.INSTANCE;
                    }
                    m0 = (g)m1;
                    l1.invoke(((g)m0).next());
                    a0 = a1;
                    l0 = l1;
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            rxChannelKt$collect$20.L$0 = l0;
            rxChannelKt$collect$20.L$1 = a0;
            rxChannelKt$collect$20.L$2 = m0;
            rxChannelKt$collect$20.label = 1;
            g0 = (g)m0;
            object2 = g0.hasNext(rxChannelKt$collect$20);
        }
        catch(Throwable throwable0) {
            a1 = a0;
            throwable1 = throwable0;
            throw throwable1;
        }
        if(object2 == object1) {
            return object1;
        }
        try {
            a1 = a0;
            m1 = g0;
            object0 = object2;
            l1 = l0;
            goto label_21;
        }
        catch(Throwable throwable1) {
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
        t.cancelConsumed(a1, null);
        return L.INSTANCE;
    }

    public static final Object collect(w w0, l l0, d d0) {
        Object object2;
        g g0;
        l l1;
        A a1;
        m m1;
        m m0;
        A a0;
        kotlinx.coroutines.rx2.RxChannelKt.collect.1 rxChannelKt$collect$10;
        if(d0 instanceof kotlinx.coroutines.rx2.RxChannelKt.collect.1) {
            rxChannelKt$collect$10 = (kotlinx.coroutines.rx2.RxChannelKt.collect.1)d0;
            int v = rxChannelKt$collect$10.label;
            if((v & 0x80000000) == 0) {
                rxChannelKt$collect$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return RxChannelKt.collect(null, null, this);
                    }
                };
            }
            else {
                rxChannelKt$collect$10.label = v ^ 0x80000000;
            }
        }
        else {
            rxChannelKt$collect$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return RxChannelKt.collect(null, null, this);
                }
            };
        }
        Object object0 = rxChannelKt$collect$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(rxChannelKt$collect$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                a0 = RxChannelKt.toChannel(w0);
                try {
                    m0 = a0.iterator();
                    break;
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
            }
            case 1: {
                m1 = (m)rxChannelKt$collect$10.L$2;
                a1 = (A)rxChannelKt$collect$10.L$1;
                l1 = (l)rxChannelKt$collect$10.L$0;
                r.throwOnFailure(object0);
                while(true) {
                label_21:
                    if(!((Boolean)object0).booleanValue()) {
                        t.cancelConsumed(a1, null);
                        return L.INSTANCE;
                    }
                    m0 = (g)m1;
                    l1.invoke(((g)m0).next());
                    a0 = a1;
                    l0 = l1;
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            rxChannelKt$collect$10.L$0 = l0;
            rxChannelKt$collect$10.L$1 = a0;
            rxChannelKt$collect$10.L$2 = m0;
            rxChannelKt$collect$10.label = 1;
            g0 = (g)m0;
            object2 = g0.hasNext(rxChannelKt$collect$10);
        }
        catch(Throwable throwable0) {
            a1 = a0;
            throwable1 = throwable0;
            throw throwable1;
        }
        if(object2 == object1) {
            return object1;
        }
        try {
            a1 = a0;
            m1 = g0;
            object0 = object2;
            l1 = l0;
            goto label_21;
        }
        catch(Throwable throwable1) {
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
        t.cancelConsumed(a1, null);
        return L.INSTANCE;
    }

    @f
    public static final A openSubscription(F f0) {
        A a0 = new kotlinx.coroutines.rx2.m();
        f0.subscribe(((H)a0));
        return a0;
    }

    @f
    public static final A openSubscription(w w0) {
        A a0 = new kotlinx.coroutines.rx2.m();
        ((q)w0).subscribe(((v7.t)a0));
        return a0;
    }

    public static final A toChannel(F f0) {
        A a0 = new kotlinx.coroutines.rx2.m();
        f0.subscribe(((H)a0));
        return a0;
    }

    public static final A toChannel(w w0) {
        A a0 = new kotlinx.coroutines.rx2.m();
        ((q)w0).subscribe(((v7.t)a0));
        return a0;
    }
}

