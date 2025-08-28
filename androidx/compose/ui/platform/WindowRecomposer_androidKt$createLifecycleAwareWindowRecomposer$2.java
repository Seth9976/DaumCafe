package androidx.compose.ui.platform;

import U7.p;
import android.view.View;
import androidx.compose.runtime.PausableMonotonicFrameClock;
import androidx.compose.runtime.Recomposer;
import androidx.lifecycle.C;
import androidx.lifecycle.F;
import androidx.lifecycle.Lifecycle.Event;
import kotlin.KotlinNothingValueException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.r;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.V;
import kotlinx.coroutines.flow.e0;
import kotlinx.coroutines.l;

public final class WindowRecomposer_androidKt.createLifecycleAwareWindowRecomposer.2 implements C {
    public final V b;
    public final PausableMonotonicFrameClock c;
    public final Recomposer d;
    public final Ref.ObjectRef e;
    public final View f;

    public WindowRecomposer_androidKt.createLifecycleAwareWindowRecomposer.2(V v0, PausableMonotonicFrameClock pausableMonotonicFrameClock0, Recomposer recomposer0, Ref.ObjectRef ref$ObjectRef0, View view0) {
        super();
        this.b = v0;
        this.c = pausableMonotonicFrameClock0;
        this.d = recomposer0;
        this.e = ref$ObjectRef0;
        this.f = view0;
    }

    @Override  // androidx.lifecycle.C
    public void onStateChanged(F f0, Lifecycle.Event lifecycle$Event0) {
        int v = a2.$EnumSwitchMapping$0[lifecycle$Event0.ordinal()];
        if(v != 1) {
            Recomposer recomposer0 = this.d;
            switch(v) {
                case 2: {
                    PausableMonotonicFrameClock pausableMonotonicFrameClock0 = this.c;
                    if(pausableMonotonicFrameClock0 != null) {
                        pausableMonotonicFrameClock0.resume();
                    }
                    recomposer0.resumeCompositionFrameClock();
                    return;
                }
                case 3: {
                    recomposer0.pauseCompositionFrameClock();
                    return;
                }
                case 4: {
                    recomposer0.cancel();
                    return;
                }
                default: {
                    return;
                }
            }
        }
        androidx.compose.ui.platform.WindowRecomposer_androidKt.createLifecycleAwareWindowRecomposer.2.onStateChanged.1 windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$10 = new p(this.d, f0, this, this.f, null) {
            final Recomposer $recomposer;
            final WindowRecomposer_androidKt.createLifecycleAwareWindowRecomposer.2 $self;
            final F $source;
            final Ref.ObjectRef $systemDurationScaleSettingConsumer;
            final View $this_createLifecycleAwareWindowRecomposer;
            private Object L$0;
            int label;

            {
                this.$systemDurationScaleSettingConsumer = ref$ObjectRef0;
                this.$recomposer = recomposer0;
                this.$source = f0;
                this.$self = windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$20;
                this.$this_createLifecycleAwareWindowRecomposer = view0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                d d1 = new androidx.compose.ui.platform.WindowRecomposer_androidKt.createLifecycleAwareWindowRecomposer.2.onStateChanged.1(this.$systemDurationScaleSettingConsumer, this.$recomposer, this.$source, this.$self, this.$this_createLifecycleAwareWindowRecomposer, d0);
                d1.L$0 = object0;
                return d1;
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.ui.platform.WindowRecomposer_androidKt.createLifecycleAwareWindowRecomposer.2.onStateChanged.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                N0 n01;
                N0 n00;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        V v0 = (V)this.L$0;
                        try {
                            S0 s00 = (S0)this.$systemDurationScaleSettingConsumer.element;
                            if(s00 == null) {
                                n00 = null;
                            }
                            else {
                                e0 e00 = d2.access$getAnimationScaleFlowFor(this.$this_createLifecycleAwareWindowRecomposer.getContext().getApplicationContext());
                                s00.setScaleFactor(((Number)e00.getValue()).floatValue());
                                n00 = l.launch$default(v0, null, null, new p(s00, null) {
                                    final e0 $durationScaleStateFlow;
                                    final S0 $it;
                                    int label;

                                    {
                                        this.$durationScaleStateFlow = e00;
                                        this.$it = s00;
                                        super(2, d0);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final d create(Object object0, d d0) {
                                        return new androidx.compose.ui.platform.WindowRecomposer_androidKt.createLifecycleAwareWindowRecomposer.2.onStateChanged.1.1.1(this.$durationScaleStateFlow, this.$it, d0);
                                    }

                                    @Override  // U7.p
                                    public Object invoke(Object object0, Object object1) {
                                        return this.invoke(((V)object0), ((d)object1));
                                    }

                                    public final Object invoke(V v0, d d0) {
                                        return ((androidx.compose.ui.platform.WindowRecomposer_androidKt.createLifecycleAwareWindowRecomposer.2.onStateChanged.1.1.1)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
                                    }

                                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                                    public final Object invokeSuspend(Object object0) {
                                        Object object1 = a.getCOROUTINE_SUSPENDED();
                                        switch(this.label) {
                                            case 0: {
                                                r.throwOnFailure(object0);
                                                b2 b20 = new b2(this.$it);
                                                this.label = 1;
                                                if(this.$durationScaleStateFlow.collect(b20, this) == object1) {
                                                    return object1;
                                                }
                                                break;
                                            }
                                            case 1: {
                                                r.throwOnFailure(object0);
                                                break;
                                            }
                                            default: {
                                                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                                            }
                                        }
                                        throw new KotlinNothingValueException();
                                    }
                                }, 3, null);
                            }
                        }
                        catch(Throwable throwable0) {
                            n01 = null;
                            goto label_31;
                        }
                        try {
                            this.L$0 = n00;
                            this.label = 1;
                            if(this.$recomposer.runRecomposeAndApplyChanges(this) == object1) {
                                return object1;
                            }
                        }
                        catch(Throwable throwable1) {
                            n01 = n00;
                            throwable0 = throwable1;
                            goto label_31;
                        }
                        n01 = n00;
                        break;
                    }
                    case 1: {
                        n01 = (N0)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            break;
                        }
                        catch(Throwable throwable0) {
                        }
                    label_31:
                        if(n01 != null) {
                            L0.cancel$default(n01, null, 1, null);
                        }
                        this.$source.getLifecycle().removeObserver(this.$self);
                        throw throwable0;
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
                if(n01 != null) {
                    L0.cancel$default(n01, null, 1, null);
                }
                this.$source.getLifecycle().removeObserver(this.$self);
                return L.INSTANCE;
            }
        };
        l.launch$default(this.b, null, CoroutineStart.UNDISPATCHED, windowRecomposer_androidKt$createLifecycleAwareWindowRecomposer$2$onStateChanged$10, 1, null);
    }
}

