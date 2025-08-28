package androidx.compose.material3;

import O7.f;
import U7.l;
import U7.p;
import androidx.compose.animation.core.b0;
import androidx.compose.foundation.MutatePriority;
import androidx.compose.foundation.MutatorMutex;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.a;
import kotlinx.coroutines.TimeoutKt;
import kotlinx.coroutines.V;
import kotlinx.coroutines.q;
import kotlinx.coroutines.r;
import kotlinx.coroutines.s;

public final class TooltipStateImpl implements S2 {
    public final boolean a;
    public final MutatorMutex b;
    public final b0 c;
    public r d;

    public TooltipStateImpl(boolean z, boolean z1, MutatorMutex mutatorMutex0) {
        super();
        this.a = z1;
        this.b = mutatorMutex0;
        this.c = new b0(Boolean.valueOf(z));
    }

    @Override  // androidx.compose.material3.S2
    public void dismiss() {
        this.getTransition().setTargetState(Boolean.FALSE);
    }

    @Override  // androidx.compose.material3.S2
    public b0 getTransition() {
        return this.c;
    }

    @Override  // androidx.compose.material3.S2
    public boolean isPersistent() {
        return this.a;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.material3.S2
    public boolean isVisible() {
        return ((Boolean)this.getTransition().getCurrentState()).booleanValue() || ((Boolean)this.getTransition().getTargetState()).booleanValue();
    }

    @Override  // androidx.compose.material3.S2
    public void onDispose() {
        r r0 = this.d;
        if(r0 != null) {
            q.cancel$default(r0, null, 1, null);
        }
    }

    @Override  // androidx.compose.material3.S2
    public Object show(MutatePriority mutatePriority0, d d0) {
        androidx.compose.material3.TooltipStateImpl.show.2 tooltipStateImpl$show$20 = new l(new l(null) {
            Object L$0;
            int label;

            {
                TooltipStateImpl.this = tooltipStateImpl0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.compose.material3.TooltipStateImpl.show.cancellableShow.1(TooltipStateImpl.this, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.compose.material3.TooltipStateImpl.show.cancellableShow.1)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        this.L$0 = TooltipStateImpl.this;
                        this.label = 1;
                        s s0 = new s(IntrinsicsKt__IntrinsicsJvmKt.intercepted(this), 1);
                        s0.initCancellability();
                        TooltipStateImpl.this.getTransition().setTargetState(O7.a.boxBoolean(true));
                        TooltipStateImpl.this.d = s0;
                        Object object2 = s0.getResult();
                        if(object2 == a.getCOROUTINE_SUSPENDED()) {
                            f.probeCoroutineSuspended(this);
                        }
                        return object2 == object1 ? object1 : L.INSTANCE;
                    }
                    case 1: {
                        TooltipStateImpl tooltipStateImpl0 = (TooltipStateImpl)this.L$0;
                        kotlin.r.throwOnFailure(object0);
                        return L.INSTANCE;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        }, mutatePriority0, null) {
            final l $cancellableShow;
            final MutatePriority $mutatePriority;
            int label;

            {
                TooltipStateImpl.this = tooltipStateImpl0;
                this.$cancellableShow = l0;
                this.$mutatePriority = mutatePriority0;
                super(1, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(d d0) {
                return new androidx.compose.material3.TooltipStateImpl.show.2(TooltipStateImpl.this, this.$cancellableShow, this.$mutatePriority, d0);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((d)object0));
            }

            public final Object invoke(d d0) {
                return ((androidx.compose.material3.TooltipStateImpl.show.2)this.create(d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        kotlin.r.throwOnFailure(object0);
                        try {
                            if(TooltipStateImpl.this.isPersistent()) {
                                this.label = 1;
                                if(this.$cancellableShow.invoke(this) == object1) {
                                    return object1;
                                }
                            }
                            else {
                                androidx.compose.material3.TooltipStateImpl.show.2.1 tooltipStateImpl$show$2$10 = new p(null) {
                                    final l $cancellableShow;
                                    int label;

                                    {
                                        this.$cancellableShow = l0;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new androidx.compose.material3.TooltipStateImpl.show.2.1(this.$cancellableShow, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((androidx.compose.material3.TooltipStateImpl.show.2.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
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
                                if(TimeoutKt.withTimeout(1500L, tooltipStateImpl$show$2$10, this) == object1) {
                                    return object1;
                                label_12:
                                    kotlin.r.throwOnFailure(object0);
                                }
                            }
                            break;
                        }
                        catch(Throwable throwable0) {
                            goto label_15;
                        }
                    }
                    case 1: 
                    case 2: {
                        goto label_12;
                    label_15:
                        if(this.$mutatePriority != MutatePriority.PreventUserInput) {
                            TooltipStateImpl.this.dismiss();
                        }
                        throw throwable0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(this.$mutatePriority != MutatePriority.PreventUserInput) {
                    TooltipStateImpl.this.dismiss();
                }
                return L.INSTANCE;
            }
        };
        Object object0 = this.b.mutate(mutatePriority0, tooltipStateImpl$show$20, d0);
        return object0 == a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }
}

