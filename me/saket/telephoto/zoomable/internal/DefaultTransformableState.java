package me.saket.telephoto.zoomable.internal;

import U7.p;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.V;
import kotlinx.coroutines.W;

public final class DefaultTransformableState implements r {
    public final U7.r a;
    public final a b;
    public final MutatorMutex c;
    public final D0 d;

    public DefaultTransformableState(U7.r r0) {
        A.checkNotNullParameter(r0, "onTransformation");
        super();
        this.a = r0;
        this.b = new a(this);
        this.c = new MutatorMutex();
        this.d = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    public final U7.r getOnTransformation() {
        return this.a;
    }

    @Override  // me.saket.telephoto.zoomable.internal.r
    public boolean isTransformInProgress() {
        return ((Boolean)this.d.getValue()).booleanValue();
    }

    @Override  // me.saket.telephoto.zoomable.internal.r
    public Object transform(MutatePriority mutatePriority0, p p0, d d0) {
        Object object0 = W.coroutineScope(new p(mutatePriority0, p0, null) {
            final p $block;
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
                return new me.saket.telephoto.zoomable.internal.DefaultTransformableState.transform.2(DefaultTransformableState.this, this.$transformPriority, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((me.saket.telephoto.zoomable.internal.DefaultTransformableState.transform.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        me.saket.telephoto.zoomable.internal.DefaultTransformableState.transform.2.1 defaultTransformableState$transform$2$10 = new p(this.$block, null) {
                            final p $block;
                            private Object L$0;
                            int label;

                            {
                                DefaultTransformableState.this = defaultTransformableState0;
                                this.$block = p0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new me.saket.telephoto.zoomable.internal.DefaultTransformableState.transform.2.1(DefaultTransformableState.this, this.$block, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((q)object0), ((d)object1));
                            }

                            public final Object invoke(q q0, d d0) {
                                return ((me.saket.telephoto.zoomable.internal.DefaultTransformableState.transform.2.1)this.create(q0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        kotlin.r.throwOnFailure(object0);
                                        q q0 = (q)this.L$0;
                                        DefaultTransformableState.this.d.setValue(O7.a.boxBoolean(true));
                                        try {
                                            this.label = 1;
                                            if(this.$block.invoke(q0, this) == object1) {
                                                return object1;
                                            label_9:
                                                kotlin.r.throwOnFailure(object0);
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
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

