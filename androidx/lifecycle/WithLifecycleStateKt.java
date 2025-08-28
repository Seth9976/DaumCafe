package androidx.lifecycle;

import O7.f;
import U7.a;
import U7.l;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlinx.coroutines.L;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.s;

public abstract class WithLifecycleStateKt {
    public static final Object suspendWithStateAtLeastUnchecked(y y0, Lifecycle.State lifecycle$State0, boolean z, L l0, a a0, d d0) {
        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(d0), 1);
        s0.initCancellability();
        R0 r00 = new R0(lifecycle$State0, y0, s0, a0);
        if(z) {
            S0 s00 = new S0(y0, r00);
            l0.dispatch(EmptyCoroutineContext.INSTANCE, s00);
        }
        else {
            y0.addObserver(r00);
        }
        s0.invokeOnCancellation(new l(l0, y0, r00) {
            final L $lifecycleDispatcher;
            final R0 $observer;
            final y $this_suspendWithStateAtLeastUnchecked;

            {
                this.$lifecycleDispatcher = l0;
                this.$this_suspendWithStateAtLeastUnchecked = y0;
                this.$observer = r00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((Throwable)object0));
                return kotlin.L.INSTANCE;
            }

            public final void invoke(Throwable throwable0) {
                EmptyCoroutineContext emptyCoroutineContext0 = EmptyCoroutineContext.INSTANCE;
                if(this.$lifecycleDispatcher.isDispatchNeeded(emptyCoroutineContext0)) {
                    Q0 q00 = new Q0(this.$this_suspendWithStateAtLeastUnchecked, this.$observer);
                    this.$lifecycleDispatcher.dispatch(emptyCoroutineContext0, q00);
                    return;
                }
                this.$this_suspendWithStateAtLeastUnchecked.removeObserver(this.$observer);
            }
        });
        Object object0 = s0.getResult();
        if(object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED()) {
            f.probeCoroutineSuspended(d0);
        }
        return object0;
    }

    public static final Object withCreated(F f0, a a0, d d0) {
        y y0 = f0.getLifecycle();
        Lifecycle.State lifecycle$State0 = Lifecycle.State.CREATED;
        c1 c10 = j0.getMain().getImmediate();
        if(!c10.isDispatchNeeded(d0.getContext())) {
            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            return y0.getCurrentState().compareTo(lifecycle$State0) < 0 ? WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, false, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0) : a0.invoke();
        }
        return WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, true, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0);
    }

    public static final Object withCreated(y y0, a a0, d d0) {
        Lifecycle.State lifecycle$State0 = Lifecycle.State.CREATED;
        c1 c10 = j0.getMain().getImmediate();
        if(!c10.isDispatchNeeded(d0.getContext())) {
            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            return y0.getCurrentState().compareTo(lifecycle$State0) < 0 ? WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, false, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0) : a0.invoke();
        }
        return WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, true, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0);
    }

    public static final Object withResumed(F f0, a a0, d d0) {
        y y0 = f0.getLifecycle();
        Lifecycle.State lifecycle$State0 = Lifecycle.State.RESUMED;
        c1 c10 = j0.getMain().getImmediate();
        if(!c10.isDispatchNeeded(d0.getContext())) {
            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            return y0.getCurrentState().compareTo(lifecycle$State0) < 0 ? WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, false, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0) : a0.invoke();
        }
        return WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, true, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0);
    }

    public static final Object withResumed(y y0, a a0, d d0) {
        Lifecycle.State lifecycle$State0 = Lifecycle.State.RESUMED;
        c1 c10 = j0.getMain().getImmediate();
        if(!c10.isDispatchNeeded(d0.getContext())) {
            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            return y0.getCurrentState().compareTo(lifecycle$State0) < 0 ? WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, false, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0) : a0.invoke();
        }
        return WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, true, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0);
    }

    public static final Object withStarted(F f0, a a0, d d0) {
        y y0 = f0.getLifecycle();
        Lifecycle.State lifecycle$State0 = Lifecycle.State.STARTED;
        c1 c10 = j0.getMain().getImmediate();
        if(!c10.isDispatchNeeded(d0.getContext())) {
            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            return y0.getCurrentState().compareTo(lifecycle$State0) < 0 ? WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, false, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0) : a0.invoke();
        }
        return WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, true, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0);
    }

    public static final Object withStarted(y y0, a a0, d d0) {
        Lifecycle.State lifecycle$State0 = Lifecycle.State.STARTED;
        c1 c10 = j0.getMain().getImmediate();
        if(!c10.isDispatchNeeded(d0.getContext())) {
            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            return y0.getCurrentState().compareTo(lifecycle$State0) < 0 ? WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, false, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0) : a0.invoke();
        }
        return WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, true, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0);
    }

    public static final Object withStateAtLeast(F f0, Lifecycle.State lifecycle$State0, a a0, d d0) {
        y y0 = f0.getLifecycle();
        if(lifecycle$State0.compareTo(Lifecycle.State.CREATED) < 0) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + lifecycle$State0).toString());
        }
        c1 c10 = j0.getMain().getImmediate();
        if(!c10.isDispatchNeeded(d0.getContext())) {
            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            return y0.getCurrentState().compareTo(lifecycle$State0) < 0 ? WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, false, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0) : a0.invoke();
        }
        return WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, true, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0);
    }

    public static final Object withStateAtLeast(y y0, Lifecycle.State lifecycle$State0, a a0, d d0) {
        if(lifecycle$State0.compareTo(Lifecycle.State.CREATED) < 0) {
            throw new IllegalArgumentException(("target state must be CREATED or greater, found " + lifecycle$State0).toString());
        }
        c1 c10 = j0.getMain().getImmediate();
        if(!c10.isDispatchNeeded(d0.getContext())) {
            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            return y0.getCurrentState().compareTo(lifecycle$State0) < 0 ? WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, false, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0) : a0.invoke();
        }
        return WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, true, c10, new androidx.lifecycle.WithLifecycleStateKt.withStateAtLeastUnchecked.2(a0), d0);
    }

    public static final Object withStateAtLeastUnchecked(y y0, Lifecycle.State lifecycle$State0, a a0, d d0) {
        c1 c10 = j0.getMain().getImmediate();
        if(!c10.isDispatchNeeded(d0.getContext())) {
            if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            }
            return y0.getCurrentState().compareTo(lifecycle$State0) < 0 ? WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, false, c10, new a(a0) {
                final a $block;

                {
                    this.$block = a0;
                    super(0);
                }

                @Override  // U7.a
                public final Object invoke() {
                    return this.$block.invoke();
                }
            }, d0) : a0.invoke();
        }
        return WithLifecycleStateKt.suspendWithStateAtLeastUnchecked(y0, lifecycle$State0, true, c10, new a(a0) {
            final a $block;

            {
                this.$block = a0;
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                return this.$block.invoke();
            }
        }, d0);
    }
}

