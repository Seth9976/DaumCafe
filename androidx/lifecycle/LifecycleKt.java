package androidx.lifecycle;

import U7.p;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.JobSupport;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.flow.h;
import kotlinx.coroutines.flow.j;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.o1;

public abstract class LifecycleKt {
    public static final LifecycleCoroutineScope getCoroutineScope(y y0) {
        A.checkNotNullParameter(y0, "<this>");
        while(true) {
            LifecycleCoroutineScope lifecycleCoroutineScope0 = (LifecycleCoroutineScopeImpl)y0.getInternalScopeRef().get();
            if(lifecycleCoroutineScope0 != null) {
                return lifecycleCoroutineScope0;
            }
            LifecycleCoroutineScope lifecycleCoroutineScope1 = new LifecycleCoroutineScopeImpl(y0, ((JobSupport)o1.SupervisorJob$default(null, 1, null)).plus(j0.getMain().getImmediate()));
            AtomicReference atomicReference0 = y0.getInternalScopeRef();
            do {
                if(atomicReference0.compareAndSet(null, lifecycleCoroutineScope1)) {
                    ((LifecycleCoroutineScopeImpl)lifecycleCoroutineScope1).register();
                    return lifecycleCoroutineScope1;
                }
            }
            while(atomicReference0.get() == null);
        }
    }

    public static final h getEventFlow(y y0) {
        A.checkNotNullParameter(y0, "<this>");
        return j.flowOn(j.callbackFlow(new p(y0, null) {
            final y $this_eventFlow;
            private Object L$0;
            int label;

            {
                this.$this_eventFlow = y0;
                super(2, d0);
            }

            public static void a(kotlinx.coroutines.channels.y y0, F f0, Lifecycle.Event lifecycle$Event0) {
                androidx.lifecycle.LifecycleKt.eventFlow.1.invokeSuspend$lambda$0(y0, f0, lifecycle$Event0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.lifecycle.LifecycleKt.eventFlow.1(this.$this_eventFlow, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((kotlinx.coroutines.channels.y)object0), ((d)object1));
            }

            public final Object invoke(kotlinx.coroutines.channels.y y0, d d0) {
                return ((androidx.lifecycle.LifecycleKt.eventFlow.1)this.create(y0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        kotlinx.coroutines.channels.y y0 = (kotlinx.coroutines.channels.y)this.L$0;
                        D d0 = new D(y0, 0);
                        this.$this_eventFlow.addObserver(d0);
                        androidx.lifecycle.LifecycleKt.eventFlow.1.1 lifecycleKt$eventFlow$1$10 = new U7.a(d0) {
                            final C $observer;
                            final y $this_eventFlow;

                            {
                                this.$this_eventFlow = y0;
                                this.$observer = c0;
                                super(0);
                            }

                            @Override  // U7.a
                            public Object invoke() {
                                this.invoke();
                                return L.INSTANCE;
                            }

                            public final void invoke() {
                                this.$this_eventFlow.removeObserver(this.$observer);
                            }
                        };
                        this.label = 1;
                        return ProduceKt.awaitClose(y0, lifecycleKt$eventFlow$1$10, this) == object1 ? object1 : L.INSTANCE;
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

            private static final void invokeSuspend$lambda$0(kotlinx.coroutines.channels.y y0, F f0, Lifecycle.Event lifecycle$Event0) {
                y0.trySend-JP2dKIU(lifecycle$Event0);
            }
        }), j0.getMain().getImmediate());
    }
}

