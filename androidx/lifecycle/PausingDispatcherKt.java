package androidx.lifecycle;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.f;
import kotlin.r;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;

public abstract class PausingDispatcherKt {
    @f
    public static final Object whenCreated(F f0, p p0, d d0) {
        return PausingDispatcherKt.whenCreated(f0.getLifecycle(), p0, d0);
    }

    @f
    public static final Object whenCreated(y y0, p p0, d d0) {
        return PausingDispatcherKt.whenStateAtLeast(y0, Lifecycle.State.CREATED, p0, d0);
    }

    @f
    public static final Object whenResumed(F f0, p p0, d d0) {
        return PausingDispatcherKt.whenResumed(f0.getLifecycle(), p0, d0);
    }

    @f
    public static final Object whenResumed(y y0, p p0, d d0) {
        return PausingDispatcherKt.whenStateAtLeast(y0, Lifecycle.State.RESUMED, p0, d0);
    }

    @f
    public static final Object whenStarted(F f0, p p0, d d0) {
        return PausingDispatcherKt.whenStarted(f0.getLifecycle(), p0, d0);
    }

    @f
    public static final Object whenStarted(y y0, p p0, d d0) {
        return PausingDispatcherKt.whenStateAtLeast(y0, Lifecycle.State.STARTED, p0, d0);
    }

    @f
    public static final Object whenStateAtLeast(y y0, Lifecycle.State lifecycle$State0, p p0, d d0) {
        return j.withContext(j0.getMain().getImmediate(), new p(y0, lifecycle$State0, p0, null) {
            final p $block;
            final Lifecycle.State $minState;
            final y $this_whenStateAtLeast;
            private Object L$0;
            int label;

            {
                this.$this_whenStateAtLeast = y0;
                this.$minState = lifecycle$State0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.lifecycle.PausingDispatcherKt.whenStateAtLeast.2(this.$this_whenStateAtLeast, this.$minState, this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.lifecycle.PausingDispatcherKt.whenStateAtLeast.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                z z1;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        N0 n00 = (N0)((V)this.L$0).getCoroutineContext().get(N0.Key);
                        if(n00 == null) {
                            throw new IllegalStateException("when[State] methods should have a parent job");
                        }
                        a0 a00 = new a0();
                        z z0 = new z(this.$this_whenStateAtLeast, this.$minState, a00.dispatchQueue, n00);
                        try {
                            this.L$0 = z0;
                            this.label = 1;
                            object0 = j.withContext(a00, this.$block, this);
                        }
                        catch(Throwable throwable0) {
                            z1 = z0;
                            z1.finish();
                            throw throwable0;
                        }
                        if(object0 == object1) {
                            return object1;
                        }
                        z1 = z0;
                        break;
                    }
                    case 1: {
                        z1 = (z)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            break;
                        }
                        catch(Throwable throwable0) {
                        }
                        z1.finish();
                        throw throwable0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                z1.finish();
                return object0;
            }
        }, d0);
    }
}

