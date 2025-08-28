package androidx.compose.foundation;

import B.e;
import androidx.compose.animation.core.Animatable;
import androidx.compose.animation.core.a;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.N1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.a2;
import androidx.compose.ui.focus.D;
import androidx.compose.ui.focus.f;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.r;
import androidx.compose.ui.v;
import g0.c;
import kotlin.L;
import kotlin.NoWhenBranchMatchedException;
import kotlin.coroutines.d;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.L0;
import kotlinx.coroutines.N0;
import kotlinx.coroutines.j;
import kotlinx.coroutines.l;

public final class MarqueeModifierNode extends v implements f, K, r {
    public int o;
    public int p;
    public int q;
    public float r;
    public final A0 s;
    public final A0 t;
    public final D0 u;
    public N0 v;
    public final D0 w;
    public final D0 x;
    public final Animatable y;
    public final a2 z;

    public MarqueeModifierNode(int v, int v1, int v2, int v3, f0 f00, float f, s s0) {
        super();
        this.o = v;
        this.p = v2;
        this.q = v3;
        this.r = f;
        this.s = D1.mutableIntStateOf(0);
        this.t = D1.mutableIntStateOf(0);
        this.u = S1.mutableStateOf$default(Boolean.FALSE, null, 2, null);
        this.w = S1.mutableStateOf$default(f00, null, 2, null);
        this.x = S1.mutableStateOf$default(b0.box-impl(v1), null, 2, null);
        this.y = a.Animatable$default(0.0f, 0.0f, 2, null);
        this.z = N1.derivedStateOf(new MarqueeModifierNode.spacingPx.2(f00, this));
    }

    public static final int access$getContainerWidth(MarqueeModifierNode marqueeModifierNode0) {
        return marqueeModifierNode0.t.getIntValue();
    }

    public static final int access$getContentWidth(MarqueeModifierNode marqueeModifierNode0) {
        return marqueeModifierNode0.s.getIntValue();
    }

    public static final int access$getDelayMillis$p(MarqueeModifierNode marqueeModifierNode0) {
        return marqueeModifierNode0.p;
    }

    public static final boolean access$getHasFocus(MarqueeModifierNode marqueeModifierNode0) {
        return ((Boolean)marqueeModifierNode0.u.getValue()).booleanValue();
    }

    public static final int access$getInitialDelayMillis$p(MarqueeModifierNode marqueeModifierNode0) {
        return marqueeModifierNode0.q;
    }

    public static final int access$getIterations$p(MarqueeModifierNode marqueeModifierNode0) {
        return marqueeModifierNode0.o;
    }

    public static final int access$getSpacingPx(MarqueeModifierNode marqueeModifierNode0) {
        return marqueeModifierNode0.c();
    }

    public static final float access$getVelocity$p(MarqueeModifierNode marqueeModifierNode0) {
        return marqueeModifierNode0.r;
    }

    public static final Object access$runAnimation(MarqueeModifierNode marqueeModifierNode0, d d0) {
        if(marqueeModifierNode0.o <= 0) {
            return L.INSTANCE;
        }
        MarqueeModifierNode.runAnimation.2 marqueeModifierNode$runAnimation$20 = new MarqueeModifierNode.runAnimation.2(marqueeModifierNode0, null);
        Object object0 = j.withContext(I.INSTANCE, marqueeModifierNode$runAnimation$20, d0);
        return object0 != kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? L.INSTANCE : object0;
    }

    public final float b() {
        float f = Math.signum(this.r);
        switch(d0.$EnumSwitchMapping$0[k.requireLayoutDirection(this).ordinal()]) {
            case 1: {
                return f * 1.0f;
            }
            case 2: {
                return f * -1.0f;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final int c() {
        return ((Number)this.z.getValue()).intValue();
    }

    public final void d() {
        N0 n00 = this.v;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        if(this.isAttached()) {
            this.v = l.launch$default(this.getCoroutineScope(), null, null, new MarqueeModifierNode.restartAnimation.1(n00, this, null), 3, null);
        }
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(androidx.compose.ui.graphics.drawscope.f f0) {
        int v3;
        boolean z1;
        boolean z;
        Animatable animatable0 = this.y;
        float f1 = ((Number)animatable0.getValue()).floatValue();
        float f2 = this.b() * f1;
        int v = Float.compare(this.b(), 1.0f);
        A0 a00 = this.t;
        A0 a01 = this.s;
        if(v != 0) {
            z = ((Number)animatable0.getValue()).floatValue() < ((float)a00.getIntValue());
        }
        else if(((Number)animatable0.getValue()).floatValue() < ((float)a01.getIntValue())) {
            z = true;
        }
        else {
            z = false;
        }
        if(this.b() == 1.0f) {
            float f3 = ((Number)animatable0.getValue()).floatValue();
            int v1 = a01.getIntValue();
            z1 = f3 > ((float)(this.c() + v1 - a00.getIntValue()));
        }
        else {
            z1 = ((Number)animatable0.getValue()).floatValue() > ((float)this.c());
        }
        if(this.b() == 1.0f) {
            int v2 = a01.getIntValue();
            v3 = this.c() + v2;
        }
        else {
            v3 = -a01.getIntValue() - this.c();
        }
        float f4 = f2 + ((float)a00.getIntValue());
        float f5 = O.r.getHeight-impl(f0.getSize-NH-jbRc());
        int v4 = Z.Companion.getIntersect-rtfAjoo();
        b b0 = (b)f0.getDrawContext();
        long v5 = b0.getSize-NH-jbRc();
        b0.getCanvas().save();
        try {
            ((androidx.compose.ui.graphics.drawscope.d)b0.getTransform()).clipRect-N_I0leg(f2, 0.0f, f4, f5, v4);
            if(z) {
                ((Y)f0).drawContent();
            }
            if(z1) {
                ((androidx.compose.ui.graphics.drawscope.d)((b)f0.getDrawContext()).getTransform()).translate(((float)v3), 0.0f);
                goto label_38;
            }
            goto label_48;
        }
        catch(Throwable throwable0) {
            e.A(b0, v5);
            throw throwable0;
        }
        try {
        label_38:
            ((Y)f0).drawContent();
            goto label_43;
        }
        catch(Throwable throwable1) {
            try {
                ((androidx.compose.ui.graphics.drawscope.d)((b)f0.getDrawContext()).getTransform()).translate(-((float)v3), -0.0f);
                throw throwable1;
            label_43:
                ((androidx.compose.ui.graphics.drawscope.d)((b)f0.getDrawContext()).getTransform()).translate(-((float)v3), -0.0f);
                goto label_48;
            }
            catch(Throwable throwable0) {
            }
        }
        e.A(b0, v5);
        throw throwable0;
    label_48:
        e.A(b0, v5);
    }

    public final int getAnimationMode-ZbEOnfQ() {
        return ((b0)this.x.getValue()).unbox-impl();
    }

    public final f0 getSpacing() {
        return (f0)this.w.getValue();
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return j0.maxIntrinsicHeight(0x7FFFFFFF);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return j0.maxIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        androidx.compose.ui.layout.N0 n00 = m00.measure-BRTryo0(c.copy-Zbe2FdA$default(v, 0, 0x7FFFFFFF, 0, 0, 13, null));
        int v1 = g0.d.constrainWidth-K40F9xA(v, n00.getWidth());
        this.t.setIntValue(v1);
        this.s.setIntValue(n00.getWidth());
        return q0.layout$default(q00, this.t.getIntValue(), n00.getHeight(), null, new U7.l(this) {
            final androidx.compose.ui.layout.N0 $placeable;

            {
                this.$placeable = n00;
                MarqueeModifierNode.this = marqueeModifierNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                float f = ((Number)MarqueeModifierNode.this.y.getValue()).floatValue();
                int v = W7.d.roundToInt(MarqueeModifierNode.this.b() * -f);
                M0.placeWithLayer$default(m00, this.$placeable, v, 0, 0.0f, null, 12, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return j0.minIntrinsicHeight(0x7FFFFFFF);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return 0;
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.d();
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        N0 n00 = this.v;
        if(n00 != null) {
            L0.cancel$default(n00, null, 1, null);
        }
        this.v = null;
    }

    @Override  // androidx.compose.ui.focus.f
    public void onFocusEvent(D d0) {
        Boolean boolean0 = Boolean.valueOf(d0.getHasFocus());
        this.u.setValue(boolean0);
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    public final void setAnimationMode-97h66l8(int v) {
        b0 b00 = b0.box-impl(v);
        this.x.setValue(b00);
    }

    public final void setSpacing(f0 f00) {
        this.w.setValue(f00);
    }

    public final void update-lWfNwf4(int v, int v1, int v2, int v3, f0 f00, float f) {
        this.setSpacing(f00);
        this.setAnimationMode-97h66l8(v1);
        if(this.o != v || this.p != v2 || this.q != v3 || !g0.j.equals-impl0(this.r, f)) {
            this.o = v;
            this.p = v2;
            this.q = v3;
            this.r = f;
            this.d();
        }
    }
}

