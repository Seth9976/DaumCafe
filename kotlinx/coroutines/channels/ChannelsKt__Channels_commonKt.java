package kotlinx.coroutines.channels;

import U7.l;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.collections.f0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.r;
import kotlinx.coroutines.y0;

public abstract class ChannelsKt__Channels_commonKt {
    public static final void cancelConsumed(A a0, Throwable throwable0) {
        CancellationException cancellationException0 = null;
        if(throwable0 != null) {
            if(throwable0 instanceof CancellationException) {
                cancellationException0 = (CancellationException)throwable0;
            }
            if(cancellationException0 == null) {
                cancellationException0 = y0.CancellationException("Channel was consumed, consumer had failed", throwable0);
            }
        }
        a0.cancel(cancellationException0);
    }

    public static final Object consume(A a0, l l0) {
        Object object0;
        try {
            object0 = l0.invoke(a0);
        }
        catch(Throwable throwable0) {
            t.cancelConsumed(a0, throwable0);
            throw throwable0;
        }
        t.cancelConsumed(a0, null);
        return object0;
    }

    public static final Object consumeEach(A a0, l l0, d d0) {
        Object object2;
        g g0;
        l l1;
        A a1;
        m m1;
        m m0;
        kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.consumeEach.1 channelsKt__Channels_commonKt$consumeEach$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.consumeEach.1) {
            channelsKt__Channels_commonKt$consumeEach$10 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.consumeEach.1)d0;
            int v = channelsKt__Channels_commonKt$consumeEach$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__Channels_commonKt$consumeEach$10 = new ContinuationImpl(d0) {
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
                        return ChannelsKt__Channels_commonKt.consumeEach(null, null, this);
                    }
                };
            }
            else {
                channelsKt__Channels_commonKt$consumeEach$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__Channels_commonKt$consumeEach$10 = new ContinuationImpl(d0) {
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
                    return ChannelsKt__Channels_commonKt.consumeEach(null, null, this);
                }
            };
        }
        Object object0 = channelsKt__Channels_commonKt$consumeEach$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__Channels_commonKt$consumeEach$10.label) {
            case 0: {
                r.throwOnFailure(object0);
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
                m1 = (m)channelsKt__Channels_commonKt$consumeEach$10.L$2;
                a1 = (A)channelsKt__Channels_commonKt$consumeEach$10.L$1;
                l1 = (l)channelsKt__Channels_commonKt$consumeEach$10.L$0;
                r.throwOnFailure(object0);
                while(true) {
                label_20:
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
            channelsKt__Channels_commonKt$consumeEach$10.L$0 = l0;
            channelsKt__Channels_commonKt$consumeEach$10.L$1 = a0;
            channelsKt__Channels_commonKt$consumeEach$10.L$2 = m0;
            channelsKt__Channels_commonKt$consumeEach$10.label = 1;
            g0 = (g)m0;
            object2 = g0.hasNext(channelsKt__Channels_commonKt$consumeEach$10);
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
            goto label_20;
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
    public static final kotlinx.coroutines.selects.g onReceiveOrNull(A a0) {
        kotlin.jvm.internal.A.checkNotNull(a0, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E of kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.onReceiveOrNull?>");
        return a0.getOnReceiveOrNull();
    }

    @f
    public static final Object receiveOrNull(A a0, d d0) {
        kotlin.jvm.internal.A.checkNotNull(a0, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E of kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.receiveOrNull?>");
        return a0.receiveOrNull(d0);
    }

    public static final Object toList(A a0, d d0) {
        Object object2;
        g g0;
        A a1;
        m m1;
        List list2;
        List list1;
        m m0;
        kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.toList.1 channelsKt__Channels_commonKt$toList$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.toList.1) {
            channelsKt__Channels_commonKt$toList$10 = (kotlinx.coroutines.channels.ChannelsKt__Channels_commonKt.toList.1)d0;
            int v = channelsKt__Channels_commonKt$toList$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__Channels_commonKt$toList$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return t.toList(null, this);
                    }
                };
            }
            else {
                channelsKt__Channels_commonKt$toList$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__Channels_commonKt$toList$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return t.toList(null, this);
                }
            };
        }
        Object object0 = channelsKt__Channels_commonKt$toList$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__Channels_commonKt$toList$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                List list0 = f0.createListBuilder();
                try {
                    m0 = a0.iterator();
                    list1 = list0;
                    list2 = list1;
                    break;
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
            }
            case 1: {
                m1 = (m)channelsKt__Channels_commonKt$toList$10.L$3;
                a1 = (A)channelsKt__Channels_commonKt$toList$10.L$2;
                list1 = (List)channelsKt__Channels_commonKt$toList$10.L$1;
                list2 = (List)channelsKt__Channels_commonKt$toList$10.L$0;
                r.throwOnFailure(object0);
                while(true) {
                label_24:
                    if(!((Boolean)object0).booleanValue()) {
                        t.cancelConsumed(a1, null);
                        return f0.build(list2);
                    }
                    list1.add(((g)m1).next());
                    m0 = (g)m1;
                    a0 = a1;
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            channelsKt__Channels_commonKt$toList$10.L$0 = list2;
            channelsKt__Channels_commonKt$toList$10.L$1 = list1;
            channelsKt__Channels_commonKt$toList$10.L$2 = a0;
            channelsKt__Channels_commonKt$toList$10.L$3 = m0;
            channelsKt__Channels_commonKt$toList$10.label = 1;
            g0 = (g)m0;
            object2 = g0.hasNext(channelsKt__Channels_commonKt$toList$10);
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
            goto label_24;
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
        return f0.build(list2);
    }
}

