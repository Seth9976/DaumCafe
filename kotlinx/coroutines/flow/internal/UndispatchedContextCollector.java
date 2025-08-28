package kotlinx.coroutines.flow.internal;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.coroutines.m;
import kotlin.r;
import kotlinx.coroutines.flow.i;
import kotlinx.coroutines.internal.S;

public final class UndispatchedContextCollector implements i {
    public final m b;
    public final Object c;
    public final p d;

    public UndispatchedContextCollector(i i0, m m0) {
        super();
        this.b = m0;
        this.c = S.threadContextElements(m0);
        this.d = new p(null) {
            final i $downstream;
            Object L$0;
            int label;

            {
                this.$downstream = i0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new kotlinx.coroutines.flow.internal.UndispatchedContextCollector.emitRef.1(this.$downstream, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(object0, ((d)object1));
            }

            public final Object invoke(Object object0, d d0) {
                return ((kotlinx.coroutines.flow.internal.UndispatchedContextCollector.emitRef.1)this.create(object0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        this.label = 1;
                        return this.$downstream.emit(this.L$0, this) == object1 ? object1 : L.INSTANCE;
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
    }

    @Override  // kotlinx.coroutines.flow.i
    public Object emit(Object object0, d d0) {
        Object object1 = kotlinx.coroutines.flow.internal.d.withContextUndispatched(this.b, object0, this.c, this.d, d0);
        return object1 == a.getCOROUTINE_SUSPENDED() ? object1 : L.INSTANCE;
    }
}

