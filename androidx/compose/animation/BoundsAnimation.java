package androidx.compose.animation;

import androidx.compose.animation.core.H;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.t0;
import androidx.compose.animation.core.u0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import kotlin.jvm.internal.A;

public final class BoundsAnimation {
    public static final int $stable = 8;
    public final SharedTransitionScope a;
    public final Transition b;
    public final D0 c;
    public final D0 d;
    public H e;
    public final D0 f;

    public BoundsAnimation(SharedTransitionScope sharedTransitionScope0, Transition transition0, t0 t00, m m0) {
        super();
        this.a = sharedTransitionScope0;
        this.b = transition0;
        this.c = S1.mutableStateOf$default(t00, null, 2, null);
        this.d = S1.mutableStateOf$default(m0, null, 2, null);
        this.e = l.access$getDefaultBoundsAnimation$p();
        this.f = S1.mutableStateOf$default(null, null, 2, null);
    }

    public final void animate(O.l l0, O.l l1) {
        if(((SharedTransitionScopeImpl)this.a).isTransitionActive()) {
            if(this.getAnimationState() == null) {
                ((b0)(((m)this.d.getValue()))).getClass();
                this.e = SharedTransitionScopeKt.b;
            }
            this.setAnimationState(this.getAnimation().animate(new U7.l() {
                {
                    BoundsAnimation.this = boundsAnimation0;
                    super(1);
                }

                public final H invoke(u0 u00) {
                    return BoundsAnimation.this.getAnimationSpec();
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((u0)object0));
                }
            }, new U7.l(l1, l0) {
                final O.l $currentBounds;
                final O.l $targetBounds;

                {
                    BoundsAnimation.this = boundsAnimation0;
                    this.$targetBounds = l0;
                    this.$currentBounds = l1;
                    super(1);
                }

                public final O.l invoke(boolean z) {
                    return z == ((Boolean)BoundsAnimation.this.getTransition().getTargetState()).booleanValue() ? this.$targetBounds : this.$currentBounds;
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    return this.invoke(((Boolean)object0).booleanValue());
                }
            }));
        }
    }

    public final t0 getAnimation() {
        return (t0)this.c.getValue();
    }

    public final H getAnimationSpec() {
        return this.e;
    }

    public final a2 getAnimationState() {
        return (a2)this.f.getValue();
    }

    public final boolean getTarget() {
        return ((Boolean)this.b.getTargetState()).booleanValue();
    }

    public final Transition getTransition() {
        return this.b;
    }

    public final SharedTransitionScope getTransitionScope() {
        return this.a;
    }

    public final O.l getValue() {
        if(((SharedTransitionScopeImpl)this.a).isTransitionActive()) {
            a2 a20 = this.getAnimationState();
            return a20 == null ? null : ((O.l)a20.getValue());
        }
        return null;
    }

    public final boolean isRunning() {
        Transition transition0 = this.b;
        while(transition0.getParentTransition() != null) {
            transition0 = transition0.getParentTransition();
            A.checkNotNull(transition0);
        }
        return !A.areEqual(transition0.getCurrentState(), transition0.getTargetState());
    }

    public final void setAnimationSpec(H h0) {
        this.e = h0;
    }

    public final void setAnimationState(a2 a20) {
        this.f.setValue(a20);
    }

    public final void updateAnimation(t0 t00, m m0) {
        if(!A.areEqual(this.getAnimation(), t00)) {
            this.c.setValue(t00);
            this.setAnimationState(null);
            this.e = l.access$getDefaultBoundsAnimation$p();
        }
        this.d.setValue(m0);
    }
}

