package androidx.compose.foundation.gestures;

import U7.a;
import U7.l;
import androidx.compose.animation.core.H0;
import androidx.compose.animation.core.I0;
import androidx.compose.animation.core.e;
import androidx.compose.animation.core.i;
import androidx.compose.runtime.MonotonicFrameClockKt;
import androidx.compose.ui.A;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.u;
import kotlin.r;

public final class UpdatableAnimationState {
    public static final int $stable = 0;
    @Deprecated
    public static final float VisibilityThreshold = 0.01f;
    public final I0 a;
    public long b;
    public i c;
    public boolean d;
    public float e;
    public static final e0 f;
    public static final i g;

    static {
        UpdatableAnimationState.f = new e0(null);
        UpdatableAnimationState.$stable = 8;
        UpdatableAnimationState.g = new i(0.0f);
    }

    public UpdatableAnimationState(e e0) {
        super();
        this.a = e0.vectorize(H0.getVectorConverter(u.INSTANCE));
        this.b = 0x8000000000000000L;
        this.c = UpdatableAnimationState.g;
    }

    public final Object animateToZero(l l0, a a0, d d0) {
        a a4;
        UpdatableAnimationState updatableAnimationState2;
        a a2;
        l l1;
        androidx.compose.foundation.gestures.UpdatableAnimationState.animateToZero.1 updatableAnimationState$animateToZero$11;
        UpdatableAnimationState updatableAnimationState0;
        float f1;
        androidx.compose.foundation.gestures.UpdatableAnimationState.animateToZero.1 updatableAnimationState$animateToZero$10;
        if(d0 instanceof androidx.compose.foundation.gestures.UpdatableAnimationState.animateToZero.1) {
            updatableAnimationState$animateToZero$10 = (androidx.compose.foundation.gestures.UpdatableAnimationState.animateToZero.1)d0;
            int v = updatableAnimationState$animateToZero$10.label;
            if((v & 0x80000000) == 0) {
                updatableAnimationState$animateToZero$10 = new ContinuationImpl(d0) {
                    float F$0;
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    int label;
                    Object result;

                    {
                        UpdatableAnimationState.this = updatableAnimationState0;
                        super(d0);
                    }

                    @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    public final Object invokeSuspend(Object object0) {
                        this.result = object0;
                        this.label |= 0x80000000;
                        return UpdatableAnimationState.this.animateToZero(null, null, this);
                    }
                };
            }
            else {
                updatableAnimationState$animateToZero$10.label = v ^ 0x80000000;
            }
        }
        else {
            updatableAnimationState$animateToZero$10 = new ContinuationImpl(d0) {
                float F$0;
                Object L$0;
                Object L$1;
                Object L$2;
                int label;
                Object result;

                {
                    UpdatableAnimationState.this = updatableAnimationState0;
                    super(d0);
                }

                @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                public final Object invokeSuspend(Object object0) {
                    this.result = object0;
                    this.label |= 0x80000000;
                    return UpdatableAnimationState.this.animateToZero(null, null, this);
                }
            };
        }
        Object object0 = updatableAnimationState$animateToZero$10.result;
        Object object1 = kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED();
        i i0 = UpdatableAnimationState.g;
        switch(updatableAnimationState$animateToZero$10.label) {
            case 0: {
                r.throwOnFailure(object0);
                if(this.d) {
                    throw new IllegalStateException("animateToZero called while previous animation is running");
                }
                A a1 = (A)updatableAnimationState$animateToZero$10.getContext().get(A.Key);
                float f = a1 == null ? 1.0f : a1.getScaleFactor();
                this.d = true;
                f1 = f;
                updatableAnimationState0 = this;
                updatableAnimationState$animateToZero$11 = updatableAnimationState$animateToZero$10;
                l1 = l0;
                a2 = a0;
                goto label_42;
            }
            case 1: {
                float f2 = updatableAnimationState$animateToZero$10.F$0;
                a a3 = (a)updatableAnimationState$animateToZero$10.L$2;
                l l2 = (l)updatableAnimationState$animateToZero$10.L$1;
                UpdatableAnimationState updatableAnimationState1 = (UpdatableAnimationState)updatableAnimationState$animateToZero$10.L$0;
                try {
                    r.throwOnFailure(object0);
                    l1 = l2;
                    f1 = f2;
                    updatableAnimationState0 = updatableAnimationState1;
                    updatableAnimationState$animateToZero$11 = updatableAnimationState$animateToZero$10;
                    a2 = a3;
                }
                catch(Throwable throwable0) {
                    updatableAnimationState2 = updatableAnimationState1;
                    updatableAnimationState2.b = 0x8000000000000000L;
                    updatableAnimationState2.c = i0;
                    updatableAnimationState2.d = false;
                    throw throwable0;
                }
                try {
                    while(true) {
                        a2.invoke();
                        if(f1 == 0.0f) {
                            break;
                        }
                    label_42:
                        if(UpdatableAnimationState.f.isZeroish(updatableAnimationState0.e)) {
                            break;
                        }
                        androidx.compose.foundation.gestures.UpdatableAnimationState.animateToZero.4 updatableAnimationState$animateToZero$40 = new l(f1, l1) {
                            final l $beforeFrame;
                            final float $durationScale;

                            {
                                UpdatableAnimationState.this = updatableAnimationState0;
                                this.$durationScale = f;
                                this.$beforeFrame = l0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Number)object0).longValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(long v) {
                                if(UpdatableAnimationState.this.b == 0x8000000000000000L) {
                                    UpdatableAnimationState.this.b = v;
                                }
                                i i0 = new i(UpdatableAnimationState.this.getValue());
                                long v1 = this.$durationScale == 0.0f ? UpdatableAnimationState.this.a.getDurationNanos(new i(UpdatableAnimationState.this.getValue()), UpdatableAnimationState.f.getZeroVector(), UpdatableAnimationState.this.c) : W7.d.roundToLong(((float)(v - UpdatableAnimationState.this.b)) / this.$durationScale);
                                float f = ((i)UpdatableAnimationState.this.a.getValueFromNanos(v1, i0, UpdatableAnimationState.f.getZeroVector(), UpdatableAnimationState.this.c)).getValue();
                                i i1 = (i)UpdatableAnimationState.this.a.getVelocityFromNanos(v1, i0, UpdatableAnimationState.f.getZeroVector(), UpdatableAnimationState.this.c);
                                UpdatableAnimationState.this.c = i1;
                                UpdatableAnimationState.this.b = v;
                                UpdatableAnimationState.this.setValue(f);
                                this.$beforeFrame.invoke(((float)(UpdatableAnimationState.this.getValue() - f)));
                            }
                        };
                        updatableAnimationState$animateToZero$11.L$0 = updatableAnimationState0;
                        updatableAnimationState$animateToZero$11.L$1 = l1;
                        updatableAnimationState$animateToZero$11.L$2 = a2;
                        updatableAnimationState$animateToZero$11.F$0 = f1;
                        updatableAnimationState$animateToZero$11.label = 1;
                        if(MonotonicFrameClockKt.withFrameNanos(updatableAnimationState$animateToZero$40, updatableAnimationState$animateToZero$11) != object1) {
                            continue;
                        }
                        return object1;
                    }
                    updatableAnimationState2 = updatableAnimationState0;
                }
                catch(Throwable throwable0) {
                    updatableAnimationState2 = updatableAnimationState0;
                    updatableAnimationState2.b = 0x8000000000000000L;
                    updatableAnimationState2.c = i0;
                    updatableAnimationState2.d = false;
                    throw throwable0;
                }
                try {
                    if(Math.abs(updatableAnimationState2.e) != 0.0f) {
                        androidx.compose.foundation.gestures.UpdatableAnimationState.animateToZero.5 updatableAnimationState$animateToZero$50 = new l(l1) {
                            final l $beforeFrame;

                            {
                                UpdatableAnimationState.this = updatableAnimationState0;
                                this.$beforeFrame = l0;
                                super(1);
                            }

                            @Override  // U7.l
                            public Object invoke(Object object0) {
                                this.invoke(((Number)object0).longValue());
                                return L.INSTANCE;
                            }

                            public final void invoke(long v) {
                                UpdatableAnimationState.this.setValue(0.0f);
                                this.$beforeFrame.invoke(UpdatableAnimationState.this.getValue());
                            }
                        };
                        updatableAnimationState$animateToZero$11.L$0 = updatableAnimationState2;
                        updatableAnimationState$animateToZero$11.L$1 = a2;
                        updatableAnimationState$animateToZero$11.L$2 = null;
                        updatableAnimationState$animateToZero$11.label = 2;
                        if(MonotonicFrameClockKt.withFrameNanos(updatableAnimationState$animateToZero$50, updatableAnimationState$animateToZero$11) == object1) {
                            return object1;
                        }
                        a4 = a2;
                        goto label_69;
                    }
                    updatableAnimationState2.b = 0x8000000000000000L;
                    updatableAnimationState2.c = i0;
                    updatableAnimationState2.d = false;
                    return L.INSTANCE;
                }
                catch(Throwable throwable0) {
                    updatableAnimationState2.b = 0x8000000000000000L;
                    updatableAnimationState2.c = i0;
                    updatableAnimationState2.d = false;
                    throw throwable0;
                }
            }
            case 2: {
                break;
            }
            default: {
                throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
            }
        }
        a4 = (a)updatableAnimationState$animateToZero$10.L$1;
        updatableAnimationState2 = (UpdatableAnimationState)updatableAnimationState$animateToZero$10.L$0;
        try {
            r.throwOnFailure(object0);
        label_69:
            a4.invoke();
            updatableAnimationState2.b = 0x8000000000000000L;
            updatableAnimationState2.c = i0;
            updatableAnimationState2.d = false;
            return L.INSTANCE;
        }
        catch(Throwable throwable0) {
        }
        updatableAnimationState2.b = 0x8000000000000000L;
        updatableAnimationState2.c = i0;
        updatableAnimationState2.d = false;
        throw throwable0;
    }

    public final float getValue() {
        return this.e;
    }

    public final void setValue(float f) {
        this.e = f;
    }
}

