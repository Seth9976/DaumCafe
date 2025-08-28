package kotlinx.coroutines.flow;

import U7.p;
import U7.q;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.f;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.internal.r;
import kotlinx.coroutines.l;

public abstract class FlowKt__CollectKt {
    @f
    public static final Object collect(h h0, p p0, d d0) {
        Object object0 = h0.collect(new FlowKt__CollectKt.collect.3(p0), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object collect(h h0, d d0) {
        Object object0 = h0.collect(r.INSTANCE, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object collectIndexed(h h0, q q0, d d0) {
        Object object0 = h0.collect(new FlowKt__CollectKt.collectIndexed.2(q0), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object collectLatest(h h0, p p0, d d0) {
        Object object0 = j.collect(j.buffer$default(j.mapLatest(h0, p0), 0, null, 2, null), d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object emitAll(i i0, h h0, d d0) {
        j.ensureActive(i0);
        Object object0 = h0.collect(i0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final N0 launchIn(h h0, V v0) {
        return l.launch$default(v0, null, null, new p(h0, null) {
            final h $this_launchIn;
            int label;

            {
                this.$this_launchIn = h0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new kotlinx.coroutines.flow.FlowKt__CollectKt.launchIn.1(this.$this_launchIn, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((kotlinx.coroutines.flow.FlowKt__CollectKt.launchIn.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.label = 1;
                        return j.collect(this.$this_launchIn, this) == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, 3, null);
    }
}

