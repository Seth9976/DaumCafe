package androidx.compose.material.ripple;

import U7.a;
import androidx.compose.foundation.V;
import androidx.compose.foundation.interaction.l;
import androidx.compose.foundation.interaction.r;
import androidx.compose.runtime.a2;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.f;

public abstract class RippleIndicationInstance implements V {
    public static final int $stable = 8;
    public final boolean b;
    public final StateLayer c;

    public RippleIndicationInstance(boolean z, a2 a20) {
        super();
        this.b = z;
        this.c = new StateLayer(z, new a() {
            final a2 $rippleAlpha;

            {
                this.$rippleAlpha = a20;
                super(0);
            }

            public final e invoke() {
                return (e)this.$rippleAlpha.getValue();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public abstract void addRipple(r arg1, kotlinx.coroutines.V arg2);

    @Override  // androidx.compose.foundation.V
    public abstract void drawIndication(f arg1);

    public final void drawStateLayer-H2RKhps(DrawScope drawScope0, float f, long v) {
        float f1;
        if(Float.isNaN(f)) {
            long v1 = drawScope0.getSize-NH-jbRc();
            f1 = androidx.compose.material.ripple.f.getRippleEndRadius-cSwnlzA(drawScope0, this.b, v1);
        }
        else {
            f1 = drawScope0.toPx-0680j_4(f);
        }
        this.c.drawStateLayer-mxwnekA(drawScope0, f1, v);
    }

    public abstract void removeRipple(r arg1);

    public final void updateStateLayer$material_ripple_release(l l0, kotlinx.coroutines.V v0) {
        this.c.handleInteraction$material_ripple_release(l0, v0);
    }
}

