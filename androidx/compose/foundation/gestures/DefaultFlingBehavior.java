package androidx.compose.foundation.gestures;

import U7.l;
import U7.p;
import androidx.compose.animation.core.SuspendAnimationKt;
import androidx.compose.animation.core.g;
import androidx.compose.animation.core.h;
import androidx.compose.animation.core.z;
import androidx.compose.ui.A;
import java.util.concurrent.CancellationException;
import kotlin.L;
import kotlin.coroutines.d;
import kotlin.coroutines.intrinsics.a;
import kotlin.jvm.internal.Ref.FloatRef;
import kotlin.jvm.internal.s;
import kotlin.r;
import kotlinx.coroutines.V;
import kotlinx.coroutines.j;

public final class DefaultFlingBehavior implements E {
    public static final int $stable;
    public z a;
    public final A b;
    public int c;

    public DefaultFlingBehavior(z z0, A a0) {
        super();
        this.a = z0;
        this.b = a0;
    }

    public DefaultFlingBehavior(z z0, A a0, int v, s s0) {
        if((v & 2) != 0) {
            a0 = Q.getDefaultScrollMotionDurationScale();
        }
        this(z0, a0);
    }

    public final z getFlingDecay() {
        return this.a;
    }

    public final int getLastAnimationCycleCount() {
        return this.c;
    }

    @Override  // androidx.compose.foundation.gestures.E
    public Object performFling(J j0, float f, d d0) {
        this.c = 0;
        androidx.compose.foundation.gestures.DefaultFlingBehavior.performFling.2 defaultFlingBehavior$performFling$20 = new p(this, j0, null) {
            final float $initialVelocity;
            final J $this_performFling;
            Object L$0;
            Object L$1;
            int label;

            {
                this.$initialVelocity = f;
                DefaultFlingBehavior.this = defaultFlingBehavior0;
                this.$this_performFling = j0;
                super(2, d0);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final d create(Object object0, d d0) {
                return new androidx.compose.foundation.gestures.DefaultFlingBehavior.performFling.2(this.$initialVelocity, DefaultFlingBehavior.this, this.$this_performFling, d0);
            }

            @Override  // U7.p
            public Object invoke(Object object0, Object object1) {
                return this.invoke(((V)object0), ((d)object1));
            }

            public final Object invoke(V v0, d d0) {
                return ((androidx.compose.foundation.gestures.DefaultFlingBehavior.performFling.2)this.create(v0, d0)).invokeSuspend(L.INSTANCE);
            }

            @Override  // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object object0) {
                g g1;
                Ref.FloatRef ref$FloatRef2;
                Object object1 = a.getCOROUTINE_SUSPENDED();
                switch(this.label) {
                    case 0: {
                        r.throwOnFailure(object0);
                        if(Math.abs(this.$initialVelocity) > 1.0f) {
                            Ref.FloatRef ref$FloatRef0 = new Ref.FloatRef();
                            ref$FloatRef0.element = this.$initialVelocity;
                            Ref.FloatRef ref$FloatRef1 = new Ref.FloatRef();
                            g g0 = h.AnimationState$default(0.0f, this.$initialVelocity, 0L, 0L, false, 28, null);
                            try {
                                androidx.compose.foundation.gestures.DefaultFlingBehavior.performFling.2.1 defaultFlingBehavior$performFling$2$10 = new l(this.$this_performFling, ref$FloatRef0, DefaultFlingBehavior.this) {
                                    final Ref.FloatRef $lastValue;
                                    final J $this_performFling;
                                    final Ref.FloatRef $velocityLeft;

                                    {
                                        this.$lastValue = ref$FloatRef0;
                                        this.$this_performFling = j0;
                                        this.$velocityLeft = ref$FloatRef1;
                                        DefaultFlingBehavior.this = defaultFlingBehavior0;
                                        super(1);
                                    }

                                    @Override  // U7.l
                                    public Object invoke(Object object0) {
                                        this.invoke(((androidx.compose.animation.core.d)object0));
                                        return L.INSTANCE;
                                    }

                                    public final void invoke(androidx.compose.animation.core.d d0) {
                                        float f = ((Number)d0.getValue()).floatValue() - this.$lastValue.element;
                                        float f1 = this.$this_performFling.scrollBy(f);
                                        this.$lastValue.element = ((Number)d0.getValue()).floatValue();
                                        this.$velocityLeft.element = ((Number)d0.getVelocity()).floatValue();
                                        if(Math.abs(f - f1) > 0.5f) {
                                            d0.cancelAnimation();
                                        }
                                        DefaultFlingBehavior.this.setLastAnimationCycleCount(DefaultFlingBehavior.this.getLastAnimationCycleCount() + 1);
                                    }
                                };
                                this.L$0 = ref$FloatRef0;
                                this.L$1 = g0;
                                this.label = 1;
                                if(SuspendAnimationKt.animateDecay$default(g0, DefaultFlingBehavior.this.getFlingDecay(), false, defaultFlingBehavior$performFling$2$10, this, 2, null) == object1) {
                                    return object1;
                                }
                            }
                            catch(CancellationException unused_ex) {
                                ref$FloatRef2 = ref$FloatRef0;
                                g1 = g0;
                                ref$FloatRef2.element = ((Number)g1.getVelocity()).floatValue();
                                return O7.a.boxFloat(ref$FloatRef2.element);
                            }
                            return O7.a.boxFloat(ref$FloatRef0.element);
                        }
                        return O7.a.boxFloat(this.$initialVelocity);
                    }
                    case 1: {
                        g1 = (g)this.L$1;
                        ref$FloatRef2 = (Ref.FloatRef)this.L$0;
                        try {
                            r.throwOnFailure(object0);
                            return O7.a.boxFloat(ref$FloatRef2.element);
                        }
                        catch(CancellationException unused_ex) {
                        }
                        ref$FloatRef2.element = ((Number)g1.getVelocity()).floatValue();
                        return O7.a.boxFloat(ref$FloatRef2.element);
                    }
                    default: {
                        throw new IllegalStateException("call to \'resume\' before \'invoke\' with coroutine");
                    }
                }
            }
        };
        return j.withContext(this.b, defaultFlingBehavior$performFling$20, d0);
    }

    public final void setFlingDecay(z z0) {
        this.a = z0;
    }

    public final void setLastAnimationCycleCount(int v) {
        this.c = v;
    }
}

