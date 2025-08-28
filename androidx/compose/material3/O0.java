package androidx.compose.material3;

import androidx.compose.material.ripple.l;
import androidx.compose.ui.graphics.i0;
import androidx.compose.ui.node.N0;
import androidx.compose.ui.node.O0;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.m;
import androidx.compose.ui.v;
import kotlin.jvm.internal.s;

public final class o0 extends m implements N0, h {
    public final androidx.compose.foundation.interaction.m q;
    public final boolean r;
    public final float s;
    public final i0 t;
    public v u;

    public o0(androidx.compose.foundation.interaction.m m0, boolean z, float f, i0 i00, s s0) {
        super();
        this.q = m0;
        this.r = z;
        this.s = f;
        this.t = i00;
    }

    public static final void access$attachNewRipple(o0 o00) {
        o00.getClass();
        n0 n00 = new n0(o00);
        DelegatingThemeAwareRippleNode.attachNewRipple.calculateRippleAlpha.1 delegatingThemeAwareRippleNode$attachNewRipple$calculateRippleAlpha$10 = new DelegatingThemeAwareRippleNode.attachNewRipple.calculateRippleAlpha.1(o00);
        o00.u = o00.b(l.createRippleModifierNode-TDGSqEk(o00.q, o00.r, o00.s, n00, delegatingThemeAwareRippleNode$attachNewRipple$calculateRippleAlpha$10));
    }

    public static final i0 access$getColor$p(o0 o00) {
        return o00.t;
    }

    public static final j access$getRippleNode$p(o0 o00) {
        return o00.u;
    }

    public static final void access$removeRipple(o0 o00) {
        v v0 = o00.u;
        if(v0 != null) {
            o00.c(v0);
        }
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        O0.observeReads(this, new DelegatingThemeAwareRippleNode.updateConfiguration.1(this));
    }

    @Override  // androidx.compose.ui.node.N0
    public void onObservedReadsChanged() {
        O0.observeReads(this, new DelegatingThemeAwareRippleNode.updateConfiguration.1(this));
    }
}

