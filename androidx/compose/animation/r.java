package androidx.compose.animation;

import U7.l;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.t0;
import androidx.compose.runtime.a2;
import androidx.compose.ui.graphics.J1;

public final class r implements G {
    public final t0 a;
    public final t0 b;
    public final Transition c;
    public final x d;
    public final A e;
    public final t0 f;

    public r(t0 t00, t0 t01, Transition transition0, x x0, A a0, t0 t02) {
        super();
        this.a = t00;
        this.b = t01;
        this.c = transition0;
        this.d = x0;
        this.e = a0;
        this.f = t02;
    }

    @Override  // androidx.compose.animation.G
    public final l init() {
        J1 j10;
        x x0 = this.d;
        A a0 = this.e;
        a2 a20 = null;
        a2 a21 = this.a == null ? null : this.a.animate(new EnterExitTransitionKt.createGraphicsLayerBlock.1.1.alpha.1(x0, a0), new EnterExitTransitionKt.createGraphicsLayerBlock.1.1.alpha.2(x0, a0));
        a2 a22 = this.b == null ? null : this.b.animate(new EnterExitTransitionKt.createGraphicsLayerBlock.1.1.scale.1(x0, a0), new EnterExitTransitionKt.createGraphicsLayerBlock.1.1.scale.2(x0, a0));
        if(this.c.getCurrentState() == EnterExitState.PreEnter) {
            N n0 = x0.getData$animation_release().getScale();
            if(n0 == null) {
                n0 = a0.getData$animation_release().getScale();
                j10 = n0 == null ? null : J1.box-impl(n0.getTransformOrigin-SzJe1aQ());
            }
            else {
                j10 = J1.box-impl(n0.getTransformOrigin-SzJe1aQ());
            }
        }
        else {
            N n1 = a0.getData$animation_release().getScale();
            if(n1 == null) {
                n1 = x0.getData$animation_release().getScale();
                j10 = n1 == null ? null : J1.box-impl(n1.getTransformOrigin-SzJe1aQ());
            }
            else {
                j10 = J1.box-impl(n1.getTransformOrigin-SzJe1aQ());
            }
        }
        t0 t00 = this.f;
        if(t00 != null) {
            EnterExitTransitionKt.createGraphicsLayerBlock.1.1.transformOrigin.2 enterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$20 = new EnterExitTransitionKt.createGraphicsLayerBlock.1.1.transformOrigin.2(j10, x0, a0);
            a20 = t00.animate(EnterExitTransitionKt.createGraphicsLayerBlock.1.1.transformOrigin.1.INSTANCE, enterExitTransitionKt$createGraphicsLayerBlock$1$1$transformOrigin$20);
        }
        return new EnterExitTransitionKt.createGraphicsLayerBlock.1.1.block.1(a21, a22, a20);
    }
}

