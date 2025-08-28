package androidx.compose.ui.draganddrop;

import O.r;
import U7.l;
import android.graphics.Canvas;
import android.graphics.Point;
import android.view.View.DragShadowBuilder;
import androidx.compose.ui.graphics.T;
import androidx.compose.ui.graphics.drawscope.c;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import kotlin.jvm.internal.s;

public final class a extends View.DragShadowBuilder {
    public static final int $stable;
    public final e a;
    public final long b;
    public final l c;

    public a(e e0, long v, l l0, s s0) {
        super();
        this.a = e0;
        this.b = v;
        this.c = l0;
    }

    @Override  // android.view.View$DragShadowBuilder
    public void onDrawShadow(Canvas canvas0) {
        c c0 = new c();
        T t0 = androidx.compose.ui.graphics.e.Canvas(canvas0);
        androidx.compose.ui.graphics.drawscope.a a0 = c0.getDrawParams();
        androidx.compose.ui.graphics.drawscope.a a1 = c0.getDrawParams();
        a1.setDensity(this.a);
        a1.setLayoutDirection(LayoutDirection.Ltr);
        a1.setCanvas(t0);
        a1.setSize-uvyYCjk(this.b);
        t0.save();
        this.c.invoke(c0);
        t0.restore();
        androidx.compose.ui.graphics.drawscope.a a2 = c0.getDrawParams();
        a2.setDensity(a0.component1());
        a2.setLayoutDirection(a0.component2());
        a2.setCanvas(a0.component3());
        a2.setSize-uvyYCjk(a0.component4-NH-jbRc());
    }

    @Override  // android.view.View$DragShadowBuilder
    public void onProvideShadowMetrics(Point point0, Point point1) {
        float f = r.getWidth-impl(this.b);
        float f1 = this.a.toDp-u2uoSUM(f);
        int v = this.a.roundToPx-0680j_4(f1);
        float f2 = r.getHeight-impl(this.b);
        float f3 = this.a.toDp-u2uoSUM(f2);
        point0.set(v, this.a.roundToPx-0680j_4(f3));
        point1.set(point0.x / 2, point0.y / 2);
    }
}

