package androidx.lifecycle;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.m;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.coroutines.Q0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.l;

public final class LifecycleCoroutineScopeImpl extends LifecycleCoroutineScope implements C {
    public final y b;
    public final m c;

    public LifecycleCoroutineScopeImpl(y y0, m m0) {
        A.checkNotNullParameter(y0, "lifecycle");
        A.checkNotNullParameter(m0, "coroutineContext");
        super();
        this.b = y0;
        this.c = m0;
        if(this.getLifecycle$lifecycle_common().getCurrentState() == Lifecycle.State.DESTROYED) {
            Q0.cancel$default(this.getCoroutineContext(), null, 1, null);
        }
    }

    @Override  // androidx.lifecycle.LifecycleCoroutineScope
    public m getCoroutineContext() {
        return this.c;
    }

    @Override  // androidx.lifecycle.LifecycleCoroutineScope
    public y getLifecycle$lifecycle_common() {
        return this.b;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "source");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        if(this.getLifecycle$lifecycle_common().getCurrentState().compareTo(Lifecycle.State.DESTROYED) <= 0) {
            this.getLifecycle$lifecycle_common().removeObserver(this);
            Q0.cancel$default(this.getCoroutineContext(), null, 1, null);
        }
    }

    public final void register() {
        l.launch$default(this, j0.getMain().getImmediate(), null, new p(null) {
            private Object L$0;
            int label;

            {
                LifecycleCoroutineScopeImpl.this = lifecycleCoroutineScopeImpl0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.lifecycle.LifecycleCoroutineScopeImpl.register.1(LifecycleCoroutineScopeImpl.this, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.lifecycle.LifecycleCoroutineScopeImpl.register.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                if(this.label != 0) {
                    throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                }
                r.throwOnFailure(object0);
                V v0 = (V)this.L$0;
                if(LifecycleCoroutineScopeImpl.this.getLifecycle$lifecycle_common().getCurrentState().compareTo(Lifecycle.State.INITIALIZED) >= 0) {
                    LifecycleCoroutineScopeImpl.this.getLifecycle$lifecycle_common().addObserver(LifecycleCoroutineScopeImpl.this);
                    return L.INSTANCE;
                }
                Q0.cancel$default(v0.getCoroutineContext(), null, 1, null);
                return L.INSTANCE;
            }
        }, 2, null);
    }
}

