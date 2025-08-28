package androidx.compose.foundation.gestures;

import U7.l;
import U7.p;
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

public final class DefaultScrollableState implements S {
    public final l a;
    public final o b;
    public final MutatorMutex c;
    public final D0 d;
    public final D0 e;
    public final D0 f;

    public DefaultScrollableState(l l0) {
        super();
        this.a = l0;
        this.b = new o(this);
        this.c = new MutatorMutex();
        this.d = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.e = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.f = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
    }

    @Override  // androidx.compose.foundation.gestures.S
    public float dispatchRawDelta(float f) {
        return ((Number)this.a.invoke(f)).floatValue();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollBackward() {
        return S.super.getCanScrollBackward();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getCanScrollForward() {
        return S.super.getCanScrollForward();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledBackward() {
        return ((Boolean)this.f.getValue()).booleanValue();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean getLastScrolledForward() {
        return ((Boolean)this.e.getValue()).booleanValue();
    }

    public final l getOnDelta() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.gestures.S
    public boolean isScrollInProgress() {
        return ((Boolean)this.d.getValue()).booleanValue();
    }

    @Override  // androidx.compose.foundation.gestures.S
    public Object scroll(MutatePriority mutatePriority0, p p0, d d0) {
        Object object0 = W.coroutineScope(new p(mutatePriority0, p0, null) {
            final p $block;
            final MutatePriority $scrollPriority;
            int label;

            {
                DefaultScrollableState.this = defaultScrollableState0;
                this.$scrollPriority = mutatePriority0;
                this.$block = p0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.gestures.DefaultScrollableState.scroll.2(DefaultScrollableState.this, this.$scrollPriority, this.$block, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.gestures.DefaultScrollableState.scroll.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        androidx.compose.foundation.gestures.DefaultScrollableState.scroll.2.1 defaultScrollableState$scroll$2$10 = new p(this.$block, null) {
                            final p $block;
                            private Object L$0;
                            int label;

                            {
                                DefaultScrollableState.this = defaultScrollableState0;
                                this.$block = p0;
                                super(2, d0);
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final d create(Object object0, d d0) {
                                d d1 = new androidx.compose.foundation.gestures.DefaultScrollableState.scroll.2.1(DefaultScrollableState.this, this.$block, d0);
                                d1.L$0 = object0;
                                return d1;
                            }

                            public final Object invoke(J j0, d d0) {
                                return ((androidx.compose.foundation.gestures.DefaultScrollableState.scroll.2.1)this.create(j0, d0)).invokeSuspend(L.INSTANCE);
                            }

                            @Override  // U7.p
                            public Object invoke(Object object0, Object object1) {
                                return this.invoke(((J)object0), ((d)object1));
                            }

                            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object object0) {
                                Object object1 = a.getCOROUTINE_SUSPENDED();
                                switch(this.label) {
                                    case 0: {
                                        r.throwOnFailure(object0);
                                        J j0 = (J)this.L$0;
                                        DefaultScrollableState.this.d.setValue(O7.a.boxBoolean(true));
                                        try {
                                            this.label = 1;
                                            if(this.$block.invoke(j0, this) == object1) {
                                                return object1;
                                            label_9:
                                                r.throwOnFailure(object0);
                                            }
                                            break;
                                        }
                                        catch(Throwable throwable0) {
                                            DefaultScrollableState.this.d.setValue(O7.a.boxBoolean(false));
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
                                DefaultScrollableState.this.d.setValue(O7.a.boxBoolean(false));
                                return L.INSTANCE;
                            }
                        };
                        this.label = 1;
                        return DefaultScrollableState.this.c.mutateWith(DefaultScrollableState.this.b, this.$scrollPriority, defaultScrollableState$scroll$2$10, this) == object1 ? object1 : L.INSTANCE;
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

