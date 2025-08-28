package n2;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import com.airbnb.lottie.C;
import com.airbnb.lottie.I;
import m2.a;
import o2.f;
import o2.g;
import o2.x;
import s2.s;
import t2.c;

public final class w extends b {
    public final c r;
    public final String s;
    public final boolean t;
    public final f u;
    public x v;

    public w(C c0, c c1, s s0) {
        super(c0, c1, s0.getCapType().toPaintCap(), s0.getJoinType().toPaintJoin(), s0.getMiterLimit(), s0.getOpacity(), s0.getWidth(), s0.getLineDashPattern(), s0.getDashOffset());
        this.r = c1;
        this.s = s0.getName();
        this.t = s0.isHidden();
        f f0 = s0.getColor().createAnimation();
        this.u = f0;
        f0.addUpdateListener(this);
        c1.addAnimation(f0);
    }

    @Override  // n2.b
    public void addValueCallback(Object object0, x2.c c0) {
        super.addValueCallback(object0, c0);
        f f0 = this.u;
        if(object0 == I.STROKE_COLOR) {
            f0.setValueCallback(c0);
            return;
        }
        if(object0 == I.COLOR_FILTER) {
            x x0 = this.v;
            c c1 = this.r;
            if(x0 != null) {
                c1.removeAnimation(x0);
            }
            if(c0 == null) {
                this.v = null;
                return;
            }
            x x1 = new x(c0);
            this.v = x1;
            x1.addUpdateListener(this);
            c1.addAnimation(f0);
        }
    }

    @Override  // n2.b
    public void draw(Canvas canvas0, Matrix matrix0, int v) {
        if(this.t) {
            return;
        }
        int v1 = ((g)this.u).getIntValue();
        a a0 = this.i;
        a0.setColor(v1);
        x x0 = this.v;
        if(x0 != null) {
            a0.setColorFilter(((ColorFilter)x0.getValue()));
        }
        super.draw(canvas0, matrix0, v);
    }

    @Override  // n2.b
    public String getName() {
        return this.s;
    }
}

