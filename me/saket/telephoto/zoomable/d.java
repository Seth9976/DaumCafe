package me.saket.telephoto.zoomable;

import androidx.compose.runtime.p1;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.painter.Painter;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;

public final class d extends Painter implements p1 {
    public final Painter g;
    public final long h;
    public float i;
    public d0 j;

    public d(Painter painter0, long v, s s0) {
        A.checkNotNullParameter(painter0, "painter");
        super();
        this.g = painter0;
        this.h = v;
        this.i = 1.0f;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean a(float f) {
        this.i = f;
        return true;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean b(d0 d00) {
        this.j = d00;
        return true;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final void d(DrawScope drawScope0) {
        A.checkNotNullParameter(drawScope0, "<this>");
        long v = drawScope0.getSize-NH-jbRc();
        this.g.draw-x_KDEd0(drawScope0, v, this.i, this.j);
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public long getIntrinsicSize-NH-jbRc() {
        return this.h;
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
        p1 p10 = this.g instanceof p1 ? ((p1)this.g) : null;
        if(p10 != null) {
            p10.onAbandoned();
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        p1 p10 = this.g instanceof p1 ? ((p1)this.g) : null;
        if(p10 != null) {
            p10.onForgotten();
        }
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
        p1 p10 = this.g instanceof p1 ? ((p1)this.g) : null;
        if(p10 != null) {
            p10.onRemembered();
        }
    }
}

