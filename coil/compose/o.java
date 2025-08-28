package coil.compose;

import O.q;
import O.r;
import O.s;
import android.os.SystemClock;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.B;
import androidx.compose.ui.layout.V0;

public final class o extends Painter {
    public Painter g;
    public final Painter h;
    public final B i;
    public final int j;
    public final boolean k;
    public final boolean l;
    public final A0 m;
    public long n;
    public boolean o;
    public final z0 p;
    public final D0 q;

    public o(Painter painter0, Painter painter1, B b0, int v, boolean z, boolean z1) {
        super();
        this.g = painter0;
        this.h = painter1;
        this.i = b0;
        this.j = v;
        this.k = z;
        this.l = z1;
        this.m = D1.mutableIntStateOf(0);
        this.n = -1L;
        this.p = U0.mutableFloatStateOf(1.0f);
        this.q = S1.mutableStateOf$default(null, null, 2, null);
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean a(float f) {
        this.p.setFloatValue(f);
        return true;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean b(d0 d00) {
        this.q.setValue(d00);
        return true;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final void d(DrawScope drawScope0) {
        Painter painter0 = this.h;
        z0 z00 = this.p;
        if(this.o) {
            this.e(drawScope0, painter0, z00.getFloatValue());
            return;
        }
        long v = SystemClock.uptimeMillis();
        if(this.n == -1L) {
            this.n = v;
        }
        float f = ((float)(v - this.n)) / ((float)this.j);
        float f1 = Z7.B.coerceIn(f, 0.0f, 1.0f);
        float f2 = z00.getFloatValue() * f1;
        float f3 = this.k ? z00.getFloatValue() - f2 : z00.getFloatValue();
        this.o = Float.compare(f, 1.0f) >= 0;
        this.e(drawScope0, this.g, f3);
        this.e(drawScope0, painter0, f2);
        if(this.o) {
            this.g = null;
            return;
        }
        int v1 = this.m.getIntValue();
        this.m.setIntValue(v1 + 1);
    }

    public final void e(DrawScope drawScope0, Painter painter0, float f) {
        long v2;
        if(painter0 != null && f > 0.0f) {
            long v = drawScope0.getSize-NH-jbRc();
            long v1 = painter0.getIntrinsicSize-NH-jbRc();
            q q0 = r.Companion;
            if(v1 == q0.getUnspecified-NH-jbRc() || r.isEmpty-impl(v1)) {
                v2 = v;
            }
            else if(v != q0.getUnspecified-NH-jbRc() && !r.isEmpty-impl(v)) {
                v2 = V0.times-UQTWf7w(v1, this.i.computeScaleFactor-H7hwNQA(v1, v));
            }
            else {
                v2 = v;
            }
            D0 d00 = this.q;
            if(Long.compare(v, q0.getUnspecified-NH-jbRc()) == 0 || r.isEmpty-impl(v)) {
                painter0.draw-x_KDEd0(drawScope0, v2, f, ((d0)d00.getValue()));
                return;
            }
            float f1 = (r.getWidth-impl(v) - r.getWidth-impl(v2)) / 2.0f;
            float f2 = (r.getHeight-impl(v) - r.getHeight-impl(v2)) / 2.0f;
            ((d)((b)drawScope0.getDrawContext()).getTransform()).inset(f1, f2, f1, f2);
            painter0.draw-x_KDEd0(drawScope0, v2, f, ((d0)d00.getValue()));
            ((d)((b)drawScope0.getDrawContext()).getTransform()).inset(-f1, -f2, -f1, -f2);
        }
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public long getIntrinsicSize-NH-jbRc() {
        long v = this.g == null ? r.Companion.getZero-NH-jbRc() : this.g.getIntrinsicSize-NH-jbRc();
        long v1 = this.h == null ? r.Companion.getZero-NH-jbRc() : this.h.getIntrinsicSize-NH-jbRc();
        q q0 = r.Companion;
        boolean z = false;
        boolean z1 = Long.compare(v, q0.getUnspecified-NH-jbRc()) != 0;
        if(v1 != q0.getUnspecified-NH-jbRc()) {
            z = true;
        }
        if(z1 && z) {
            return s.Size(Math.max(r.getWidth-impl(v), r.getWidth-impl(v1)), Math.max(r.getHeight-impl(v), r.getHeight-impl(v1)));
        }
        if(this.l) {
            if(!z1) {
                return z ? v1 : q0.getUnspecified-NH-jbRc();
            }
            return v;
        }
        return q0.getUnspecified-NH-jbRc();
    }
}

