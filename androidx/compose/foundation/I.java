package androidx.compose.foundation;

import androidx.compose.ui.graphics.O0;
import androidx.compose.ui.graphics.P0;
import androidx.compose.ui.graphics.P;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.m1;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.node.N0;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.r;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.v;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Ref.ObjectRef;
import kotlin.jvm.internal.s;

public final class i extends v implements N0, r {
    public long o;
    public P p;
    public float q;
    public w1 r;
    public long s;
    public LayoutDirection t;
    public O0 u;
    public w1 v;

    public i(long v, P p0, float f, w1 w10, s s0) {
        super();
        this.o = v;
        this.p = p0;
        this.q = f;
        this.r = w10;
        this.s = O.r.Companion.getUnspecified-NH-jbRc();
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        if(this.r == m1.getRectangleShape()) {
            if(!b0.equals-impl0(this.o, b0.Companion.getUnspecified-0d7_KjU())) {
                DrawScope.drawRect-n-J9OG0$default(f0, this.o, 0L, 0L, 0.0f, null, null, 0, 0x7E, null);
            }
            P p0 = this.p;
            if(p0 != null) {
                DrawScope.drawRect-AsUm42w$default(f0, p0, 0L, 0L, this.q, null, null, 0, 0x76, null);
            }
        }
        else {
            Ref.ObjectRef ref$ObjectRef0 = new Ref.ObjectRef();
            if(!O.r.equals-impl0(((Y)f0).getSize-NH-jbRc(), this.s) || ((Y)f0).getLayoutDirection() != this.t || !A.areEqual(this.v, this.r)) {
                androidx.compose.ui.node.O0.observeReads(this, new BackgroundNode.getOutline.1(ref$ObjectRef0, this, ((Y)f0)));
            }
            else {
                O0 o00 = this.u;
                A.checkNotNull(o00);
                ref$ObjectRef0.element = o00;
            }
            this.u = (O0)ref$ObjectRef0.element;
            this.s = ((Y)f0).getSize-NH-jbRc();
            this.t = ((Y)f0).getLayoutDirection();
            this.v = this.r;
            Object object0 = ref$ObjectRef0.element;
            A.checkNotNull(object0);
            if(!b0.equals-impl0(this.o, b0.Companion.getUnspecified-0d7_KjU())) {
                P0.drawOutline-wDX37Ww$default(f0, ((O0)object0), this.o, 0.0f, null, null, 0, 60, null);
            }
            P p1 = this.p;
            if(p1 != null) {
                P0.drawOutline-hn5TExg$default(f0, ((O0)object0), p1, this.q, null, null, 0, 56, null);
            }
        }
        ((Y)f0).drawContent();
    }

    public final float getAlpha() {
        return this.q;
    }

    public final P getBrush() {
        return this.p;
    }

    public final long getColor-0d7_KjU() {
        return this.o;
    }

    public final w1 getShape() {
        return this.r;
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    @Override  // androidx.compose.ui.node.N0
    public void onObservedReadsChanged() {
        this.s = O.r.Companion.getUnspecified-NH-jbRc();
        this.t = null;
        this.u = null;
        this.v = null;
        androidx.compose.ui.node.s.invalidateDraw(this);
    }

    public final void setAlpha(float f) {
        this.q = f;
    }

    public final void setBrush(P p0) {
        this.p = p0;
    }

    public final void setColor-8_81llA(long v) {
        this.o = v;
    }

    public final void setShape(w1 w10) {
        this.r = w10;
    }
}

