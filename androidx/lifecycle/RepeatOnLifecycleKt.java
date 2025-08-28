package androidx.lifecycle;

import O7.f;
import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.c1;
import kotlinx.coroutines.j0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.s;
import kotlinx.coroutines.sync.MutexKt;
import kotlinx.coroutines.sync.b;

public abstract class RepeatOnLifecycleKt {
    public static final Object repeatOnLifecycle(F f0, Lifecycle.State lifecycle$State0, p p0, d d0) {
        Object object0 = RepeatOnLifecycleKt.repeatOnLifecycle(f0.getLifecycle(), lifecycle$State0, p0, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static final Object repeatOnLifecycle(y y0, Lifecycle.State lifecycle$State0, p p0, d d0) {
        if(lifecycle$State0 == Lifecycle.State.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.");
        }
        if(y0.getCurrentState() == Lifecycle.State.DESTROYED) {
            return L.INSTANCE;
        }
        Object object0 = W.coroutineScope(new p(y0, lifecycle$State0, p0, null) {
            final p $block;
            final Lifecycle.State $state;
            final y $this_repeatOnLifecycle;
            private Object L$0;
            int label;

            {
                this.$this_repeatOnLifecycle = y0;
                this.$state = lifecycle$State0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle.3(this.$this_repeatOnLifecycle, this.$state, this.$block, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle.3)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        c1 c10 = j0.getMain().getImmediate();
                        androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle.3.1 repeatOnLifecycleKt$repeatOnLifecycle$3$10 = new p(this.$state, v0, this.$block, null) {
                            final V $$this$coroutineScope;
                            final p $block;
                            final Lifecycle.State $state;
                            final y $this_repeatOnLifecycle;
                            Object L$0;
                            Object L$1;
                            Object L$2;
                            Object L$3;
                            Object L$4;
                            Object L$5;
                            int label;

                            {
                                this.$this_repeatOnLifecycle = y0;
                                this.$state = lifecycle$State0;
                                this.$$this$coroutineScope = v0;
                                this.$block = p0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                return new androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle.3.1(this.$this_repeatOnLifecycle, this.$state, this.$$this$coroutineScope, this.$block, d0);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((V)object0), ((d)object1));
                            }

                            public final Object invoke(V v0, d d0) {
                                return ((androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle.3.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Ref.ObjectRef ref$ObjectRef3;
                                Ref.ObjectRef ref$ObjectRef2;
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        if(this.$this_repeatOnLifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                                            return L.INSTANCE;
                                        }
                                        Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
                                        Ref.ObjectRef ref$ObjectRef1 = new Ref.ObjectRef();
                                        try {
                                            this.L$0 = ref$ObjectRef0;
                                            this.L$1 = ref$ObjectRef1;
                                            this.L$2 = this.$state;
                                            this.L$3 = this.$this_repeatOnLifecycle;
                                            this.L$4 = this.$$this$coroutineScope;
                                            this.L$5 = this.$block;
                                            this.label = 1;
                                            s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                                            s0.initCancellability();
                                            Lifecycle.Event lifecycle$Event0 = Lifecycle.Event.Companion.upTo(this.$state);
                                            Lifecycle.Event lifecycle$Event1 = Lifecycle.Event.Companion.downFrom(this.$state);
                                            b b0 = MutexKt.Mutex$default(false, 1, null);
                                            RepeatOnLifecycleKt.repeatOnLifecycle.3.1.1.1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$10 = new RepeatOnLifecycleKt.repeatOnLifecycle.3.1.1.1(lifecycle$Event0, ref$ObjectRef0, this.$$this$coroutineScope, lifecycle$Event1, s0, b0, this.$block);
                                            ref$ObjectRef1.element = repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$10;
                                            A.checkNotNull(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$10, "null cannot be cast to non-null type androidx.lifecycle.LifecycleEventObserver");
                                            this.$this_repeatOnLifecycle.addObserver(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$10);
                                            Object object2 = s0.getResult();
                                            if(object2 == a.getCOROUTINE_SUSPENDED()) {
                                                f.probeCoroutineSuspended(this);
                                            }
                                        }
                                        catch(Throwable throwable0) {
                                            ref$ObjectRef2 = ref$ObjectRef0;
                                            ref$ObjectRef3 = ref$ObjectRef1;
                                            goto label_46;
                                        }
                                        if(object2 == object1) {
                                            return object1;
                                        }
                                        ref$ObjectRef2 = ref$ObjectRef0;
                                        ref$ObjectRef3 = ref$ObjectRef1;
                                        break;
                                    }
                                    case 1: {
                                        p p0 = (p)this.L$5;
                                        V v0 = (V)this.L$4;
                                        y y0 = (y)this.L$3;
                                        Lifecycle.State lifecycle$State0 = (Lifecycle.State)this.L$2;
                                        ref$ObjectRef3 = (Ref.ObjectRef)this.L$1;
                                        ref$ObjectRef2 = (Ref.ObjectRef)this.L$0;
                                        try {
                                            r.throwOnFailure(object0);
                                            break;
                                        }
                                        catch(Throwable throwable0) {
                                        }
                                    label_46:
                                        N0 n00 = (N0)ref$ObjectRef2.element;
                                        if(n00 != null) {
                                            L0.cancel$default(n00, null, 1, null);
                                        }
                                        C c0 = (C)ref$ObjectRef3.element;
                                        if(c0 != null) {
                                            this.$this_repeatOnLifecycle.removeObserver(c0);
                                        }
                                        throw throwable0;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                N0 n01 = (N0)ref$ObjectRef2.element;
                                if(n01 != null) {
                                    L0.cancel$default(n01, null, 1, null);
                                }
                                C c1 = (C)ref$ObjectRef3.element;
                                if(c1 != null) {
                                    this.$this_repeatOnLifecycle.removeObserver(c1);
                                }
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return j.withContext(c10, repeatOnLifecycleKt$repeatOnLifecycle$3$10, this) == object1 ? object1 : L.INSTANCE;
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
        }, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

