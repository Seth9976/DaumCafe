package androidx.compose.foundation.gestures;

import U7.q;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public final class DefaultTransformableState implements d0 {
    public final q a;
    public final p b;
    public final MutatorMutex c;
    public final D0 d;

    public DefaultTransformableState(q q0) {
        super();
        this.a = q0;
        this.b = new p(this);
        this.c = new MutatorMutex();
        this.d = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    public final q getOnTransformation() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.gestures.d0
    public boolean isTransformInProgress() {
        return ((Boolean)this.d.getValue()).booleanValue();
    }

    @Override  // androidx.compose.foundation.gestures.d0
    public Object transform(MutatePriority mutatePriority0, U7.p p0, d d0) {
        Object object0 = W.coroutineScope(new U7.p(mutatePriority0, p0, null) {
            final U7.p $block;
            final MutatePriority $transformPriority;
            int label;

            {
                DefaultTransformableState.this = defaultTransformableState0;
                this.$transformPriority = mutatePriority0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.gestures.DefaultTransformableState.transform.2(DefaultTransformableState.this, this.$transformPriority, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.gestures.DefaultTransformableState.transform.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.gestures.DefaultTransformableState.transform.2.1 defaultTransformableState$transform$2$10 = new U7.p(this.$block, null) {
                            final U7.p $block;
                            private Object L$0;
                            int label;

                            {
                                DefaultTransformableState.this = defaultTransformableState0;
                                this.$block = p0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.gestures.DefaultTransformableState.transform.2.1(DefaultTransformableState.this, this.$block, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(c0 c00, d d0) {
                                return ((androidx.compose.foundation.gestures.DefaultTransformableState.transform.2.1)this.create(c00, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((c0)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        c0 c00 = (c0)this.L$0;
                                        DefaultTransformableState.this.d.setValue(O7.a.boxBoolean(true));
                                        try {
                                            this.label = 1;
                                            if(this.$block.invoke(c00, this) == object1) {
                                                return object1;
                                            label_9:
                                                r.throwOnFailure(object0);
                                            }
                                            break;
                                        }
                                        catch(Throwable throwable0) {
                                            DefaultTransformableState.this.d.setValue(O7.a.boxBoolean(false));
                                            throw throwable0;
                                        }
                                    }
                                    case 1: {
                                        goto label_9;
                                    }
                                    default: {
                                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                    }
                                }
                                DefaultTransformableState.this.d.setValue(O7.a.boxBoolean(false));
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return DefaultTransformableState.this.c.mutateWith(DefaultTransformableState.this.b, this.$transformPriority, defaultTransformableState$transform$2$10, this) == object1 ? object1 : L.INSTANCE;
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

