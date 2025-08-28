package androidx.compose.material.ripple;

import O.r;
import W7.d;
import android.view.ViewGroup;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.runtime.p1;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.node.Y;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;

public final class a extends RippleIndicationInstance implements h, p1 {
    public static final int $stable = 8;
    public final boolean d;
    public final float e;
    public final a2 f;
    public final a2 g;
    public final ViewGroup h;
    public g i;
    public final D0 j;
    public final D0 k;
    public long l;
    public int m;
    public final U7.a n;

    public a(boolean z, float f, a2 a20, a2 a21, ViewGroup viewGroup0, s s0) {
        super(z, a21);
        this.d = z;
        this.e = f;
        this.f = a20;
        this.g = a21;
        this.h = viewGroup0;
        this.j = S1.mutableStateOf$default(null, null, 2, null);
        this.k = S1.mutableStateOf$default(Boolean.TRUE, null, 2, null);
        this.l = r.Companion.getZero-NH-jbRc();
        this.m = -1;
        this.n = new AndroidRippleIndicationInstance.onInvalidateRipple.1(this);
    }

    public static final boolean access$getInvalidateTick(a a0) {
        return ((Boolean)a0.k.getValue()).booleanValue();
    }

    public static final void access$setInvalidateTick(a a0, boolean z) {
        a0.k.setValue(Boolean.valueOf(z));
    }

    @Override  // androidx.compose.material.ripple.RippleIndicationInstance
    public void addRipple(androidx.compose.foundation.interaction.r r0, V v0) {
        g g0 = this.i;
        if(g0 == null) {
            g0 = q.access$createAndAttachRippleContainerIfNeeded(this.h);
            this.i = g0;
        }
        A.checkNotNull(g0);
        k k0 = g0.getRippleHostView(this);
        long v1 = this.l;
        int v2 = this.m;
        long v3 = ((b0)this.f.getValue()).unbox-impl();
        float f = ((e)this.g.getValue()).getPressedAlpha();
        k0.addRipple-KOepWvA(r0, this.d, v1, v2, v3, f, this.n);
        this.j.setValue(k0);
    }

    @Override  // androidx.compose.material.ripple.RippleIndicationInstance
    public void drawIndication(f f0) {
        int v1;
        this.l = ((Y)f0).getSize-NH-jbRc();
        float f1 = this.e;
        if(Float.isNaN(f1)) {
            long v = ((Y)f0).getSize-NH-jbRc();
            v1 = d.roundToInt(androidx.compose.material.ripple.f.getRippleEndRadius-cSwnlzA(((Y)f0), this.d, v));
        }
        else {
            v1 = ((Y)f0).roundToPx-0680j_4(f1);
        }
        this.m = v1;
        long v2 = ((b0)this.f.getValue()).unbox-impl();
        float f2 = ((e)this.g.getValue()).getPressedAlpha();
        ((Y)f0).drawContent();
        this.drawStateLayer-H2RKhps(((Y)f0), f1, v2);
        T t0 = ((b)((Y)f0).getDrawContext()).getCanvas();
        ((Boolean)this.k.getValue()).booleanValue();
        k k0 = (k)this.j.getValue();
        if(k0 != null) {
            k0.setRippleProperties-07v42R4(((Y)f0).getSize-NH-jbRc(), v2, f2);
            k0.draw(androidx.compose.ui.graphics.e.getNativeCanvas(t0));
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
        g g0 = this.i;
        if(g0 != null) {
            g0.disposeRippleIfNeeded(this);
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        g g0 = this.i;
        if(g0 != null) {
            g0.disposeRippleIfNeeded(this);
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
    }

    @Override  // androidx.compose.material.ripple.h
    public void onResetRippleHostView() {
        this.j.setValue(null);
    }

    @Override  // androidx.compose.material.ripple.RippleIndicationInstance
    public void removeRipple(androidx.compose.foundation.interaction.r r0) {
        k k0 = (k)this.j.getValue();
        if(k0 != null) {
            k0.removeRipple();
        }
    }
}

