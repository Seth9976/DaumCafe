package androidx.compose.animation.core;

import U7.l;
import androidx.compose.runtime.a2;

public final class s0 implements a2 {
    public final w0 b;
    public l c;
    public l d;
    public final t0 e;

    public s0(t0 t00, w0 w00, l l0, l l1) {
        this.e = t00;
        super();
        this.b = w00;
        this.c = l0;
        this.d = l1;
    }

    public final w0 getAnimation() {
        return this.b;
    }

    public final l getTargetValueByState() {
        return this.d;
    }

    public final l getTransitionSpec() {
        return this.c;
    }

    @Override  // androidx.compose.runtime.a2
    public Object getValue() {
        this.updateAnimationStates(this.e.d.getSegment());
        return this.b.getValue();
    }

    public final void setTargetValueByState(l l0) {
        this.d = l0;
    }

    public final void setTransitionSpec(l l0) {
        this.c = l0;
    }

    public final void updateAnimationStates(u0 u00) {
        Object object0 = this.d.invoke(u00.getTargetState());
        boolean z = this.e.d.isSeeking();
        w0 w00 = this.b;
        if(z) {
            w00.updateInitialAndTargetValue$animation_core_release(this.d.invoke(u00.getInitialState()), object0, ((H)this.c.invoke(u00)));
            return;
        }
        w00.updateTargetValue$animation_core_release(object0, ((H)this.c.invoke(u00)));
    }
}

