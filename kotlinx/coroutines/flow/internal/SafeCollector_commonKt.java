package kotlinx.coroutines.flow.internal;

import U7.p;
import kotlin.coroutines.k;
import kotlin.coroutines.l;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.internal.J;

public abstract class SafeCollector_commonKt {
    public static final void checkContext(SafeCollector safeCollector0, m m0) {
        if(((Number)m0.fold(0, new p(safeCollector0) {
            final SafeCollector $this_checkContext;

            {
                this.$this_checkContext = safeCollector0;
                super(2);
            }

            public final Integer invoke(int v, k k0) {
                l l0 = k0.getKey();
                k k1 = this.$this_checkContext.collectContext.get(l0);
                if(l0 != N0.Key) {
                    return k0 == k1 ? ((int)(v + 1)) : 0x80000000;
                }
                A.checkNotNull(k0, "null cannot be cast to non-null type kotlinx.coroutines.Job");
                N0 n00 = SafeCollector_commonKt.transitiveCoroutineParent(((N0)k0), ((N0)k1));
                if(n00 != ((N0)k1)) {
                    throw new IllegalStateException(("Flow invariant is violated:\n\t\tEmission from another coroutine is detected.\n\t\tChild of " + n00 + ", expected child of " + ((N0)k1) + ".\n\t\tFlowCollector is not thread-safe and concurrent emissions are prohibited.\n\t\tTo mitigate this restriction please use \'channelFlow\' builder instead of \'flow\'").toString());
                }
                if(((N0)k1) != null) {
                    ++v;
                }
                return v;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((Number)object0).intValue(), ((k)object1));
            }
        })).intValue() != safeCollector0.collectContextSize) {
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + safeCollector0.collectContext + ",\n\t\tbut emission happened in " + m0 + ".\n\t\tPlease refer to \'flow\' documentation or use \'flowOn\' instead").toString());
        }
    }

    public static final N0 transitiveCoroutineParent(N0 n00, N0 n01) {
        while(true) {
            if(n00 == null) {
                return null;
            }
            if(n00 == n01) {
                return n00;
            }
            if(!(n00 instanceof J)) {
                return n00;
            }
            n00 = n00.getParent();
        }
    }

    public static final h unsafeFlow(p p0) {
        return new SafeCollector_commonKt.unsafeFlow.1(p0);
    }
}

