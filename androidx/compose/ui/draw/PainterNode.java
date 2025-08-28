package androidx.compose.ui.draw;

import U7.l;
import androidx.compose.ui.g;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.V0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.r;
import androidx.compose.ui.v;
import g0.c;
import g0.u;
import kotlin.L;
import kotlin.jvm.internal.s;

public final class PainterNode extends v implements K, r {
    public Painter o;
    public boolean p;
    public g q;
    public B r;
    public float s;
    public d0 t;

    public PainterNode(Painter painter0, boolean z, g g0, B b0, float f, d0 d00) {
        super();
        this.o = painter0;
        this.p = z;
        this.q = g0;
        this.r = b0;
        this.s = f;
        this.t = d00;
    }

    public PainterNode(Painter painter0, boolean z, g g0, B b0, float f, d0 d00, int v, s s0) {
        if((v & 4) != 0) {
            g0 = g.Companion.getCenter();
        }
        if((v & 8) != 0) {
            b0 = B.Companion.getInside();
        }
        if((v & 16) != 0) {
            f = 1.0f;
        }
        if((v & 0x20) != 0) {
            d00 = null;
        }
        this(painter0, z, g0, b0, f, d00);
    }

    public final boolean b() {
        return this.p && this.o.getIntrinsicSize-NH-jbRc() != 0x7FC000007FC00000L;
    }

    public static boolean c(long v) {
        if(!O.r.equals-impl0(v, O.r.Companion.getUnspecified-NH-jbRc())) {
            float f = O.r.getHeight-impl(v);
            return !Float.isInfinite(f) && !Float.isNaN(f);
        }
        return false;
    }

    public static boolean d(long v) {
        if(!O.r.equals-impl0(v, O.r.Companion.getUnspecified-NH-jbRc())) {
            float f = O.r.getWidth-impl(v);
            return !Float.isInfinite(f) && !Float.isNaN(f);
        }
        return false;
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        long v = this.o.getIntrinsicSize-NH-jbRc();
        long v1 = O.s.Size((PainterNode.d(v) ? O.r.getWidth-impl(v) : O.r.getWidth-impl(((Y)f0).getSize-NH-jbRc())), (PainterNode.c(v) ? O.r.getHeight-impl(v) : O.r.getHeight-impl(((Y)f0).getSize-NH-jbRc())));
        Y y0 = (Y)f0;
        long v2 = O.r.getWidth-impl(y0.getSize-NH-jbRc()) != 0.0f && O.r.getHeight-impl(y0.getSize-NH-jbRc()) != 0.0f ? V0.times-UQTWf7w(v1, this.r.computeScaleFactor-H7hwNQA(v1, y0.getSize-NH-jbRc())) : O.r.Companion.getZero-NH-jbRc();
        long v3 = this.q.align-KFBX0sM(g0.B.IntSize(Math.round(O.r.getWidth-impl(v2)), Math.round(O.r.getHeight-impl(v2))), g0.B.IntSize(Math.round(O.r.getWidth-impl(y0.getSize-NH-jbRc())), Math.round(O.r.getHeight-impl(y0.getSize-NH-jbRc()))), y0.getLayoutDirection());
        float f1 = (float)u.getX-impl(v3);
        float f2 = (float)u.getY-impl(v3);
        ((d)((b)y0.getDrawContext()).getTransform()).translate(f1, f2);
        try {
            this.o.draw-x_KDEd0(y0, v2, this.s, this.t);
        }
        catch(Throwable throwable0) {
            ((d)((b)y0.getDrawContext()).getTransform()).translate(-f1, -f2);
            throw throwable0;
        }
        ((d)((b)y0.getDrawContext()).getTransform()).translate(-f1, -f2);
        y0.drawContent();
    }

    public final long e(long v) {
        boolean z = false;
        boolean z1 = c.getHasBoundedWidth-impl(v) && c.getHasBoundedHeight-impl(v);
        if(c.getHasFixedWidth-impl(v) && c.getHasFixedHeight-impl(v)) {
            z = true;
        }
        if(!this.b() && z1 || z) {
            return c.copy-Zbe2FdA$default(v, c.getMaxWidth-impl(v), 0, c.getMaxHeight-impl(v), 0, 10, null);
        }
        long v1 = this.o.getIntrinsicSize-NH-jbRc();
        int v2 = PainterNode.d(v1) ? Math.round(O.r.getWidth-impl(v1)) : c.getMinWidth-impl(v);
        int v3 = PainterNode.c(v1) ? Math.round(O.r.getHeight-impl(v1)) : c.getMinHeight-impl(v);
        long v4 = O.s.Size(g0.d.constrainWidth-K40F9xA(v, v2), g0.d.constrainHeight-K40F9xA(v, v3));
        if(this.b()) {
            long v5 = O.s.Size((PainterNode.d(this.o.getIntrinsicSize-NH-jbRc()) ? O.r.getWidth-impl(this.o.getIntrinsicSize-NH-jbRc()) : O.r.getWidth-impl(v4)), (PainterNode.c(this.o.getIntrinsicSize-NH-jbRc()) ? O.r.getHeight-impl(this.o.getIntrinsicSize-NH-jbRc()) : O.r.getHeight-impl(v4)));
            if(O.r.getWidth-impl(v4) == 0.0f || O.r.getHeight-impl(v4) == 0.0f) {
                v4 = O.r.Companion.getZero-NH-jbRc();
                return c.copy-Zbe2FdA$default(v, g0.d.constrainWidth-K40F9xA(v, Math.round(O.r.getWidth-impl(v4))), 0, g0.d.constrainHeight-K40F9xA(v, Math.round(O.r.getHeight-impl(v4))), 0, 10, null);
            }
            v4 = V0.times-UQTWf7w(v5, this.r.computeScaleFactor-H7hwNQA(v5, v4));
        }
        return c.copy-Zbe2FdA$default(v, g0.d.constrainWidth-K40F9xA(v, Math.round(O.r.getWidth-impl(v4))), 0, g0.d.constrainHeight-K40F9xA(v, Math.round(O.r.getHeight-impl(v4))), 0, 10, null);
    }

    public final g getAlignment() {
        return this.q;
    }

    public final float getAlpha() {
        return this.s;
    }

    public final d0 getColorFilter() {
        return this.t;
    }

    public final B getContentScale() {
        return this.r;
    }

    public final Painter getPainter() {
        return this.o;
    }

    @Override  // androidx.compose.ui.v
    public boolean getShouldAutoInvalidate() {
        return false;
    }

    public final boolean getSizeToIntrinsics() {
        return this.p;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.b() ? Math.max(c.getMinHeight-impl(this.e(g0.d.Constraints$default(0, v, 0, 0, 13, null))), j0.maxIntrinsicHeight(v)) : j0.maxIntrinsicHeight(v);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.b() ? Math.max(c.getMinWidth-impl(this.e(g0.d.Constraints$default(0, 0, 0, v, 7, null))), j0.maxIntrinsicWidth(v)) : j0.maxIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        N0 n00 = m00.measure-BRTryo0(this.e(v));
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l() {
            final N0 $placeable;

            {
                this.$placeable = n00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                M0.placeRelative$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.b() ? Math.max(c.getMinHeight-impl(this.e(g0.d.Constraints$default(0, v, 0, 0, 13, null))), j0.minIntrinsicHeight(v)) : j0.minIntrinsicHeight(v);
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return this.b() ? Math.max(c.getMinWidth-impl(this.e(g0.d.Constraints$default(0, 0, 0, v, 7, null))), j0.minIntrinsicWidth(v)) : j0.minIntrinsicWidth(v);
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    public final void setAlignment(g g0) {
        this.q = g0;
    }

    public final void setAlpha(float f) {
        this.s = f;
    }

    public final void setColorFilter(d0 d00) {
        this.t = d00;
    }

    public final void setContentScale(B b0) {
        this.r = b0;
    }

    public final void setPainter(Painter painter0) {
        this.o = painter0;
    }

    public final void setSizeToIntrinsics(boolean z) {
        this.p = z;
    }

    @Override
    public String toString() {
        return "PainterModifier(painter=" + this.o + ", sizeToIntrinsics=" + this.p + ", alignment=" + this.q + ", alpha=" + this.s + ", colorFilter=" + this.t + ')';
    }
}

