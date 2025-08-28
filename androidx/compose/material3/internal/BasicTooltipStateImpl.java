package androidx.compose.material3.internal;

import O7.f;
import U7.l;
import U7.p;
import androidx.compose.animation.core.b0;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import androidx.compose.material3.S2;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;

public final class BasicTooltipStateImpl implements S2 {
    public final boolean a;
    public final MutatorMutex b;
    public final D0 c;
    public final b0 d;
    public r e;

    public BasicTooltipStateImpl(boolean z, boolean z1, MutatorMutex mutatorMutex0) {
        super();
        this.a = z1;
        this.b = mutatorMutex0;
        this.c = S1.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
        this.d = new b0(Boolean.FALSE);
    }

    @Override  // androidx.compose.material3.S2
    public void dismiss() {
        this.setVisible(false);
    }

    @Override  // androidx.compose.material3.S2
    public b0 getTransition() {
        return this.d;
    }

    @Override  // androidx.compose.material3.S2
    public boolean isPersistent() {
        return this.a;
    }

    @Override  // androidx.compose.material3.S2
    public boolean isVisible() {
        return ((Boolean)this.c.getValue()).booleanValue();
    }

    @Override  // androidx.compose.material3.S2
    public void onDispose() {
        r r0 = this.e;
        if(r0 != null) {
            q.cancel$default(r0, null, 1, null);
        }
    }

    public void setVisible(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }

    @Override  // androidx.compose.material3.S2
    public Object show(MutatePriority mutatePriority0, d d0) {
        androidx.compose.material3.internal.BasicTooltipStateImpl.show.2 basicTooltipStateImpl$show$20 = new l(new l(null) {
            Object L$0;
            int label;

            {
                BasicTooltipStateImpl.this = basicTooltipStateImpl0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.compose.material3.internal.BasicTooltipStateImpl.show.cancellableShow.1(BasicTooltipStateImpl.this, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.compose.material3.internal.BasicTooltipStateImpl.show.cancellableShow.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.L$0 = BasicTooltipStateImpl.this;
                        this.label = 1;
                        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                        s0.initCancellability();
                        BasicTooltipStateImpl.this.setVisible(true);
                        BasicTooltipStateImpl.this.e = s0;
                        Object object2 = s0.getResult();
                        if(object2 == a.getCOROUTINE_SUSPENDED()) {
                            f.probeCoroutineSuspended(this);
                        }
                        return object2 == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        BasicTooltipStateImpl basicTooltipStateImpl0 = (BasicTooltipStateImpl)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, null) {
            final l $cancellableShow;
            int label;

            {
                BasicTooltipStateImpl.this = basicTooltipStateImpl0;
                this.$cancellableShow = l0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.compose.material3.internal.BasicTooltipStateImpl.show.2(BasicTooltipStateImpl.this, this.$cancellableShow, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.compose.material3.internal.BasicTooltipStateImpl.show.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        try {
                            if(BasicTooltipStateImpl.this.isPersistent()) {
                                this.label = 1;
                                if(this.$cancellableShow.invoke(this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                androidx.compose.material3.internal.BasicTooltipStateImpl.show.2.1 basicTooltipStateImpl$show$2$10 = new p(null) {
                                    final l $cancellableShow;
                                    int label;

                                    {
                                        this.$cancellableShow = l0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new androidx.compose.material3.internal.BasicTooltipStateImpl.show.2.1(this.$cancellableShow, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((androidx.compose.material3.internal.BasicTooltipStateImpl.show.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                kotlin.r.throwOnFailure(object0);
                                                this.label = 1;
                                                return this.$cancellableShow.invoke(this) == object1 ? object1 : L.INSTANCE;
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
                                };
                                this.label = 2;
                                if(TimeoutKt.withTimeout(1500L, basicTooltipStateImpl$show$2$10, this) == object1) {
                                    return object1;
                                label_12:
                                    kotlin.r.throwOnFailure(object0);
                                }
                            }
                            break;
                        }
                        catch(Throwable throwable0) {
                            BasicTooltipStateImpl.this.setVisible(false);
                            throw throwable0;
                        }
                    }
                    case 1: 
                    case 2: {
                        goto label_12;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                BasicTooltipStateImpl.this.setVisible(false);
                return L.INSTANCE;
            }
        };
        Object object0 = this.b.mutate(mutatePriority0, basicTooltipStateImpl$show$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

