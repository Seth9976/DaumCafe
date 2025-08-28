package androidx.compose.ui.graphics.drawscope;

import O.i;
import O.r;
import O.s;
import androidx.compose.ui.graphics.E0;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.U0;

public final class d implements k {
    public final g a;

    public d(g g0) {
        super();
        this.a = g0;
    }

    @Override  // androidx.compose.ui.graphics.drawscope.k
    public void clipPath-mtrdD-E(U0 u00, int v) {
        ((b)this.a).getCanvas().clipPath-mtrdD-E(u00, v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.k
    public void clipRect-N_I0leg(float f, float f1, float f2, float f3, int v) {
        ((b)this.a).getCanvas().clipRect-N_I0leg(f, f1, f2, f3, v);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.k
    public long getCenter-F1C5BW0() {
        return s.getCenter-uvyYCjk(this.getSize-NH-jbRc());
    }

    @Override  // androidx.compose.ui.graphics.drawscope.k
    public long getSize-NH-jbRc() {
        return ((b)this.a).getSize-NH-jbRc();
    }

    @Override  // androidx.compose.ui.graphics.drawscope.k
    public void inset(float f, float f1, float f2, float f3) {
        g g0 = this.a;
        T t0 = ((b)g0).getCanvas();
        long v = s.Size(r.getWidth-impl(this.getSize-NH-jbRc()) - (f2 + f), r.getHeight-impl(this.getSize-NH-jbRc()) - (f3 + f1));
        if(r.getWidth-impl(v) < 0.0f || r.getHeight-impl(v) < 0.0f) {
            E0.throwIllegalArgumentException("Width and height must be greater than or equal to zero");
        }
        ((b)g0).setSize-uvyYCjk(v);
        t0.translate(f, f1);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.k
    public void rotate-Uv8p0NA(float f, long v) {
        T t0 = ((b)this.a).getCanvas();
        t0.translate(i.getX-impl(v), i.getY-impl(v));
        t0.rotate(f);
        t0.translate(-i.getX-impl(v), -i.getY-impl(v));
    }

    @Override  // androidx.compose.ui.graphics.drawscope.k
    public void scale-0AR0LA0(float f, float f1, long v) {
        T t0 = ((b)this.a).getCanvas();
        t0.translate(i.getX-impl(v), i.getY-impl(v));
        t0.scale(f, f1);
        t0.translate(-i.getX-impl(v), -i.getY-impl(v));
    }

    @Override  // androidx.compose.ui.graphics.drawscope.k
    public void transform-58bKbWc(float[] arr_f) {
        ((b)this.a).getCanvas().concat-58bKbWc(arr_f);
    }

    @Override  // androidx.compose.ui.graphics.drawscope.k
    public void translate(float f, float f1) {
        ((b)this.a).getCanvas().translate(f, f1);
    }
}

