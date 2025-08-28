package kotlinx.coroutines.channels;

import U7.l;
import U7.p;
import U7.q;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.NoSuchElementException;
import kotlin.L;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.x0;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.f;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.IntRef;
import kotlin.r;
import kotlinx.coroutines.D0;
import kotlinx.coroutines.j0;

public abstract class ChannelsKt__DeprecatedKt {
    @f
    public static final Object any(A a0, d d0) {
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.any.1 channelsKt__DeprecatedKt$any$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.any.1) {
            channelsKt__DeprecatedKt$any$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.any.1)d0;
            int v = channelsKt__DeprecatedKt$any$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$any$10 = new ContinuationImpl(d0) {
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
                        return t.any(null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$any$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$any$10 = new ContinuationImpl(d0) {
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
                    return t.any(null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$any$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelsKt__DeprecatedKt$any$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m m0 = a0.iterator();
                    channelsKt__DeprecatedKt$any$10.L$0 = a0;
                    channelsKt__DeprecatedKt$any$10.label = 1;
                    object0 = ((g)m0).hasNext(channelsKt__DeprecatedKt$any$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    break;
                }
                catch(Throwable throwable0) {
                    t.cancelConsumed(a0, throwable0);
                    throw throwable0;
                }
            }
            case 1: {
                a0 = (A)channelsKt__DeprecatedKt$any$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    break;
                }
                catch(Throwable throwable0) {
                    t.cancelConsumed(a0, throwable0);
                    throw throwable0;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        t.cancelConsumed(a0, null);
        return object0;
    }

    @f
    public static final Object consume(c c0, l l0) {
        Object object0;
        A a0 = c0.openSubscription();
        try {
            object0 = l0.invoke(a0);
        }
        catch(Throwable throwable0) {
            ReceiveChannel.DefaultImpls.cancel$default(a0, null, 1, null);
            throw throwable0;
        }
        ReceiveChannel.DefaultImpls.cancel$default(a0, null, 1, null);
        return object0;
    }

    @f
    public static final Object consumeEach(c c0, l l0, d d0) {
        Object object2;
        g g0;
        l l1;
        A a1;
        m m1;
        m m0;
        A a0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.consumeEach.1 channelsKt__DeprecatedKt$consumeEach$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.consumeEach.1) {
            channelsKt__DeprecatedKt$consumeEach$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.consumeEach.1)d0;
            int v = channelsKt__DeprecatedKt$consumeEach$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$consumeEach$10 = new ContinuationImpl(d0) {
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
                        return ChannelsKt__DeprecatedKt.consumeEach(null, null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$consumeEach$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$consumeEach$10 = new ContinuationImpl(d0) {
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
                    return ChannelsKt__DeprecatedKt.consumeEach(null, null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$consumeEach$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__DeprecatedKt$consumeEach$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                a0 = c0.openSubscription();
                try {
                    m0 = a0.iterator();
                    break;
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    ReceiveChannel.DefaultImpls.cancel$default(a1, null, 1, null);
                    throw throwable1;
                }
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$consumeEach$10.L$2;
                a1 = (A)channelsKt__DeprecatedKt$consumeEach$10.L$1;
                l1 = (l)channelsKt__DeprecatedKt$consumeEach$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    while(true) {
                    label_21:
                        if(!((Boolean)object0).booleanValue()) {
                            goto label_47;
                        }
                        m0 = (g)m1;
                        l1.invoke(((g)m0).next());
                        a0 = a1;
                        l0 = l1;
                        break alab1;
                    }
                }
                catch(Throwable throwable1) {
                    ReceiveChannel.DefaultImpls.cancel$default(a1, null, 1, null);
                    throw throwable1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            channelsKt__DeprecatedKt$consumeEach$10.L$0 = l0;
            channelsKt__DeprecatedKt$consumeEach$10.L$1 = a0;
            channelsKt__DeprecatedKt$consumeEach$10.L$2 = m0;
            channelsKt__DeprecatedKt$consumeEach$10.label = 1;
            g0 = (g)m0;
            object2 = g0.hasNext(channelsKt__DeprecatedKt$consumeEach$10);
        }
        catch(Throwable throwable0) {
            a1 = a0;
            throwable1 = throwable0;
            ReceiveChannel.DefaultImpls.cancel$default(a1, null, 1, null);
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
        ReceiveChannel.DefaultImpls.cancel$default(a1, null, 1, null);
        throw throwable1;
    label_47:
        ReceiveChannel.DefaultImpls.cancel$default(a1, null, 1, null);
        return L.INSTANCE;
    }

    public static final l consumes(A a0) {
        return new l(a0) {
            final A $this_consumes;

            {
                this.$this_consumes = a0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                t.cancelConsumed(this.$this_consumes, throwable0);
            }
        };
    }

    public static final l consumesAll(A[] arr_a) {
        return new l(arr_a) {
            final A[] $channels;

            {
                this.$channels = arr_a;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                A[] arr_a = this.$channels;
                Throwable throwable1 = null;
                for(int v = 0; v < arr_a.length; ++v) {
                    A a0 = arr_a[v];
                    try {
                        t.cancelConsumed(a0, throwable0);
                    }
                    catch(Throwable throwable2) {
                        if(throwable1 == null) {
                            throwable1 = throwable2;
                        }
                        else {
                            kotlin.g.addSuppressed(throwable1, throwable2);
                        }
                    }
                }
                if(throwable1 != null) {
                    throw throwable1;
                }
            }
        };
    }

    @f
    public static final Object count(A a0, d d0) {
        Object object2;
        g g0;
        A a1;
        m m1;
        Ref.IntRef ref$IntRef1;
        m m0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.count.1 channelsKt__DeprecatedKt$count$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.count.1) {
            channelsKt__DeprecatedKt$count$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.count.1)d0;
            int v = channelsKt__DeprecatedKt$count$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$count$10 = new ContinuationImpl(d0) {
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
                        return t.count(null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$count$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$count$10 = new ContinuationImpl(d0) {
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
                    return t.count(null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$count$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__DeprecatedKt$count$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                Ref.IntRef ref$IntRef0 = new Ref.IntRef();
                try {
                    m0 = a0.iterator();
                    ref$IntRef1 = ref$IntRef0;
                    break;
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$count$10.L$2;
                a1 = (A)channelsKt__DeprecatedKt$count$10.L$1;
                ref$IntRef1 = (Ref.IntRef)channelsKt__DeprecatedKt$count$10.L$0;
                r.throwOnFailure(object0);
                while(true) {
                label_22:
                    if(!((Boolean)object0).booleanValue()) {
                        t.cancelConsumed(a1, null);
                        return O7.a.boxInt(ref$IntRef1.element);
                    }
                    ((g)m1).next();
                    ++ref$IntRef1.element;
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
            channelsKt__DeprecatedKt$count$10.L$0 = ref$IntRef1;
            channelsKt__DeprecatedKt$count$10.L$1 = a0;
            channelsKt__DeprecatedKt$count$10.L$2 = m0;
            channelsKt__DeprecatedKt$count$10.label = 1;
            g0 = (g)m0;
            object2 = g0.hasNext(channelsKt__DeprecatedKt$count$10);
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
            goto label_22;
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
        return O7.a.boxInt(ref$IntRef1.element);
    }

    @f
    public static final A distinct(A a0) {
        return t.distinctBy$default(a0, null, new p(null) {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.distinct.1(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((d)object1));
            }

            public final Object invoke(Object object0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.distinct.1)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return this.L$0;
            }
        }, 1, null);
    }

    public static final A distinctBy(A a0, kotlin.coroutines.m m0, p p0) {
        l l0 = t.consumes(a0);
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.distinctBy.1 channelsKt__DeprecatedKt$distinctBy$10 = new p(a0, p0, null) {
            final p $selector;
            final A $this_distinctBy;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
                this.$this_distinctBy = a0;
                this.$selector = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.distinctBy.1(this.$this_distinctBy, this.$selector, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.distinctBy.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                m m3;
                Object object3;
                y y2;
                HashSet hashSet1;
                m m1;
                y y1;
                m m0;
                HashSet hashSet0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = (y)this.L$0;
                        hashSet0 = new HashSet();
                        m0 = this.$this_distinctBy.iterator();
                        y1 = y0;
                        goto label_32;
                    }
                    case 1: {
                        m1 = (m)this.L$2;
                        hashSet1 = (HashSet)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_43;
                    }
                    case 2: {
                        Object object2 = this.L$3;
                        m m2 = (m)this.L$2;
                        HashSet hashSet2 = (HashSet)this.L$1;
                        y2 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        object3 = object2;
                        hashSet0 = hashSet2;
                        m3 = m2;
                        goto label_58;
                    }
                    case 3: {
                        Object object4 = this.L$3;
                        m0 = (m)this.L$2;
                        HashSet hashSet3 = (HashSet)this.L$1;
                        y2 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        object0 = object4;
                        hashSet0 = hashSet3;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            alab1:
                while(true) {
                    y1 = y2;
                    hashSet0.add(object0);
                    while(true) {
                    label_32:
                        this.L$0 = y1;
                        this.L$1 = hashSet0;
                        this.L$2 = m0;
                        this.L$3 = null;
                        this.label = 1;
                        Object object5 = ((g)m0).hasNext(this);
                        if(object5 == object1) {
                            return object1;
                        }
                        m1 = (g)m0;
                        object0 = object5;
                        hashSet1 = hashSet0;
                    label_43:
                        if(!((Boolean)object0).booleanValue()) {
                            break alab1;
                        }
                        Object object6 = ((g)m1).next();
                        this.L$0 = y1;
                        this.L$1 = hashSet1;
                        this.L$2 = (g)m1;
                        this.L$3 = object6;
                        this.label = 2;
                        Object object7 = this.$selector.invoke(object6, this);
                        if(object7 == object1) {
                            return object1;
                        }
                        object3 = object6;
                        object0 = object7;
                        y2 = y1;
                        m3 = (g)m1;
                        hashSet0 = hashSet1;
                    label_58:
                        if(!hashSet0.contains(object0)) {
                            this.L$0 = y2;
                            this.L$1 = hashSet0;
                            this.L$2 = m3;
                            this.L$3 = object0;
                            this.label = 3;
                            if(y2.send(object3, this) == object1) {
                                return object1;
                            }
                            m0 = m3;
                            break;
                        }
                        m0 = m3;
                        y1 = y2;
                    }
                }
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$distinctBy$10, 6, null);
    }

    public static A distinctBy$default(A a0, kotlin.coroutines.m m0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.distinctBy(a0, m0, p0);
    }

    @f
    public static final A drop(A a0, int v, kotlin.coroutines.m m0) {
        l l0 = t.consumes(a0);
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.drop.1 channelsKt__DeprecatedKt$drop$10 = new p(v, a0, null) {
            final int $n;
            final A $this_drop;
            int I$0;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$n = v;
                this.$this_drop = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.drop.1(this.$n, this.$this_drop, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.drop.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y2;
                m m3;
                m m2;
                y y1;
                m m0;
                int v;
                y y0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y0 = (y)this.L$0;
                        v = this.$n;
                        if(v < 0) {
                            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
                        }
                        if(v > 0) {
                            m0 = this.$this_drop.iterator();
                            y1 = y0;
                            goto label_21;
                        }
                        m2 = this.$this_drop.iterator();
                        goto label_40;
                    }
                    case 1: {
                        v = this.I$0;
                        m m1 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        while(((Boolean)object0).booleanValue()) {
                            m0 = (g)m1;
                            ((g)m0).next();
                            --v;
                            if(v == 0) {
                                break;
                            }
                        label_21:
                            this.L$0 = y1;
                            this.L$1 = m0;
                            this.I$0 = v;
                            this.label = 1;
                            m1 = (g)m0;
                            object0 = ((g)m1).hasNext(this);
                            if(object0 != object1) {
                                continue;
                            }
                            return object1;
                        }
                        y0 = y1;
                        m2 = this.$this_drop.iterator();
                        goto label_40;
                    }
                    case 2: {
                        m3 = (m)this.L$1;
                        y2 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_49;
                    }
                    case 3: {
                        m2 = (m)this.L$1;
                        y2 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    y0 = y2;
                label_40:
                    this.L$0 = y0;
                    this.L$1 = m2;
                    this.label = 2;
                    m3 = (g)m2;
                    Object object2 = ((g)m3).hasNext(this);
                    if(object2 == object1) {
                        return object1;
                    }
                    y2 = y0;
                    object0 = object2;
                label_49:
                    if(!((Boolean)object0).booleanValue()) {
                        break;
                    }
                    m2 = (g)m3;
                    Object object3 = ((g)m2).next();
                    this.L$0 = y2;
                    this.L$1 = m2;
                    this.label = 3;
                    if(y2.send(object3, this) != object1) {
                        continue;
                    }
                    return object1;
                }
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$drop$10, 6, null);
    }

    public static A drop$default(A a0, int v, kotlin.coroutines.m m0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.drop(a0, v, m0);
    }

    @f
    public static final A dropWhile(A a0, kotlin.coroutines.m m0, p p0) {
        l l0 = t.consumes(a0);
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.dropWhile.1 channelsKt__DeprecatedKt$dropWhile$10 = new p(a0, p0, null) {
            final p $predicate;
            final A $this_dropWhile;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$this_dropWhile = a0;
                this.$predicate = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.dropWhile.1(this.$this_dropWhile, this.$predicate, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.dropWhile.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y0;
                m m0;
                m m1;
                y y1;
                m m3;
                Object object3;
                y y2;
                y y3;
                m m4;
                m m5;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y4 = (y)this.L$0;
                        m3 = this.$this_dropWhile.iterator();
                        for(y3 = y4; true; y3 = y2) {
                            this.L$0 = y3;
                            this.L$1 = m3;
                            this.L$2 = null;
                            this.label = 1;
                            m4 = (g)m3;
                            object0 = ((g)m4).hasNext(this);
                            if(object0 == object1) {
                                return object1;
                            }
                        label_37:
                            if(!((Boolean)object0).booleanValue()) {
                                break;
                            }
                            Object object4 = ((g)m4).next();
                            this.L$0 = y3;
                            this.L$1 = (g)m4;
                            this.L$2 = object4;
                            this.label = 2;
                            Object object5 = this.$predicate.invoke(object4, this);
                            if(object5 == object1) {
                                return object1;
                            }
                            m3 = (g)m4;
                            object0 = object5;
                            y2 = y3;
                            object3 = object4;
                        label_50:
                            if(!((Boolean)object0).booleanValue()) {
                                this.L$0 = y2;
                                this.L$1 = null;
                                this.L$2 = null;
                                this.label = 3;
                                if(y2.send(object3, this) == object1) {
                                    return object1;
                                }
                                y1 = y2;
                            label_58:
                                y3 = y1;
                                break;
                            }
                        }
                        m5 = this.$this_dropWhile.iterator();
                        break;
                    }
                    case 1: {
                        m4 = (m)this.L$1;
                        y3 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_37;
                    }
                    case 2: {
                        Object object2 = this.L$2;
                        m m2 = (m)this.L$1;
                        y2 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        object3 = object2;
                        m3 = m2;
                        goto label_50;
                    }
                    case 3: {
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_58;
                    }
                    case 4: {
                        m1 = (m)this.L$1;
                        y0 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_71;
                    }
                    case 5: {
                        m0 = (m)this.L$1;
                        y0 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_79;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    this.L$0 = y3;
                    this.L$1 = m5;
                    this.label = 4;
                    m1 = (g)m5;
                    object0 = ((g)m1).hasNext(this);
                    if(object0 == object1) {
                        return object1;
                    }
                    y0 = y3;
                label_71:
                    if(!((Boolean)object0).booleanValue()) {
                        break;
                    }
                    m0 = (g)m1;
                    Object object6 = ((g)m0).next();
                    this.L$0 = y0;
                    this.L$1 = m0;
                    this.label = 5;
                    if(y0.send(object6, this) == object1) {
                        return object1;
                    }
                label_79:
                    m5 = m0;
                    y3 = y0;
                }
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$dropWhile$10, 6, null);
    }

    public static A dropWhile$default(A a0, kotlin.coroutines.m m0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.dropWhile(a0, m0, p0);
    }

    @f
    public static final Object elementAt(A a0, int v, d d0) {
        Object object3;
        g g0;
        Object object2;
        A a1;
        m m1;
        int v3;
        int v2;
        m m0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.elementAt.1 channelsKt__DeprecatedKt$elementAt$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.elementAt.1) {
            channelsKt__DeprecatedKt$elementAt$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.elementAt.1)d0;
            int v1 = channelsKt__DeprecatedKt$elementAt$10.label;
            if((v1 & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$elementAt$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return t.elementAt(null, 0, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$elementAt$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$elementAt$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return t.elementAt(null, 0, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$elementAt$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__DeprecatedKt$elementAt$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    if(v < 0) {
                        throw new IndexOutOfBoundsException("ReceiveChannel doesn\'t contain element at index " + v + '.');
                    }
                    m0 = a0.iterator();
                    v2 = 0;
                    goto label_33;
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
            }
            case 1: {
                v3 = channelsKt__DeprecatedKt$elementAt$10.I$1;
                v = channelsKt__DeprecatedKt$elementAt$10.I$0;
                m1 = (m)channelsKt__DeprecatedKt$elementAt$10.L$1;
                a1 = (A)channelsKt__DeprecatedKt$elementAt$10.L$0;
                r.throwOnFailure(object0);
                while(true) {
                label_24:
                    if(!((Boolean)object0).booleanValue()) {
                        throw new IndexOutOfBoundsException("ReceiveChannel doesn\'t contain element at index " + v + '.');
                    }
                    m0 = (g)m1;
                    object2 = ((g)m0).next();
                    if(v == v3) {
                        break alab1;
                    }
                    goto label_31;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        t.cancelConsumed(a1, null);
        return object2;
    label_31:
        a0 = a1;
        v2 = v3 + 1;
        try {
        label_33:
            channelsKt__DeprecatedKt$elementAt$10.L$0 = a0;
            channelsKt__DeprecatedKt$elementAt$10.L$1 = m0;
            channelsKt__DeprecatedKt$elementAt$10.I$0 = v;
            channelsKt__DeprecatedKt$elementAt$10.I$1 = v2;
            channelsKt__DeprecatedKt$elementAt$10.label = 1;
            g0 = (g)m0;
            object3 = g0.hasNext(channelsKt__DeprecatedKt$elementAt$10);
        }
        catch(Throwable throwable0) {
            a1 = a0;
            throwable1 = throwable0;
            throw throwable1;
        }
        if(object3 == object1) {
            return object1;
        }
        try {
            a1 = a0;
            v3 = v2;
            m1 = g0;
            object0 = object3;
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
    }

    @f
    public static final Object elementAtOrNull(A a0, int v, d d0) {
        Object object2;
        m m2;
        A a1;
        int v2;
        m m0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.elementAtOrNull.1 channelsKt__DeprecatedKt$elementAtOrNull$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.elementAtOrNull.1) {
            channelsKt__DeprecatedKt$elementAtOrNull$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.elementAtOrNull.1)d0;
            int v1 = channelsKt__DeprecatedKt$elementAtOrNull$10.label;
            if((v1 & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$elementAtOrNull$10 = new ContinuationImpl(d0) {
                    int I$0;
                    int I$1;
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return t.elementAtOrNull(null, 0, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$elementAtOrNull$10.label = v1 ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$elementAtOrNull$10 = new ContinuationImpl(d0) {
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return t.elementAtOrNull(null, 0, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$elementAtOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelsKt__DeprecatedKt$elementAtOrNull$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(v < 0) {
                    t.cancelConsumed(a0, null);
                    return null;
                }
                try {
                    m0 = a0.iterator();
                    v2 = 0;
                    goto label_38;
                }
                catch(Throwable throwable0) {
                    goto label_50;
                }
            }
            case 1: {
                int v3 = channelsKt__DeprecatedKt$elementAtOrNull$10.I$1;
                v = channelsKt__DeprecatedKt$elementAtOrNull$10.I$0;
                m m1 = (m)channelsKt__DeprecatedKt$elementAtOrNull$10.L$1;
                a1 = (A)channelsKt__DeprecatedKt$elementAtOrNull$10.L$0;
                r.throwOnFailure(object0);
                v2 = v3;
                a0 = a1;
                m2 = m1;
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            while(true) {
            label_31:
                if(!((Boolean)object0).booleanValue()) {
                    goto label_56;
                }
                m0 = (g)m2;
                object2 = ((g)m0).next();
                if(v == v2) {
                    break;
                }
                goto label_37;
            }
        }
        catch(Throwable throwable0) {
            goto label_50;
        }
        t.cancelConsumed(a0, null);
        return object2;
    label_37:
        ++v2;
        try {
        label_38:
            channelsKt__DeprecatedKt$elementAtOrNull$10.L$0 = a0;
            channelsKt__DeprecatedKt$elementAtOrNull$10.L$1 = m0;
            channelsKt__DeprecatedKt$elementAtOrNull$10.I$0 = v;
            channelsKt__DeprecatedKt$elementAtOrNull$10.I$1 = v2;
            channelsKt__DeprecatedKt$elementAtOrNull$10.label = 1;
            Object object3 = ((g)m0).hasNext(channelsKt__DeprecatedKt$elementAtOrNull$10);
            if(object3 == object1) {
                return object1;
            }
            m2 = (g)m0;
            object0 = object3;
            goto label_31;
        }
        catch(Throwable throwable0) {
        label_50:
            a1 = a0;
            throwable1 = throwable0;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
    label_56:
        t.cancelConsumed(a0, null);
        return null;
    }

    public static final A filter(A a0, kotlin.coroutines.m m0, p p0) {
        l l0 = t.consumes(a0);
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filter.1 channelsKt__DeprecatedKt$filter$10 = new p(a0, p0, null) {
            final p $predicate;
            final A $this_filter;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$this_filter = a0;
                this.$predicate = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filter.1(this.$this_filter, this.$predicate, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filter.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object3;
                y y2;
                m m1;
                y y1;
                m m0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = (y)this.L$0;
                        m0 = this.$this_filter.iterator();
                        y1 = y0;
                        break;
                    }
                    case 1: {
                        m1 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_30;
                    }
                    case 2: {
                        Object object2 = this.L$2;
                        m m2 = (m)this.L$1;
                        y2 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        object3 = object2;
                        m0 = m2;
                        goto label_43;
                    }
                    case 3: {
                        m0 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    this.L$0 = y1;
                    this.L$1 = m0;
                    this.L$2 = null;
                    this.label = 1;
                    m1 = (g)m0;
                    object0 = ((g)m1).hasNext(this);
                    if(object0 == object1) {
                        return object1;
                    }
                label_30:
                    if(!((Boolean)object0).booleanValue()) {
                        break;
                    }
                    m0 = (g)m1;
                    Object object4 = ((g)m0).next();
                    this.L$0 = y1;
                    this.L$1 = m0;
                    this.L$2 = object4;
                    this.label = 2;
                    Object object5 = this.$predicate.invoke(object4, this);
                    if(object5 == object1) {
                        return object1;
                    }
                    object3 = object4;
                    object0 = object5;
                    y2 = y1;
                label_43:
                    if(((Boolean)object0).booleanValue()) {
                        this.L$0 = y2;
                        this.L$1 = m0;
                        this.L$2 = null;
                        this.label = 3;
                        if(y2.send(object3, this) == object1) {
                            return object1;
                        }
                    }
                    y1 = y2;
                }
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$filter$10, 6, null);
    }

    public static A filter$default(A a0, kotlin.coroutines.m m0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.filter(a0, m0, p0);
    }

    @f
    public static final A filterIndexed(A a0, kotlin.coroutines.m m0, q q0) {
        l l0 = t.consumes(a0);
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterIndexed.1 channelsKt__DeprecatedKt$filterIndexed$10 = new p(a0, q0, null) {
            final q $predicate;
            final A $this_filterIndexed;
            int I$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$this_filterIndexed = a0;
                this.$predicate = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterIndexed.1(this.$this_filterIndexed, this.$predicate, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterIndexed.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object3;
                y y2;
                m m1;
                int v1;
                y y1;
                int v;
                m m0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = (y)this.L$0;
                        m0 = this.$this_filterIndexed.iterator();
                        v = 0;
                        y1 = y0;
                        break;
                    }
                    case 1: {
                        v1 = this.I$0;
                        m1 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_40;
                    }
                    case 2: {
                        int v2 = this.I$0;
                        Object object2 = this.L$2;
                        m m2 = (m)this.L$1;
                        y2 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        v = v2;
                        m0 = m2;
                        object3 = object2;
                        goto label_55;
                    }
                    case 3: {
                        int v3 = this.I$0;
                        m m3 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        v = v3;
                        m0 = m3;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    this.L$0 = y1;
                    this.L$1 = m0;
                    this.L$2 = null;
                    this.I$0 = v;
                    this.label = 1;
                    Object object4 = ((g)m0).hasNext(this);
                    if(object4 == object1) {
                        return object1;
                    }
                    m1 = (g)m0;
                    object0 = object4;
                    v1 = v;
                label_40:
                    if(!((Boolean)object0).booleanValue()) {
                        break;
                    }
                    Object object5 = ((g)m1).next();
                    this.L$0 = y1;
                    this.L$1 = (g)m1;
                    this.L$2 = object5;
                    this.I$0 = v1 + 1;
                    this.label = 2;
                    Object object6 = this.$predicate.invoke(O7.a.boxInt(v1), object5, this);
                    if(object6 == object1) {
                        return object1;
                    }
                    y2 = y1;
                    object3 = object5;
                    object0 = object6;
                    m0 = (g)m1;
                    v = v1 + 1;
                label_55:
                    if(((Boolean)object0).booleanValue()) {
                        this.L$0 = y2;
                        this.L$1 = m0;
                        this.L$2 = null;
                        this.I$0 = v;
                        this.label = 3;
                        if(y2.send(object3, this) == object1) {
                            return object1;
                        }
                    }
                    y1 = y2;
                }
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$filterIndexed$10, 6, null);
    }

    public static A filterIndexed$default(A a0, kotlin.coroutines.m m0, q q0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.filterIndexed(a0, m0, q0);
    }

    @f
    public static final A filterNot(A a0, kotlin.coroutines.m m0, p p0) {
        return t.filter(a0, m0, new p(p0, null) {
            final p $predicate;
            Object L$0;
            int label;

            {
                this.$predicate = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNot.1(this.$predicate, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((d)object1));
            }

            public final Object invoke(Object object0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNot.1)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        object0 = this.$predicate.invoke(this.L$0, this);
                        return object0 == object1 ? object1 : O7.a.boxBoolean(!((Boolean)object0).booleanValue());
                    }
                    case 1: {
                        r.throwOnFailure(object0);
                        return O7.a.boxBoolean(!((Boolean)object0).booleanValue());
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        });
    }

    public static A filterNot$default(A a0, kotlin.coroutines.m m0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.filterNot(a0, m0, p0);
    }

    public static final A filterNotNull(A a0) {
        A a1 = t.filter$default(a0, null, new p(null) {
            Object L$0;
            int label;

            {
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNull.1(d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((d)object1));
            }

            public final Object invoke(Object object0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNull.1)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                return this.L$0 == null ? O7.a.boxBoolean(false) : O7.a.boxBoolean(true);
            }
        }, 1, null);
        kotlin.jvm.internal.A.checkNotNull(a1, "null cannot be cast to non-null type kotlinx.coroutines.channels.ReceiveChannel<E of kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNull>");
        return a1;
    }

    @f
    public static final Object filterNotNullTo(A a0, Collection collection0, d d0) {
        Object object3;
        g g0;
        Collection collection1;
        A a1;
        m m1;
        m m0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNullTo.1 channelsKt__DeprecatedKt$filterNotNullTo$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNullTo.1) {
            channelsKt__DeprecatedKt$filterNotNullTo$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNullTo.1)d0;
            int v = channelsKt__DeprecatedKt$filterNotNullTo$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$filterNotNullTo$10 = new ContinuationImpl(d0) {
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
                        return t.filterNotNullTo(null, null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$filterNotNullTo$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$filterNotNullTo$10 = new ContinuationImpl(d0) {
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
                    return t.filterNotNullTo(null, null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$filterNotNullTo$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__DeprecatedKt$filterNotNullTo$10.label) {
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
                m1 = (m)channelsKt__DeprecatedKt$filterNotNullTo$10.L$2;
                a1 = (A)channelsKt__DeprecatedKt$filterNotNullTo$10.L$1;
                collection1 = (Collection)channelsKt__DeprecatedKt$filterNotNullTo$10.L$0;
                r.throwOnFailure(object0);
                while(true) {
                label_20:
                    if(!((Boolean)object0).booleanValue()) {
                        t.cancelConsumed(a1, null);
                        return collection1;
                    }
                    m0 = (g)m1;
                    Object object2 = ((g)m0).next();
                    if(object2 != null) {
                        collection1.add(object2);
                    }
                    a0 = a1;
                    collection0 = collection1;
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            channelsKt__DeprecatedKt$filterNotNullTo$10.L$0 = collection0;
            channelsKt__DeprecatedKt$filterNotNullTo$10.L$1 = a0;
            channelsKt__DeprecatedKt$filterNotNullTo$10.L$2 = m0;
            channelsKt__DeprecatedKt$filterNotNullTo$10.label = 1;
            g0 = (g)m0;
            object3 = g0.hasNext(channelsKt__DeprecatedKt$filterNotNullTo$10);
        }
        catch(Throwable throwable0) {
            a1 = a0;
            throwable1 = throwable0;
            throw throwable1;
        }
        if(object3 == object1) {
            return object1;
        }
        try {
            a1 = a0;
            m1 = g0;
            object0 = object3;
            collection1 = collection0;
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
        return collection1;
    }

    @f
    public static final Object filterNotNullTo(A a0, C c0, d d0) {
        Object object2;
        g g0;
        m m2;
        C c1;
        A a1;
        m m1;
        m m0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNullTo.3 channelsKt__DeprecatedKt$filterNotNullTo$30;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNullTo.3) {
            channelsKt__DeprecatedKt$filterNotNullTo$30 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.filterNotNullTo.3)d0;
            int v = channelsKt__DeprecatedKt$filterNotNullTo$30.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$filterNotNullTo$30 = new ContinuationImpl(d0) {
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
                        return t.filterNotNullTo(null, null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$filterNotNullTo$30.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$filterNotNullTo$30 = new ContinuationImpl(d0) {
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
                    return t.filterNotNullTo(null, null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$filterNotNullTo$30.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelsKt__DeprecatedKt$filterNotNullTo$30.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m0 = a0.iterator();
                    goto label_28;
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    break alab1;
                }
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$filterNotNullTo$30.L$2;
                a1 = (A)channelsKt__DeprecatedKt$filterNotNullTo$30.L$1;
                c1 = (C)channelsKt__DeprecatedKt$filterNotNullTo$30.L$0;
                r.throwOnFailure(object0);
                goto label_45;
            }
            case 2: {
                m2 = (m)channelsKt__DeprecatedKt$filterNotNullTo$30.L$2;
                a1 = (A)channelsKt__DeprecatedKt$filterNotNullTo$30.L$1;
                c1 = (C)channelsKt__DeprecatedKt$filterNotNullTo$30.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
    alab1:
        while(true) {
            while(true) {
                m0 = m2;
                a0 = a1;
                c0 = c1;
                try {
                label_28:
                    channelsKt__DeprecatedKt$filterNotNullTo$30.L$0 = c0;
                    channelsKt__DeprecatedKt$filterNotNullTo$30.L$1 = a0;
                    channelsKt__DeprecatedKt$filterNotNullTo$30.L$2 = m0;
                    channelsKt__DeprecatedKt$filterNotNullTo$30.label = 1;
                    g0 = (g)m0;
                    object2 = g0.hasNext(channelsKt__DeprecatedKt$filterNotNullTo$30);
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    break alab1;
                }
                if(object2 == object1) {
                    return object1;
                }
                a1 = a0;
                m1 = g0;
                object0 = object2;
                c1 = c0;
                try {
                label_45:
                    if(!((Boolean)object0).booleanValue()) {
                        goto label_61;
                    }
                    m2 = (g)m1;
                    Object object3 = ((g)m2).next();
                    if(object3 == null) {
                        break;
                    }
                    channelsKt__DeprecatedKt$filterNotNullTo$30.L$0 = c1;
                    channelsKt__DeprecatedKt$filterNotNullTo$30.L$1 = a1;
                    channelsKt__DeprecatedKt$filterNotNullTo$30.L$2 = m2;
                    channelsKt__DeprecatedKt$filterNotNullTo$30.label = 2;
                    if(c1.send(object3, channelsKt__DeprecatedKt$filterNotNullTo$30) != object1) {
                        break;
                    }
                    return object1;
                }
                catch(Throwable throwable1) {
                    break alab1;
                }
            }
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
    label_61:
        t.cancelConsumed(a1, null);
        return c1;
    }

    @f
    public static final Object first(A a0, d d0) {
        Object object3;
        m m1;
        Throwable throwable1;
        A a1;
        Object object2;
        g g0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.first.1 channelsKt__DeprecatedKt$first$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.first.1) {
            channelsKt__DeprecatedKt$first$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.first.1)d0;
            int v = channelsKt__DeprecatedKt$first$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$first$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return t.first(null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$first$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$first$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return t.first(null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$first$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelsKt__DeprecatedKt$first$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m m0 = a0.iterator();
                    channelsKt__DeprecatedKt$first$10.L$0 = a0;
                    channelsKt__DeprecatedKt$first$10.L$1 = m0;
                    channelsKt__DeprecatedKt$first$10.label = 1;
                    g0 = (g)m0;
                    object2 = g0.hasNext(channelsKt__DeprecatedKt$first$10);
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    break;
                }
                if(object2 == object1) {
                    return object1;
                }
                a1 = a0;
                m1 = g0;
                object0 = object2;
                goto label_34;
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$first$10.L$1;
                a1 = (A)channelsKt__DeprecatedKt$first$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_34:
                    if(!((Boolean)object0).booleanValue()) {
                        throw new NoSuchElementException("ReceiveChannel is empty.");
                    }
                    object3 = ((g)m1).next();
                    goto label_43;
                }
                catch(Throwable throwable1) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
    label_43:
        t.cancelConsumed(a1, null);
        return object3;
    }

    @f
    public static final Object firstOrNull(A a0, d d0) {
        Object object3;
        m m1;
        Throwable throwable1;
        A a1;
        Object object2;
        g g0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.firstOrNull.1 channelsKt__DeprecatedKt$firstOrNull$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.firstOrNull.1) {
            channelsKt__DeprecatedKt$firstOrNull$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.firstOrNull.1)d0;
            int v = channelsKt__DeprecatedKt$firstOrNull$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$firstOrNull$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return t.firstOrNull(null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$firstOrNull$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$firstOrNull$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return t.firstOrNull(null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$firstOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelsKt__DeprecatedKt$firstOrNull$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m m0 = a0.iterator();
                    channelsKt__DeprecatedKt$firstOrNull$10.L$0 = a0;
                    channelsKt__DeprecatedKt$firstOrNull$10.L$1 = m0;
                    channelsKt__DeprecatedKt$firstOrNull$10.label = 1;
                    g0 = (g)m0;
                    object2 = g0.hasNext(channelsKt__DeprecatedKt$firstOrNull$10);
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    break;
                }
                if(object2 == object1) {
                    return object1;
                }
                a1 = a0;
                m1 = g0;
                object0 = object2;
                goto label_34;
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$firstOrNull$10.L$1;
                a1 = (A)channelsKt__DeprecatedKt$firstOrNull$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_34:
                    if(((Boolean)object0).booleanValue()) {
                        object3 = ((g)m1).next();
                        goto label_42;
                    }
                    goto label_44;
                }
                catch(Throwable throwable1) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
    label_42:
        t.cancelConsumed(a1, null);
        return object3;
    label_44:
        t.cancelConsumed(a1, null);
        return null;
    }

    @f
    public static final A flatMap(A a0, kotlin.coroutines.m m0, p p0) {
        l l0 = t.consumes(a0);
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.flatMap.1 channelsKt__DeprecatedKt$flatMap$10 = new p(a0, p0, null) {
            final A $this_flatMap;
            final p $transform;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$this_flatMap = a0;
                this.$transform = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.flatMap.1(this.$this_flatMap, this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.flatMap.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                m m1;
                y y1;
                m m0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = (y)this.L$0;
                        m0 = this.$this_flatMap.iterator();
                        y1 = y0;
                        break;
                    }
                    case 1: {
                        m1 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_26;
                    }
                    case 2: {
                        m0 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_35;
                    }
                    case 3: {
                        m0 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    this.L$0 = y1;
                    this.L$1 = m0;
                    this.label = 1;
                    m1 = (g)m0;
                    object0 = ((g)m1).hasNext(this);
                    if(object0 == object1) {
                        return object1;
                    }
                label_26:
                    if(!((Boolean)object0).booleanValue()) {
                        break;
                    }
                    m0 = (g)m1;
                    Object object2 = ((g)m0).next();
                    this.L$0 = y1;
                    this.L$1 = m0;
                    this.label = 2;
                    object0 = this.$transform.invoke(object2, this);
                    if(object0 == object1) {
                        return object1;
                    }
                label_35:
                    this.L$0 = y1;
                    this.L$1 = m0;
                    this.label = 3;
                    if(t.toChannel(((A)object0), y1, this) != object1) {
                        continue;
                    }
                    return object1;
                }
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$flatMap$10, 6, null);
    }

    public static A flatMap$default(A a0, kotlin.coroutines.m m0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.flatMap(a0, m0, p0);
    }

    @f
    public static final Object indexOf(A a0, Object object0, d d0) {
        Object object5;
        g g0;
        Object object4;
        Object object3;
        Ref.IntRef ref$IntRef1;
        A a1;
        m m1;
        m m0;
        Ref.IntRef ref$IntRef0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.indexOf.1 channelsKt__DeprecatedKt$indexOf$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.indexOf.1) {
            channelsKt__DeprecatedKt$indexOf$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.indexOf.1)d0;
            int v = channelsKt__DeprecatedKt$indexOf$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$indexOf$10 = new ContinuationImpl(d0) {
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
                        return t.indexOf(null, null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$indexOf$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$indexOf$10 = new ContinuationImpl(d0) {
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
                    return t.indexOf(null, null, this);
                }
            };
        }
        Object object1 = channelsKt__DeprecatedKt$indexOf$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__DeprecatedKt$indexOf$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                ref$IntRef0 = new Ref.IntRef();
                try {
                    m0 = a0.iterator();
                    goto label_32;
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$indexOf$10.L$3;
                a1 = (A)channelsKt__DeprecatedKt$indexOf$10.L$2;
                ref$IntRef1 = (Ref.IntRef)channelsKt__DeprecatedKt$indexOf$10.L$1;
                object3 = channelsKt__DeprecatedKt$indexOf$10.L$0;
                r.throwOnFailure(object1);
                while(true) {
                label_22:
                    if(!((Boolean)object1).booleanValue()) {
                        t.cancelConsumed(a1, null);
                        return O7.a.boxInt(-1);
                    }
                    if(kotlin.jvm.internal.A.areEqual(object3, ((g)m1).next())) {
                        object4 = O7.a.boxInt(ref$IntRef1.element);
                        break alab1;
                    }
                    goto label_27;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        t.cancelConsumed(a1, null);
        return object4;
    label_27:
        ++ref$IntRef1.element;
        ref$IntRef0 = ref$IntRef1;
        m0 = (g)m1;
        a0 = a1;
        object0 = object3;
        try {
        label_32:
            channelsKt__DeprecatedKt$indexOf$10.L$0 = object0;
            channelsKt__DeprecatedKt$indexOf$10.L$1 = ref$IntRef0;
            channelsKt__DeprecatedKt$indexOf$10.L$2 = a0;
            channelsKt__DeprecatedKt$indexOf$10.L$3 = m0;
            channelsKt__DeprecatedKt$indexOf$10.label = 1;
            g0 = (g)m0;
            object5 = g0.hasNext(channelsKt__DeprecatedKt$indexOf$10);
        }
        catch(Throwable throwable0) {
            a1 = a0;
            throwable1 = throwable0;
            throw throwable1;
        }
        if(object5 == object2) {
            return object2;
        }
        try {
            a1 = a0;
            m1 = g0;
            ref$IntRef1 = ref$IntRef0;
            object1 = object5;
            object3 = object0;
            goto label_22;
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
        return O7.a.boxInt(-1);
    }

    @f
    public static final Object last(A a0, d d0) {
        Object object5;
        A a2;
        Object object4;
        m m2;
        Object object3;
        m m1;
        A a1;
        Object object2;
        g g0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.last.1 channelsKt__DeprecatedKt$last$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.last.1) {
            channelsKt__DeprecatedKt$last$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.last.1)d0;
            int v = channelsKt__DeprecatedKt$last$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$last$10 = new ContinuationImpl(d0) {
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
                        return t.last(null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$last$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$last$10 = new ContinuationImpl(d0) {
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
                    return t.last(null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$last$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__DeprecatedKt$last$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m m0 = a0.iterator();
                    channelsKt__DeprecatedKt$last$10.L$0 = a0;
                    channelsKt__DeprecatedKt$last$10.L$1 = m0;
                    channelsKt__DeprecatedKt$last$10.label = 1;
                    g0 = (g)m0;
                    object2 = g0.hasNext(channelsKt__DeprecatedKt$last$10);
                    if(object2 == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
                a1 = a0;
                m1 = g0;
                object0 = object2;
                goto label_29;
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$last$10.L$1;
                a1 = (A)channelsKt__DeprecatedKt$last$10.L$0;
                r.throwOnFailure(object0);
            label_29:
                if(!((Boolean)object0).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                object3 = ((g)m1).next();
                m2 = (g)m1;
                a0 = a1;
                break;
            }
            case 2: {
                object4 = channelsKt__DeprecatedKt$last$10.L$2;
                m2 = (m)channelsKt__DeprecatedKt$last$10.L$1;
                a2 = (A)channelsKt__DeprecatedKt$last$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    while(true) {
                    label_41:
                        if(!((Boolean)object0).booleanValue()) {
                            goto label_67;
                        }
                        m2 = (g)m2;
                        object3 = ((g)m2).next();
                        a0 = a2;
                        break alab1;
                    }
                }
                catch(Throwable throwable1) {
                    goto label_62;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            channelsKt__DeprecatedKt$last$10.L$0 = a0;
            channelsKt__DeprecatedKt$last$10.L$1 = m2;
            channelsKt__DeprecatedKt$last$10.L$2 = object3;
            channelsKt__DeprecatedKt$last$10.label = 2;
            object5 = ((g)m2).hasNext(channelsKt__DeprecatedKt$last$10);
        }
        catch(Throwable throwable0) {
            a1 = a0;
            throwable1 = throwable0;
            throw throwable1;
        }
        if(object5 == object1) {
            return object1;
        }
        try {
            a2 = a0;
            object4 = object3;
            object0 = object5;
            goto label_41;
        }
        catch(Throwable throwable1) {
        label_62:
            a1 = a2;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
    label_67:
        t.cancelConsumed(a2, null);
        return object4;
    }

    @f
    public static final Object lastIndexOf(A a0, Object object0, d d0) {
        Object object4;
        g g0;
        Object object3;
        Ref.IntRef ref$IntRef2;
        A a1;
        m m1;
        m m0;
        Ref.IntRef ref$IntRef1;
        Ref.IntRef ref$IntRef0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.lastIndexOf.1 channelsKt__DeprecatedKt$lastIndexOf$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.lastIndexOf.1) {
            channelsKt__DeprecatedKt$lastIndexOf$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.lastIndexOf.1)d0;
            int v = channelsKt__DeprecatedKt$lastIndexOf$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$lastIndexOf$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return t.lastIndexOf(null, null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$lastIndexOf$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$lastIndexOf$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return t.lastIndexOf(null, null, this);
                }
            };
        }
        Object object1 = channelsKt__DeprecatedKt$lastIndexOf$10.result;
        Object object2 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__DeprecatedKt$lastIndexOf$10.label) {
            case 0: {
                r.throwOnFailure(object1);
                ref$IntRef0 = new Ref.IntRef();
                ref$IntRef0.element = -1;
                ref$IntRef1 = new Ref.IntRef();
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
                m1 = (m)channelsKt__DeprecatedKt$lastIndexOf$10.L$4;
                a1 = (A)channelsKt__DeprecatedKt$lastIndexOf$10.L$3;
                ref$IntRef1 = (Ref.IntRef)channelsKt__DeprecatedKt$lastIndexOf$10.L$2;
                ref$IntRef2 = (Ref.IntRef)channelsKt__DeprecatedKt$lastIndexOf$10.L$1;
                object3 = channelsKt__DeprecatedKt$lastIndexOf$10.L$0;
                r.throwOnFailure(object1);
                while(true) {
                label_25:
                    if(!((Boolean)object1).booleanValue()) {
                        t.cancelConsumed(a1, null);
                        return O7.a.boxInt(ref$IntRef2.element);
                    }
                    if(kotlin.jvm.internal.A.areEqual(object3, ((g)m1).next())) {
                        ref$IntRef2.element = ref$IntRef1.element;
                    }
                    ++ref$IntRef1.element;
                    ref$IntRef0 = ref$IntRef2;
                    m0 = (g)m1;
                    a0 = a1;
                    object0 = object3;
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            channelsKt__DeprecatedKt$lastIndexOf$10.L$0 = object0;
            channelsKt__DeprecatedKt$lastIndexOf$10.L$1 = ref$IntRef0;
            channelsKt__DeprecatedKt$lastIndexOf$10.L$2 = ref$IntRef1;
            channelsKt__DeprecatedKt$lastIndexOf$10.L$3 = a0;
            channelsKt__DeprecatedKt$lastIndexOf$10.L$4 = m0;
            channelsKt__DeprecatedKt$lastIndexOf$10.label = 1;
            g0 = (g)m0;
            object4 = g0.hasNext(channelsKt__DeprecatedKt$lastIndexOf$10);
        }
        catch(Throwable throwable0) {
            a1 = a0;
            throwable1 = throwable0;
            throw throwable1;
        }
        if(object4 == object2) {
            return object2;
        }
        try {
            a1 = a0;
            m1 = g0;
            ref$IntRef2 = ref$IntRef0;
            object1 = object4;
            object3 = object0;
            goto label_25;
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
        return O7.a.boxInt(ref$IntRef2.element);
    }

    @f
    public static final Object lastOrNull(A a0, d d0) {
        Object object5;
        A a2;
        Object object4;
        m m2;
        Object object3;
        m m1;
        A a1;
        Object object2;
        g g0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.lastOrNull.1 channelsKt__DeprecatedKt$lastOrNull$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.lastOrNull.1) {
            channelsKt__DeprecatedKt$lastOrNull$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.lastOrNull.1)d0;
            int v = channelsKt__DeprecatedKt$lastOrNull$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$lastOrNull$10 = new ContinuationImpl(d0) {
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
                        return t.lastOrNull(null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$lastOrNull$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$lastOrNull$10 = new ContinuationImpl(d0) {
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
                    return t.lastOrNull(null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$lastOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__DeprecatedKt$lastOrNull$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m m0 = a0.iterator();
                    channelsKt__DeprecatedKt$lastOrNull$10.L$0 = a0;
                    channelsKt__DeprecatedKt$lastOrNull$10.L$1 = m0;
                    channelsKt__DeprecatedKt$lastOrNull$10.label = 1;
                    g0 = (g)m0;
                    object2 = g0.hasNext(channelsKt__DeprecatedKt$lastOrNull$10);
                    if(object2 == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
                a1 = a0;
                m1 = g0;
                object0 = object2;
                goto label_29;
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$lastOrNull$10.L$1;
                a1 = (A)channelsKt__DeprecatedKt$lastOrNull$10.L$0;
                r.throwOnFailure(object0);
            label_29:
                if(((Boolean)object0).booleanValue()) {
                    object3 = ((g)m1).next();
                    m2 = (g)m1;
                    a0 = a1;
                    break;
                }
                t.cancelConsumed(a1, null);
                return null;
            }
            case 2: {
                object4 = channelsKt__DeprecatedKt$lastOrNull$10.L$2;
                m2 = (m)channelsKt__DeprecatedKt$lastOrNull$10.L$1;
                a2 = (A)channelsKt__DeprecatedKt$lastOrNull$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    while(true) {
                    label_42:
                        if(!((Boolean)object0).booleanValue()) {
                            goto label_68;
                        }
                        m2 = (g)m2;
                        object3 = ((g)m2).next();
                        a0 = a2;
                        break alab1;
                    }
                }
                catch(Throwable throwable1) {
                    goto label_63;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            channelsKt__DeprecatedKt$lastOrNull$10.L$0 = a0;
            channelsKt__DeprecatedKt$lastOrNull$10.L$1 = m2;
            channelsKt__DeprecatedKt$lastOrNull$10.L$2 = object3;
            channelsKt__DeprecatedKt$lastOrNull$10.label = 2;
            object5 = ((g)m2).hasNext(channelsKt__DeprecatedKt$lastOrNull$10);
        }
        catch(Throwable throwable0) {
            a1 = a0;
            throwable1 = throwable0;
            throw throwable1;
        }
        if(object5 == object1) {
            return object1;
        }
        try {
            a2 = a0;
            object4 = object3;
            object0 = object5;
            goto label_42;
        }
        catch(Throwable throwable1) {
        label_63:
            a1 = a2;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
    label_68:
        t.cancelConsumed(a2, null);
        return object4;
    }

    public static final A map(A a0, kotlin.coroutines.m m0, p p0) {
        l l0 = t.consumes(a0);
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.map.1 channelsKt__DeprecatedKt$map$10 = new p(a0, p0, null) {
            final A $this_map;
            final p $transform;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;

            {
                this.$this_map = a0;
                this.$transform = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.map.1(this.$this_map, this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.map.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                g g0;
                y y3;
                p p2;
                A a1;
                m m2;
                y y2;
                y y1;
                p p1;
                m m1;
                m m0;
                p p0;
                A a0;
                y y0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
            alab1:
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y0 = (y)this.L$0;
                        a0 = this.$this_map;
                        p0 = this.$transform;
                        m0 = a0.iterator();
                        goto label_30;
                    }
                    case 1: {
                        m1 = (m)this.L$3;
                        a0 = (A)this.L$2;
                        p1 = (p)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_42;
                    }
                    case 2: {
                        y2 = (y)this.L$4;
                        m2 = (m)this.L$3;
                        a1 = (A)this.L$2;
                        p2 = (p)this.L$1;
                        y3 = (y)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            goto label_59;
                        }
                        catch(Throwable throwable0) {
                            a0 = a1;
                            throw throwable0;
                        }
                    }
                    case 3: {
                        m m3 = (m)this.L$3;
                        a0 = (A)this.L$2;
                        p p3 = (p)this.L$1;
                        y y4 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        y0 = y4;
                        m0 = m3;
                        p0 = p3;
                        while(true) {
                        label_30:
                            this.L$0 = y0;
                            this.L$1 = p0;
                            this.L$2 = a0;
                            this.L$3 = m0;
                            this.label = 1;
                            Object object2 = ((g)m0).hasNext(this);
                            if(object2 == object1) {
                                return object1;
                            }
                            y1 = y0;
                            object0 = object2;
                            p1 = p0;
                            m1 = (g)m0;
                        label_42:
                            if(!((Boolean)object0).booleanValue()) {
                                t.cancelConsumed(a0, null);
                                return L.INSTANCE;
                            }
                            g0 = (g)m1;
                            Object object3 = g0.next();
                            this.L$0 = y1;
                            this.L$1 = p1;
                            this.L$2 = a0;
                            this.L$3 = g0;
                            this.L$4 = y1;
                            this.label = 2;
                            object0 = p1.invoke(object3, this);
                            if(object0 == object1) {
                                break alab1;
                            }
                            goto label_54;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                return object1;
            label_54:
                y3 = y1;
                p2 = p1;
                a1 = a0;
                m2 = g0;
                y2 = y3;
                try {
                label_59:
                    this.L$0 = y3;
                    this.L$1 = p2;
                    this.L$2 = a1;
                    this.L$3 = m2;
                    this.L$4 = null;
                    this.label = 3;
                    if(y2.send(object0, this) == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    a0 = a1;
                    throw throwable0;
                }
                try {
                    p0 = p2;
                    y0 = y3;
                    m0 = m2;
                    a0 = a1;
                    goto label_30;
                }
                catch(Throwable throwable0) {
                }
                try {
                    throw throwable0;
                }
                catch(Throwable throwable1) {
                    t.cancelConsumed(a0, throwable0);
                    throw throwable1;
                }
                t.cancelConsumed(a0, null);
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$map$10, 6, null);
    }

    public static A map$default(A a0, kotlin.coroutines.m m0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.map(a0, m0, p0);
    }

    public static final A mapIndexed(A a0, kotlin.coroutines.m m0, q q0) {
        l l0 = t.consumes(a0);
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.mapIndexed.1 channelsKt__DeprecatedKt$mapIndexed$10 = new p(a0, q0, null) {
            final A $this_mapIndexed;
            final q $transform;
            int I$0;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$this_mapIndexed = a0;
                this.$transform = q0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.mapIndexed.1(this.$this_mapIndexed, this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.mapIndexed.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y3;
                m m2;
                y y2;
                int v2;
                y y1;
                m m1;
                int v1;
                int v;
                m m0;
                y y0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y0 = (y)this.L$0;
                        m0 = this.$this_mapIndexed.iterator();
                        v = 0;
                        break;
                    }
                    case 1: {
                        v1 = this.I$0;
                        m1 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_37;
                    }
                    case 2: {
                        v2 = this.I$0;
                        y2 = (y)this.L$2;
                        m2 = (m)this.L$1;
                        y3 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_51;
                    }
                    case 3: {
                        int v3 = this.I$0;
                        m m3 = (m)this.L$1;
                        y y4 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        y0 = y4;
                        v = v3;
                        m0 = m3;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    this.L$0 = y0;
                    this.L$1 = m0;
                    this.I$0 = v;
                    this.label = 1;
                    Object object2 = ((g)m0).hasNext(this);
                    if(object2 == object1) {
                        return object1;
                    }
                    y1 = y0;
                    object0 = object2;
                    m1 = (g)m0;
                    v1 = v;
                label_37:
                    if(!((Boolean)object0).booleanValue()) {
                        break;
                    }
                    Object object3 = ((g)m1).next();
                    this.L$0 = y1;
                    this.L$1 = (g)m1;
                    this.L$2 = y1;
                    this.I$0 = v1 + 1;
                    this.label = 2;
                    object0 = this.$transform.invoke(O7.a.boxInt(v1), object3, this);
                    if(object0 == object1) {
                        return object1;
                    }
                    y3 = y1;
                    v2 = v1 + 1;
                    m2 = (g)m1;
                    y2 = y3;
                label_51:
                    this.L$0 = y3;
                    this.L$1 = m2;
                    this.L$2 = null;
                    this.I$0 = v2;
                    this.label = 3;
                    if(y2.send(object0, this) == object1) {
                        return object1;
                    }
                    v = v2;
                    m0 = m2;
                    y0 = y3;
                }
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$mapIndexed$10, 6, null);
    }

    public static A mapIndexed$default(A a0, kotlin.coroutines.m m0, q q0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.mapIndexed(a0, m0, q0);
    }

    @f
    public static final A mapIndexedNotNull(A a0, kotlin.coroutines.m m0, q q0) {
        return t.filterNotNull(t.mapIndexed(a0, m0, q0));
    }

    public static A mapIndexedNotNull$default(A a0, kotlin.coroutines.m m0, q q0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.mapIndexedNotNull(a0, m0, q0);
    }

    @f
    public static final A mapNotNull(A a0, kotlin.coroutines.m m0, p p0) {
        return t.filterNotNull(t.map(a0, m0, p0));
    }

    public static A mapNotNull$default(A a0, kotlin.coroutines.m m0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.mapNotNull(a0, m0, p0);
    }

    @f
    public static final Object maxWith(A a0, Comparator comparator0, d d0) {
        Object object5;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.maxWith.1 channelsKt__DeprecatedKt$maxWith$11;
        m m2;
        Comparator comparator2;
        Object object3;
        Comparator comparator1;
        m m1;
        A a1;
        Object object2;
        g g0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.maxWith.1 channelsKt__DeprecatedKt$maxWith$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.maxWith.1) {
            channelsKt__DeprecatedKt$maxWith$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.maxWith.1)d0;
            int v = channelsKt__DeprecatedKt$maxWith$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$maxWith$10 = new ContinuationImpl(d0) {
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
                        return t.maxWith(null, null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$maxWith$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$maxWith$10 = new ContinuationImpl(d0) {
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
                    return t.maxWith(null, null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$maxWith$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelsKt__DeprecatedKt$maxWith$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m m0 = a0.iterator();
                    channelsKt__DeprecatedKt$maxWith$10.L$0 = comparator0;
                    channelsKt__DeprecatedKt$maxWith$10.L$1 = a0;
                    channelsKt__DeprecatedKt$maxWith$10.L$2 = m0;
                    channelsKt__DeprecatedKt$maxWith$10.label = 1;
                    g0 = (g)m0;
                    object2 = g0.hasNext(channelsKt__DeprecatedKt$maxWith$10);
                    if(object2 == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    goto label_73;
                }
                a1 = a0;
                m1 = g0;
                object0 = object2;
                comparator1 = comparator0;
                goto label_32;
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$maxWith$10.L$2;
                a1 = (A)channelsKt__DeprecatedKt$maxWith$10.L$1;
                comparator1 = (Comparator)channelsKt__DeprecatedKt$maxWith$10.L$0;
                r.throwOnFailure(object0);
            label_32:
                if(((Boolean)object0).booleanValue()) {
                    object3 = ((g)m1).next();
                    comparator2 = comparator1;
                    m2 = (g)m1;
                    a0 = a1;
                    goto label_60;
                }
                t.cancelConsumed(a1, null);
                return null;
            }
            case 2: {
                Object object4 = channelsKt__DeprecatedKt$maxWith$10.L$3;
                m2 = (m)channelsKt__DeprecatedKt$maxWith$10.L$2;
                A a2 = (A)channelsKt__DeprecatedKt$maxWith$10.L$1;
                comparator2 = (Comparator)channelsKt__DeprecatedKt$maxWith$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    channelsKt__DeprecatedKt$maxWith$11 = channelsKt__DeprecatedKt$maxWith$10;
                    object5 = object4;
                    a0 = a2;
                    break;
                }
                catch(Throwable throwable1) {
                    a1 = a2;
                    throw throwable1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            while(true) {
                if(!((Boolean)object0).booleanValue()) {
                    goto label_79;
                }
                m2 = (g)m2;
                object3 = ((g)m2).next();
                if(comparator2.compare(object5, object3) >= 0) {
                    object3 = object5;
                }
                channelsKt__DeprecatedKt$maxWith$10 = channelsKt__DeprecatedKt$maxWith$11;
            label_60:
                channelsKt__DeprecatedKt$maxWith$10.L$0 = comparator2;
                channelsKt__DeprecatedKt$maxWith$10.L$1 = a0;
                channelsKt__DeprecatedKt$maxWith$10.L$2 = m2;
                channelsKt__DeprecatedKt$maxWith$10.L$3 = object3;
                channelsKt__DeprecatedKt$maxWith$10.label = 2;
                Object object6 = ((g)m2).hasNext(channelsKt__DeprecatedKt$maxWith$10);
                if(object6 == object1) {
                    return object1;
                }
                channelsKt__DeprecatedKt$maxWith$11 = channelsKt__DeprecatedKt$maxWith$10;
                object5 = object3;
                object0 = object6;
            }
        }
        catch(Throwable throwable0) {
        label_73:
            a1 = a0;
            throwable1 = throwable0;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
    label_79:
        t.cancelConsumed(a0, null);
        return object5;
    }

    @f
    public static final Object minWith(A a0, Comparator comparator0, d d0) {
        Object object5;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.minWith.1 channelsKt__DeprecatedKt$minWith$11;
        m m2;
        Comparator comparator2;
        Object object3;
        Comparator comparator1;
        m m1;
        A a1;
        Object object2;
        g g0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.minWith.1 channelsKt__DeprecatedKt$minWith$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.minWith.1) {
            channelsKt__DeprecatedKt$minWith$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.minWith.1)d0;
            int v = channelsKt__DeprecatedKt$minWith$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$minWith$10 = new ContinuationImpl(d0) {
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
                        return t.minWith(null, null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$minWith$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$minWith$10 = new ContinuationImpl(d0) {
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
                    return t.minWith(null, null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$minWith$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelsKt__DeprecatedKt$minWith$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m m0 = a0.iterator();
                    channelsKt__DeprecatedKt$minWith$10.L$0 = comparator0;
                    channelsKt__DeprecatedKt$minWith$10.L$1 = a0;
                    channelsKt__DeprecatedKt$minWith$10.L$2 = m0;
                    channelsKt__DeprecatedKt$minWith$10.label = 1;
                    g0 = (g)m0;
                    object2 = g0.hasNext(channelsKt__DeprecatedKt$minWith$10);
                    if(object2 == object1) {
                        return object1;
                    }
                }
                catch(Throwable throwable0) {
                    goto label_73;
                }
                a1 = a0;
                m1 = g0;
                object0 = object2;
                comparator1 = comparator0;
                goto label_32;
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$minWith$10.L$2;
                a1 = (A)channelsKt__DeprecatedKt$minWith$10.L$1;
                comparator1 = (Comparator)channelsKt__DeprecatedKt$minWith$10.L$0;
                r.throwOnFailure(object0);
            label_32:
                if(((Boolean)object0).booleanValue()) {
                    object3 = ((g)m1).next();
                    comparator2 = comparator1;
                    m2 = (g)m1;
                    a0 = a1;
                    goto label_60;
                }
                t.cancelConsumed(a1, null);
                return null;
            }
            case 2: {
                Object object4 = channelsKt__DeprecatedKt$minWith$10.L$3;
                m2 = (m)channelsKt__DeprecatedKt$minWith$10.L$2;
                A a2 = (A)channelsKt__DeprecatedKt$minWith$10.L$1;
                comparator2 = (Comparator)channelsKt__DeprecatedKt$minWith$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    channelsKt__DeprecatedKt$minWith$11 = channelsKt__DeprecatedKt$minWith$10;
                    object5 = object4;
                    a0 = a2;
                    break;
                }
                catch(Throwable throwable1) {
                    a1 = a2;
                    throw throwable1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            while(true) {
                if(!((Boolean)object0).booleanValue()) {
                    goto label_79;
                }
                m2 = (g)m2;
                object3 = ((g)m2).next();
                if(comparator2.compare(object5, object3) <= 0) {
                    object3 = object5;
                }
                channelsKt__DeprecatedKt$minWith$10 = channelsKt__DeprecatedKt$minWith$11;
            label_60:
                channelsKt__DeprecatedKt$minWith$10.L$0 = comparator2;
                channelsKt__DeprecatedKt$minWith$10.L$1 = a0;
                channelsKt__DeprecatedKt$minWith$10.L$2 = m2;
                channelsKt__DeprecatedKt$minWith$10.L$3 = object3;
                channelsKt__DeprecatedKt$minWith$10.label = 2;
                Object object6 = ((g)m2).hasNext(channelsKt__DeprecatedKt$minWith$10);
                if(object6 == object1) {
                    return object1;
                }
                channelsKt__DeprecatedKt$minWith$11 = channelsKt__DeprecatedKt$minWith$10;
                object5 = object3;
                object0 = object6;
            }
        }
        catch(Throwable throwable0) {
        label_73:
            a1 = a0;
            throwable1 = throwable0;
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
    label_79:
        t.cancelConsumed(a0, null);
        return object5;
    }

    @f
    public static final Object none(A a0, d d0) {
        Object object2;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.none.1 channelsKt__DeprecatedKt$none$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.none.1) {
            channelsKt__DeprecatedKt$none$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.none.1)d0;
            int v = channelsKt__DeprecatedKt$none$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$none$10 = new ContinuationImpl(d0) {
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
                        return t.none(null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$none$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$none$10 = new ContinuationImpl(d0) {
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
                    return t.none(null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$none$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelsKt__DeprecatedKt$none$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m m0 = a0.iterator();
                    channelsKt__DeprecatedKt$none$10.L$0 = a0;
                    channelsKt__DeprecatedKt$none$10.label = 1;
                    object0 = ((g)m0).hasNext(channelsKt__DeprecatedKt$none$10);
                    if(object0 == object1) {
                        return object1;
                    }
                    object2 = O7.a.boxBoolean(!((Boolean)object0).booleanValue());
                    goto label_27;
                }
                catch(Throwable throwable0) {
                    break;
                }
            }
            case 1: {
                a0 = (A)channelsKt__DeprecatedKt$none$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    object2 = O7.a.boxBoolean(!((Boolean)object0).booleanValue());
                    goto label_27;
                }
                catch(Throwable throwable0) {
                }
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        t.cancelConsumed(a0, throwable0);
        throw throwable0;
    label_27:
        t.cancelConsumed(a0, null);
        return object2;
    }

    @f
    public static final A requireNoNulls(A a0) {
        return t.map$default(a0, null, new p(a0, null) {
            final A $this_requireNoNulls;
            Object L$0;
            int label;

            {
                this.$this_requireNoNulls = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.requireNoNulls.1(this.$this_requireNoNulls, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((d)object1));
            }

            public final Object invoke(Object object0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.requireNoNulls.1)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                Object object1 = this.L$0;
                if(object1 == null) {
                    throw new IllegalArgumentException("null element found in " + this.$this_requireNoNulls + '.');
                }
                return object1;
            }
        }, 1, null);
    }

    @f
    public static final Object single(A a0, d d0) {
        Object object5;
        A a2;
        Object object4;
        Object object3;
        m m1;
        Throwable throwable1;
        A a1;
        Object object2;
        g g0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.single.1 channelsKt__DeprecatedKt$single$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.single.1) {
            channelsKt__DeprecatedKt$single$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.single.1)d0;
            int v = channelsKt__DeprecatedKt$single$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$single$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return t.single(null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$single$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$single$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return t.single(null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$single$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelsKt__DeprecatedKt$single$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m m0 = a0.iterator();
                    channelsKt__DeprecatedKt$single$10.L$0 = a0;
                    channelsKt__DeprecatedKt$single$10.L$1 = m0;
                    channelsKt__DeprecatedKt$single$10.label = 1;
                    g0 = (g)m0;
                    object2 = g0.hasNext(channelsKt__DeprecatedKt$single$10);
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
                if(object2 == object1) {
                    return object1;
                }
                a1 = a0;
                m1 = g0;
                object0 = object2;
                goto label_34;
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$single$10.L$1;
                a1 = (A)channelsKt__DeprecatedKt$single$10.L$0;
                r.throwOnFailure(object0);
            label_34:
                if(!((Boolean)object0).booleanValue()) {
                    throw new NoSuchElementException("ReceiveChannel is empty.");
                }
                object3 = ((g)m1).next();
                channelsKt__DeprecatedKt$single$10.L$0 = a1;
                channelsKt__DeprecatedKt$single$10.L$1 = object3;
                channelsKt__DeprecatedKt$single$10.label = 2;
                object4 = ((g)m1).hasNext(channelsKt__DeprecatedKt$single$10);
                if(object4 == object1) {
                    return object1;
                }
                a2 = a1;
                object0 = object4;
                object5 = object3;
                goto label_53;
            }
            case 2: {
                object5 = channelsKt__DeprecatedKt$single$10.L$1;
                a2 = (A)channelsKt__DeprecatedKt$single$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_53:
                    if(((Boolean)object0).booleanValue()) {
                        throw new IllegalArgumentException("ReceiveChannel has more than one element.");
                    }
                    goto label_61;
                }
                catch(Throwable throwable1) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        a1 = a2;
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
    label_61:
        t.cancelConsumed(a2, null);
        return object5;
    }

    @f
    public static final Object singleOrNull(A a0, d d0) {
        Object object5;
        A a2;
        Object object4;
        Object object3;
        m m1;
        Throwable throwable1;
        A a1;
        Object object2;
        g g0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.singleOrNull.1 channelsKt__DeprecatedKt$singleOrNull$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.singleOrNull.1) {
            channelsKt__DeprecatedKt$singleOrNull$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.singleOrNull.1)d0;
            int v = channelsKt__DeprecatedKt$singleOrNull$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$singleOrNull$10 = new ContinuationImpl(d0) {
                    Object L$0;
                    Object L$1;
                    int label;
                    Object result;

                    {
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return t.singleOrNull(null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$singleOrNull$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$singleOrNull$10 = new ContinuationImpl(d0) {
                Object L$0;
                Object L$1;
                int label;
                Object result;

                {
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return t.singleOrNull(null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$singleOrNull$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelsKt__DeprecatedKt$singleOrNull$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m m0 = a0.iterator();
                    channelsKt__DeprecatedKt$singleOrNull$10.L$0 = a0;
                    channelsKt__DeprecatedKt$singleOrNull$10.L$1 = m0;
                    channelsKt__DeprecatedKt$singleOrNull$10.label = 1;
                    g0 = (g)m0;
                    object2 = g0.hasNext(channelsKt__DeprecatedKt$singleOrNull$10);
                }
                catch(Throwable throwable0) {
                    a1 = a0;
                    throwable1 = throwable0;
                    throw throwable1;
                }
                if(object2 == object1) {
                    return object1;
                }
                a1 = a0;
                m1 = g0;
                object0 = object2;
                goto label_34;
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$singleOrNull$10.L$1;
                a1 = (A)channelsKt__DeprecatedKt$singleOrNull$10.L$0;
                r.throwOnFailure(object0);
            label_34:
                if(((Boolean)object0).booleanValue()) {
                    object3 = ((g)m1).next();
                    channelsKt__DeprecatedKt$singleOrNull$10.L$0 = a1;
                    channelsKt__DeprecatedKt$singleOrNull$10.L$1 = object3;
                    channelsKt__DeprecatedKt$singleOrNull$10.label = 2;
                    object4 = ((g)m1).hasNext(channelsKt__DeprecatedKt$singleOrNull$10);
                }
                else {
                    t.cancelConsumed(a1, null);
                    return null;
                }
                if(object4 == object1) {
                    return object1;
                }
                a2 = a1;
                object0 = object4;
                object5 = object3;
                goto label_54;
            }
            case 2: {
                object5 = channelsKt__DeprecatedKt$singleOrNull$10.L$1;
                a2 = (A)channelsKt__DeprecatedKt$singleOrNull$10.L$0;
                try {
                    r.throwOnFailure(object0);
                label_54:
                    if(((Boolean)object0).booleanValue()) {
                        goto label_62;
                    }
                    goto label_64;
                }
                catch(Throwable throwable1) {
                    break;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        a1 = a2;
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
    label_62:
        t.cancelConsumed(a2, null);
        return null;
    label_64:
        t.cancelConsumed(a2, null);
        return object5;
    }

    @f
    public static final A take(A a0, int v, kotlin.coroutines.m m0) {
        l l0 = t.consumes(a0);
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.take.1 channelsKt__DeprecatedKt$take$10 = new p(v, a0, null) {
            final int $n;
            final A $this_take;
            int I$0;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$n = v;
                this.$this_take = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.take.1(this.$n, this.$this_take, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.take.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y1;
                m m1;
                m m0;
                int v;
                y y0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y0 = (y)this.L$0;
                        v = this.$n;
                        if(v == 0) {
                            return L.INSTANCE;
                        }
                        if(v < 0) {
                            throw new IllegalArgumentException(("Requested element count " + v + " is less than zero.").toString());
                        }
                        m0 = this.$this_take.iterator();
                        goto label_25;
                    }
                    case 1: {
                        v = this.I$0;
                        m1 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_35;
                    }
                    case 2: {
                        v = this.I$0;
                        m0 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    y0 = y1;
                    --v;
                    if(v == 0) {
                        return L.INSTANCE;
                    }
                label_25:
                    this.L$0 = y0;
                    this.L$1 = m0;
                    this.I$0 = v;
                    this.label = 1;
                    m1 = (g)m0;
                    Object object2 = ((g)m1).hasNext(this);
                    if(object2 == object1) {
                        return object1;
                    }
                    y1 = y0;
                    object0 = object2;
                label_35:
                    if(!((Boolean)object0).booleanValue()) {
                        break;
                    }
                    m0 = (g)m1;
                    Object object3 = ((g)m0).next();
                    this.L$0 = y1;
                    this.L$1 = m0;
                    this.I$0 = v;
                    this.label = 2;
                    if(y1.send(object3, this) != object1) {
                        continue;
                    }
                    return object1;
                }
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$take$10, 6, null);
    }

    public static A take$default(A a0, int v, kotlin.coroutines.m m0, int v1, Object object0) {
        if((v1 & 2) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.take(a0, v, m0);
    }

    @f
    public static final A takeWhile(A a0, kotlin.coroutines.m m0, p p0) {
        l l0 = t.consumes(a0);
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.takeWhile.1 channelsKt__DeprecatedKt$takeWhile$10 = new p(a0, p0, null) {
            final p $predicate;
            final A $this_takeWhile;
            private Object L$0;
            Object L$1;
            Object L$2;
            int label;

            {
                this.$this_takeWhile = a0;
                this.$predicate = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.takeWhile.1(this.$this_takeWhile, this.$predicate, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.takeWhile.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y2;
                m m2;
                Object object2;
                m m1;
                y y1;
                m m0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = (y)this.L$0;
                        m0 = this.$this_takeWhile.iterator();
                        y1 = y0;
                        break;
                    }
                    case 1: {
                        m1 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_27;
                    }
                    case 2: {
                        object2 = this.L$2;
                        m2 = (m)this.L$1;
                        y2 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_40;
                    }
                    case 3: {
                        m0 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    this.L$0 = y1;
                    this.L$1 = m0;
                    this.label = 1;
                    m1 = (g)m0;
                    object0 = ((g)m1).hasNext(this);
                    if(object0 == object1) {
                        return object1;
                    }
                label_27:
                    if(!((Boolean)object0).booleanValue()) {
                        break;
                    }
                    Object object3 = ((g)m1).next();
                    this.L$0 = y1;
                    this.L$1 = (g)m1;
                    this.L$2 = object3;
                    this.label = 2;
                    Object object4 = this.$predicate.invoke(object3, this);
                    if(object4 == object1) {
                        return object1;
                    }
                    object2 = object3;
                    object0 = object4;
                    y2 = y1;
                    m2 = (g)m1;
                label_40:
                    if(!((Boolean)object0).booleanValue()) {
                        return L.INSTANCE;
                    }
                    this.L$0 = y2;
                    this.L$1 = m2;
                    this.L$2 = null;
                    this.label = 3;
                    if(y2.send(object2, this) == object1) {
                        return object1;
                    }
                    m0 = m2;
                    y1 = y2;
                }
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$takeWhile$10, 6, null);
    }

    public static A takeWhile$default(A a0, kotlin.coroutines.m m0, p p0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.takeWhile(a0, m0, p0);
    }

    public static final Object toChannel(A a0, C c0, d d0) {
        Object object2;
        g g0;
        m m2;
        C c1;
        A a1;
        m m1;
        m m0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toChannel.1 channelsKt__DeprecatedKt$toChannel$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toChannel.1) {
            channelsKt__DeprecatedKt$toChannel$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toChannel.1)d0;
            int v = channelsKt__DeprecatedKt$toChannel$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$toChannel$10 = new ContinuationImpl(d0) {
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
                        return t.toChannel(null, null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$toChannel$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$toChannel$10 = new ContinuationImpl(d0) {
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
                    return t.toChannel(null, null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$toChannel$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
        switch(channelsKt__DeprecatedKt$toChannel$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                try {
                    m0 = a0.iterator();
                    goto label_28;
                }
                catch(Throwable throwable0) {
                    goto label_36;
                }
            }
            case 1: {
                m1 = (m)channelsKt__DeprecatedKt$toChannel$10.L$2;
                a1 = (A)channelsKt__DeprecatedKt$toChannel$10.L$1;
                c1 = (C)channelsKt__DeprecatedKt$toChannel$10.L$0;
                r.throwOnFailure(object0);
                goto label_45;
            }
            case 2: {
                m2 = (m)channelsKt__DeprecatedKt$toChannel$10.L$2;
                a1 = (A)channelsKt__DeprecatedKt$toChannel$10.L$1;
                c1 = (C)channelsKt__DeprecatedKt$toChannel$10.L$0;
                r.throwOnFailure(object0);
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        while(true) {
            m0 = m2;
            a0 = a1;
            c0 = c1;
            try {
            label_28:
                channelsKt__DeprecatedKt$toChannel$10.L$0 = c0;
                channelsKt__DeprecatedKt$toChannel$10.L$1 = a0;
                channelsKt__DeprecatedKt$toChannel$10.L$2 = m0;
                channelsKt__DeprecatedKt$toChannel$10.label = 1;
                g0 = (g)m0;
                object2 = g0.hasNext(channelsKt__DeprecatedKt$toChannel$10);
            }
            catch(Throwable throwable0) {
            label_36:
                a1 = a0;
                throwable1 = throwable0;
                break;
            }
            if(object2 == object1) {
                return object1;
            }
            a1 = a0;
            m1 = g0;
            object0 = object2;
            c1 = c0;
            try {
            label_45:
                if(!((Boolean)object0).booleanValue()) {
                    goto label_60;
                }
                m2 = (g)m1;
                Object object3 = ((g)m2).next();
                channelsKt__DeprecatedKt$toChannel$10.L$0 = c1;
                channelsKt__DeprecatedKt$toChannel$10.L$1 = a1;
                channelsKt__DeprecatedKt$toChannel$10.L$2 = m2;
                channelsKt__DeprecatedKt$toChannel$10.label = 2;
                if(c1.send(object3, channelsKt__DeprecatedKt$toChannel$10) != object1) {
                    continue;
                }
                return object1;
            }
            catch(Throwable throwable1) {
                break;
            }
        }
        try {
            throw throwable1;
        }
        catch(Throwable throwable2) {
            t.cancelConsumed(a1, throwable1);
            throw throwable2;
        }
    label_60:
        t.cancelConsumed(a1, null);
        return c1;
    }

    public static final Object toCollection(A a0, Collection collection0, d d0) {
        Object object2;
        g g0;
        Collection collection1;
        A a1;
        m m1;
        m m0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toCollection.1 channelsKt__DeprecatedKt$toCollection$10;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toCollection.1) {
            channelsKt__DeprecatedKt$toCollection$10 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toCollection.1)d0;
            int v = channelsKt__DeprecatedKt$toCollection$10.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$toCollection$10 = new ContinuationImpl(d0) {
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
                        return t.toCollection(null, null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$toCollection$10.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$toCollection$10 = new ContinuationImpl(d0) {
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
                    return t.toCollection(null, null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$toCollection$10.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__DeprecatedKt$toCollection$10.label) {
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
                m1 = (m)channelsKt__DeprecatedKt$toCollection$10.L$2;
                a1 = (A)channelsKt__DeprecatedKt$toCollection$10.L$1;
                collection1 = (Collection)channelsKt__DeprecatedKt$toCollection$10.L$0;
                r.throwOnFailure(object0);
                while(true) {
                label_20:
                    if(!((Boolean)object0).booleanValue()) {
                        t.cancelConsumed(a1, null);
                        return collection1;
                    }
                    m0 = (g)m1;
                    collection1.add(((g)m0).next());
                    a0 = a1;
                    collection0 = collection1;
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            channelsKt__DeprecatedKt$toCollection$10.L$0 = collection0;
            channelsKt__DeprecatedKt$toCollection$10.L$1 = a0;
            channelsKt__DeprecatedKt$toCollection$10.L$2 = m0;
            channelsKt__DeprecatedKt$toCollection$10.label = 1;
            g0 = (g)m0;
            object2 = g0.hasNext(channelsKt__DeprecatedKt$toCollection$10);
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
            collection1 = collection0;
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
        return collection1;
    }

    public static final Object toMap(A a0, Map map0, d d0) {
        Object object2;
        g g0;
        Map map1;
        A a1;
        m m1;
        m m0;
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toMap.2 channelsKt__DeprecatedKt$toMap$20;
        if(d0 instanceof kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toMap.2) {
            channelsKt__DeprecatedKt$toMap$20 = (kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.toMap.2)d0;
            int v = channelsKt__DeprecatedKt$toMap$20.label;
            if((v & 0x80000000) == 0) {
                channelsKt__DeprecatedKt$toMap$20 = new ContinuationImpl(d0) {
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
                        return t.toMap(null, null, this);
                    }
                };
            }
            else {
                channelsKt__DeprecatedKt$toMap$20.label = v ^ 0x80000000;
            }
        }
        else {
            channelsKt__DeprecatedKt$toMap$20 = new ContinuationImpl(d0) {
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
                    return t.toMap(null, null, this);
                }
            };
        }
        Object object0 = channelsKt__DeprecatedKt$toMap$20.result;
        Object object1 = a.getCOROUTINE_SUSPENDED();
    alab1:
        switch(channelsKt__DeprecatedKt$toMap$20.label) {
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
                m1 = (m)channelsKt__DeprecatedKt$toMap$20.L$2;
                a1 = (A)channelsKt__DeprecatedKt$toMap$20.L$1;
                map1 = (Map)channelsKt__DeprecatedKt$toMap$20.L$0;
                r.throwOnFailure(object0);
                while(true) {
                label_20:
                    if(!((Boolean)object0).booleanValue()) {
                        t.cancelConsumed(a1, null);
                        return map1;
                    }
                    m0 = (g)m1;
                    Pair pair0 = (Pair)((g)m0).next();
                    map1.put(pair0.getFirst(), pair0.getSecond());
                    a0 = a1;
                    map0 = map1;
                    break alab1;
                }
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        try {
            channelsKt__DeprecatedKt$toMap$20.L$0 = map0;
            channelsKt__DeprecatedKt$toMap$20.L$1 = a0;
            channelsKt__DeprecatedKt$toMap$20.L$2 = m0;
            channelsKt__DeprecatedKt$toMap$20.label = 1;
            g0 = (g)m0;
            object2 = g0.hasNext(channelsKt__DeprecatedKt$toMap$20);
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
            map1 = map0;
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
        return map1;
    }

    @f
    public static final Object toMap(A a0, d d0) {
        return t.toMap(a0, new LinkedHashMap(), d0);
    }

    @f
    public static final Object toMutableList(A a0, d d0) {
        return t.toCollection(a0, new ArrayList(), d0);
    }

    public static final Object toMutableSet(A a0, d d0) {
        return t.toCollection(a0, new LinkedHashSet(), d0);
    }

    @f
    public static final A withIndex(A a0, kotlin.coroutines.m m0) {
        l l0 = t.consumes(a0);
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.withIndex.1 channelsKt__DeprecatedKt$withIndex$10 = new p(a0, null) {
            final A $this_withIndex;
            int I$0;
            private Object L$0;
            Object L$1;
            int label;

            {
                this.$this_withIndex = a0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.withIndex.1(this.$this_withIndex, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.withIndex.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                y y1;
                m m1;
                int v1;
                int v;
                m m0;
                y y0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y0 = (y)this.L$0;
                        m0 = this.$this_withIndex.iterator();
                        v = 0;
                        break;
                    }
                    case 1: {
                        v1 = this.I$0;
                        m1 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        goto label_31;
                    }
                    case 2: {
                        int v2 = this.I$0;
                        m m2 = (m)this.L$1;
                        y y2 = (y)this.L$0;
                        r.throwOnFailure(object0);
                        y0 = y2;
                        v = v2;
                        m0 = m2;
                        break;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                while(true) {
                    this.L$0 = y0;
                    this.L$1 = m0;
                    this.I$0 = v;
                    this.label = 1;
                    Object object2 = ((g)m0).hasNext(this);
                    if(object2 == object1) {
                        return object1;
                    }
                    y1 = y0;
                    object0 = object2;
                    m1 = (g)m0;
                    v1 = v;
                label_31:
                    if(!((Boolean)object0).booleanValue()) {
                        break;
                    }
                    x0 x00 = new x0(v1, ((g)m1).next());
                    this.L$0 = y1;
                    this.L$1 = (g)m1;
                    this.I$0 = v1 + 1;
                    this.label = 2;
                    if(y1.send(x00, this) == object1) {
                        return object1;
                    }
                    m0 = (g)m1;
                    y0 = y1;
                    v = v1 + 1;
                }
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$withIndex$10, 6, null);
    }

    public static A withIndex$default(A a0, kotlin.coroutines.m m0, int v, Object object0) {
        if((v & 1) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.withIndex(a0, m0);
    }

    @f
    public static final A zip(A a0, A a1) {
        return t.zip$default(a0, a1, null, kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.zip.1.INSTANCE, 2, null);

        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0010\u0000\u001A\u000E\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u00032\u0006\u0010\u0004\u001A\u0002H\u00022\u0006\u0010\u0005\u001A\u0002H\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"<anonymous>", "Lkotlin/Pair;", "E", "R", "t1", "t2", "invoke", "(Ljava/lang/Object;Ljava/lang/Object;)Lkotlin/Pair;"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        final class kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.zip.1 extends Lambda implements p {
            public static final kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.zip.1 INSTANCE;

            static {
                kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.zip.1.INSTANCE = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.zip.1();
            }

            public kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.zip.1() {
                super(2);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, object1);
            }

            public final Pair invoke(Object object0, Object object1) {
                return kotlin.t.to(object0, object1);
            }
        }

    }

    public static final A zip(A a0, A a1, kotlin.coroutines.m m0, p p0) {
        l l0 = t.consumesAll(new A[]{a0, a1});
        kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.zip.2 channelsKt__DeprecatedKt$zip$20 = new p(a1, a0, p0, null) {
            final A $other;
            final A $this_zip;
            final p $transform;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;

            {
                this.$other = a0;
                this.$this_zip = a1;
                this.$transform = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.zip.2(this.$other, this.$this_zip, this.$transform, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((y)object0), ((d)object1));
            }

            public final Object invoke(y y0, d d0) {
                return ((kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt.zip.2)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object6;
                g g0;
                Object object5;
                m m8;
                m m7;
                m m6;
                Object object3;
                p p1;
                A a1;
                m m3;
                m m2;
                y y1;
                m m1;
                p p0;
                A a0;
                m m0;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        y y0 = (y)this.L$0;
                        m0 = this.$other.iterator();
                        a0 = this.$this_zip;
                        p0 = this.$transform;
                        try {
                            m1 = a0.iterator();
                            y1 = y0;
                            goto label_38;
                        }
                        catch(Throwable throwable0) {
                            break;
                        }
                    }
                    case 1: {
                        m2 = (m)this.L$4;
                        a0 = (A)this.L$3;
                        p0 = (p)this.L$2;
                        m3 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            goto label_51;
                        }
                        catch(Throwable throwable0) {
                            break;
                        }
                    }
                    case 2: {
                        Object object2 = this.L$5;
                        m m4 = (m)this.L$4;
                        a1 = (A)this.L$3;
                        p1 = (p)this.L$2;
                        m m5 = (m)this.L$1;
                        y y2 = (y)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            object3 = object2;
                            m6 = m4;
                            m7 = m5;
                            y1 = y2;
                            goto label_73;
                        }
                        catch(Throwable throwable0) {
                            goto label_95;
                        }
                    }
                    case 3: {
                        m6 = (m)this.L$4;
                        a0 = (A)this.L$3;
                        p0 = (p)this.L$2;
                        m8 = (m)this.L$1;
                        y1 = (y)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            while(true) {
                            label_36:
                                m1 = m6;
                                m0 = m8;
                            label_38:
                                this.L$0 = y1;
                                this.L$1 = m0;
                                this.L$2 = p0;
                                this.L$3 = a0;
                                this.L$4 = m1;
                                this.L$5 = null;
                                this.label = 1;
                                Object object4 = ((g)m1).hasNext(this);
                                if(object4 == object1) {
                                    return object1;
                                }
                                m2 = (g)m1;
                                object0 = object4;
                                m3 = m0;
                            label_51:
                                if(!((Boolean)object0).booleanValue()) {
                                    goto label_100;
                                }
                                m6 = (g)m2;
                                object5 = ((g)m6).next();
                                this.L$0 = y1;
                                this.L$1 = m3;
                                this.L$2 = p0;
                                this.L$3 = a0;
                                this.L$4 = m6;
                                this.L$5 = object5;
                                this.label = 2;
                                g0 = (g)m3;
                                object6 = g0.hasNext(this);
                                goto label_66;
                            }
                        }
                        catch(Throwable throwable0) {
                            break;
                        }
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                throw throwable0;
            label_66:
                if(object6 == object1) {
                    return object1;
                }
                object3 = object5;
                object0 = object6;
                m7 = g0;
                p1 = p0;
                a1 = a0;
                try {
                label_73:
                    if(((Boolean)object0).booleanValue()) {
                        g g1 = (g)m7;
                        Object object7 = p1.invoke(object3, g1.next());
                        this.L$0 = y1;
                        this.L$1 = g1;
                        this.L$2 = p1;
                        this.L$3 = a1;
                        this.L$4 = m6;
                        this.L$5 = null;
                        this.label = 3;
                        if(y1.send(object7, this) == object1) {
                            return object1;
                        }
                        a0 = a1;
                        p0 = p1;
                        m8 = g1;
                        goto label_36;
                    }
                    a0 = a1;
                    p0 = p1;
                    m1 = m6;
                    m0 = m7;
                    goto label_38;
                }
                catch(Throwable throwable0) {
                label_95:
                    a0 = a1;
                }
                try {
                    throw throwable0;
                }
                catch(Throwable throwable1) {
                    t.cancelConsumed(a0, throwable0);
                    throw throwable1;
                }
            label_100:
                t.cancelConsumed(a0, null);
                return L.INSTANCE;
            }
        };
        return ProduceKt.produce$default(D0.INSTANCE, m0, 0, null, l0, channelsKt__DeprecatedKt$zip$20, 6, null);
    }

    public static A zip$default(A a0, A a1, kotlin.coroutines.m m0, p p0, int v, Object object0) {
        if((v & 2) != 0) {
            m0 = j0.getUnconfined();
        }
        return t.zip(a0, a1, m0, p0);
    }
}

