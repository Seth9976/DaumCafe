package androidx.compose.animation.core;

import U7.l;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;

public final class t0 {
    public final F0 a;
    public final String b;
    public final D0 c;
    public final Transition d;

    public t0(Transition transition0, F0 f00, String s) {
        this.d = transition0;
        super();
        this.a = f00;
        this.b = s;
        this.c = S1.mutableStateOf$default(null, null, 2, null);
    }

    public final a2 animate(l l0, l l1) {
        a2 a20 = this.getData$animation_core_release();
        Transition transition0 = this.d;
        if(a20 == null) {
            Object object0 = l1.invoke(this.d.getCurrentState());
            Object object1 = l1.invoke(transition0.getCurrentState());
            m m0 = h.createZeroVectorFrom(this.a, object1);
            a20 = new s0(this, new w0(this.d, object0, m0, this.a, this.b), l0, l1);
            this.setData$animation_core_release(((s0)a20));
            transition0.addAnimation$animation_core_release(((s0)a20).getAnimation());
        }
        ((s0)a20).setTargetValueByState(l1);
        ((s0)a20).setTransitionSpec(l0);
        ((s0)a20).updateAnimationStates(transition0.getSegment());
        return a20;
    }

    public final s0 getData$animation_core_release() {
        return (s0)this.c.getValue();
    }

    public final String getLabel() {
        return this.b;
    }

    public final F0 getTypeConverter() {
        return this.a;
    }

    public final void setData$animation_core_release(s0 s00) {
        this.c.setValue(s00);
    }

    public final void setupSeeking$animation_core_release() {
        s0 s00 = this.getData$animation_core_release();
        if(s00 != null) {
            s00.getAnimation().updateInitialAndTargetValue$animation_core_release(s00.getTargetValueByState().invoke(this.d.getSegment().getInitialState()), s00.getTargetValueByState().invoke(this.d.getSegment().getTargetState()), ((H)s00.getTransitionSpec().invoke(this.d.getSegment())));
        }
    }
}

