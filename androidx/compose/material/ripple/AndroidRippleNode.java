package androidx.compose.material.ripple;

import U7.a;
import W7.d;
import android.view.View;
import androidx.compose.foundation.interaction.m;
import androidx.compose.foundation.interaction.r;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.i;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class AndroidRippleNode extends RippleNode implements h {
    public static final int $stable = 8;
    public g y;
    public k z;

    public AndroidRippleNode(m m0, boolean z, float f, i0 i00, a a0, s s0) {
        super(m0, z, f, i00, a0, null);
    }

    @Override  // androidx.compose.material.ripple.RippleNode
    public void addRipple-12SF9DM(r r0, long v, float f) {
        g g0 = this.y;
        if(g0 == null) {
            g0 = q.access$createAndAttachRippleContainerIfNeeded(q.access$findNearestViewGroup(((View)i.currentValueOf(this, AndroidCompositionLocals_androidKt.getLocalView()))));
            this.y = g0;
        }
        A.checkNotNull(g0);
        k k0 = g0.getRippleHostView(this);
        int v1 = d.roundToInt(f);
        long v2 = this.getRippleColor-0d7_KjU();
        float f1 = ((e)this.s.invoke()).getPressedAlpha();
        androidx.compose.material.ripple.AndroidRippleNode.addRipple.1.1.1 androidRippleNode$addRipple$1$1$10 = new a() {
            {
                AndroidRippleNode.this = androidRippleNode0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                androidx.compose.ui.node.s.invalidateDraw(AndroidRippleNode.this);
            }
        };
        k0.addRipple-KOepWvA(r0, this.p, v, v1, v2, f1, androidRippleNode$addRipple$1$1$10);
        this.z = k0;
        androidx.compose.ui.node.s.invalidateDraw(this);
    }

    @Override  // androidx.compose.material.ripple.RippleNode
    public void drawRipples(DrawScope drawScope0) {
        T t0 = ((b)drawScope0.getDrawContext()).getCanvas();
        k k0 = this.z;
        if(k0 != null) {
            k0.setRippleProperties-07v42R4(this.v, this.getRippleColor-0d7_KjU(), ((e)this.s.invoke()).getPressedAlpha());
            k0.draw(androidx.compose.ui.graphics.e.getNativeCanvas(t0));
        }
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        g g0 = this.y;
        if(g0 != null) {
            g0.disposeRippleIfNeeded(this);
        }
    }

    @Override  // androidx.compose.material.ripple.RippleNode
    public void onMeasureResultChanged() {
        super.onMeasureResultChanged();
    }

    @Override  // androidx.compose.material.ripple.RippleNode
    public void onPlaced(N n0) {
        super.onPlaced(n0);
    }

    @Override  // androidx.compose.material.ripple.h
    public void onResetRippleHostView() {
        this.z = null;
        androidx.compose.ui.node.s.invalidateDraw(this);
    }

    @Override  // androidx.compose.material.ripple.RippleNode
    public void removeRipple(r r0) {
        k k0 = this.z;
        if(k0 != null) {
            k0.removeRipple();
        }
    }
}

