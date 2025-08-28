package androidx.lifecycle;

import U7.p;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;
import kotlinx.coroutines.l;
import kotlinx.coroutines.s;
import kotlinx.coroutines.sync.b;

public final class RepeatOnLifecycleKt.repeatOnLifecycle.3.1.1.1 implements C {
    public final Lifecycle.Event b;
    public final Ref.ObjectRef c;
    public final V d;
    public final Lifecycle.Event e;
    public final s f;
    public final b g;
    public final p h;

    public RepeatOnLifecycleKt.repeatOnLifecycle.3.1.1.1(Lifecycle.Event lifecycle$Event0, Ref.ObjectRef ref$ObjectRef0, V v0, Lifecycle.Event lifecycle$Event1, s s0, b b0, p p0) {
        super();
        this.b = lifecycle$Event0;
        this.c = ref$ObjectRef0;
        this.d = v0;
        this.e = lifecycle$Event1;
        this.f = s0;
        this.g = b0;
        this.h = p0;
    }

    @Override  // androidx.lifecycle.C
    public final void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        A.checkNotNullParameter(f0, "<anonymous parameter 0>");
        A.checkNotNullParameter(lifecycle$Event0, "event");
        Ref.ObjectRef ref$ObjectRef0 = this.c;
        if(lifecycle$Event0 == this.b) {
            androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle.3.1.1.1.1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$10 = new p(this.h, null) {
                final p $block;
                final b $mutex;
                Object L$0;
                Object L$1;
                int label;

                {
                    this.$mutex = b0;
                    this.$block = p0;
                    super(2, d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final d create(Object object0, d d0) {
                    return new androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle.3.1.1.1.1(this.$mutex, this.$block, d0);
                }

                @Override  // U7.p
                public Object invoke(Object object0, Object object1) {
                    return this.invoke(((V)object0), ((d)object1));
                }

                public final Object invoke(V v0, d d0) {
                    return ((androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle.3.1.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    Throwable throwable1;
                    b b2;
                    p p0;
                    b b0;
                    Object object1 = a.getCOROUTINE_SUSPENDED();
                    switch(this.label) {
                        case 0: {
                            r.throwOnFailure(object0);
                            b0 = this.$mutex;
                            p0 = this.$block;
                            this.L$0 = b0;
                            this.L$1 = p0;
                            this.label = 1;
                            if(b0.lock(null, this) == object1) {
                                return object1;
                            }
                            goto label_15;
                        }
                        case 1: {
                            p0 = (p)this.L$1;
                            b b1 = (b)this.L$0;
                            r.throwOnFailure(object0);
                            b0 = b1;
                            try {
                            label_15:
                                androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle.3.1.1.1.1.1.1 repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$10 = new p(null) {
                                    final p $block;
                                    private Object L$0;
                                    int label;

                                    {
                                        this.$block = p0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        d d1 = new androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle.3.1.1.1.1.1.1(this.$block, d0);
                                        d1.L$0 = object0;
                                        return d1;
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((androidx.lifecycle.RepeatOnLifecycleKt.repeatOnLifecycle.3.1.1.1.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                this.label = 1;
                                                return this.$block.invoke(((V)this.L$0), this) == object1 ? object1 : L.INSTANCE;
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
                                this.L$0 = b0;
                                this.L$1 = null;
                                this.label = 2;
                                if(W.coroutineScope(repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$1$1$10, this) == object1) {
                                    return object1;
                                }
                            }
                            catch(Throwable throwable0) {
                                b2 = b0;
                                throwable1 = throwable0;
                                b2.unlock(null);
                                throw throwable1;
                            }
                            b2 = b0;
                            break;
                        }
                        case 2: {
                            b2 = (b)this.L$0;
                            try {
                                r.throwOnFailure(object0);
                                break;
                            }
                            catch(Throwable throwable1) {
                            }
                            b2.unlock(null);
                            throw throwable1;
                        }
                        default: {
                            throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                        }
                    }
                    b2.unlock(null);
                    return L.INSTANCE;
                }
            };
            ref$ObjectRef0.element = l.launch$default(this.d, null, null, repeatOnLifecycleKt$repeatOnLifecycle$3$1$1$1$10, 3, null);
            return;
        }
        if(lifecycle$Event0 == this.e) {
            N0 n00 = (N0)ref$ObjectRef0.element;
            if(n00 != null) {
                L0.cancel$default(n00, null, 1, null);
            }
            ref$ObjectRef0.element = null;
        }
        if(lifecycle$Event0 == Lifecycle.Event.ON_DESTROY) {
            this.f.resumeWith(L.INSTANCE);
        }
    }
}

