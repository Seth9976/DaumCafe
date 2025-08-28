package t2;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.RectF;
import com.airbnb.lottie.C;
import com.airbnb.lottie.j;
import java.util.Collections;
import java.util.List;
import n2.e;
import s2.a;
import s2.p;

public final class i extends c {
    public final e D;
    public final t2.e E;

    public i(C c0, g g0, t2.e e0, j j0) {
        super(c0, g0);
        this.E = e0;
        e e1 = new e(c0, this, new p("__container", g0.a, false), j0);
        this.D = e1;
        e1.setContents(Collections.emptyList(), Collections.emptyList());
    }

    @Override  // t2.c
    public final void d(q2.e e0, int v, List list0, q2.e e1) {
        this.D.resolveKeyPath(e0, v, list0, e1);
    }

    @Override  // t2.c
    public final void drawLayer(Canvas canvas0, Matrix matrix0, int v) {
        this.D.draw(canvas0, matrix0, v);
    }

    @Override  // t2.c
    public a getBlurEffect() {
        a a0 = super.getBlurEffect();
        return a0 == null ? this.E.getBlurEffect() : a0;
    }

    @Override  // t2.c
    public void getBounds(RectF rectF0, Matrix matrix0, boolean z) {
        super.getBounds(rectF0, matrix0, z);
        this.D.getBounds(rectF0, this.o, z);
    }

    @Override  // t2.c
    public v2.j getDropShadowEffect() {
        v2.j j0 = super.getDropShadowEffect();
        return j0 == null ? this.E.getDropShadowEffect() : j0;
    }
}

