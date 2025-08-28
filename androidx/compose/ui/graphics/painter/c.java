package androidx.compose.ui.graphics.painter;

import O.r;
import androidx.compose.ui.graphics.b0;
import androidx.compose.ui.graphics.d0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import kotlin.jvm.internal.s;

public final class c extends Painter {
    public final long g;
    public float h;
    public d0 i;
    public final long j;

    public c(long v, s s0) {
        super();
        this.g = v;
        this.h = 1.0f;
        this.j = r.Companion.getUnspecified-NH-jbRc();
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean a(float f) {
        this.h = f;
        return true;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final boolean b(d0 d00) {
        this.i = d00;
        return true;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public final void d(DrawScope drawScope0) {
        DrawScope.drawRect-n-J9OG0$default(drawScope0, this.g, 0L, 0L, this.h, null, this.i, 0, 86, null);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof c ? b0.equals-impl0(this.g, ((c)object0).g) : false;
    }

    public final long getColor-0d7_KjU() {
        return this.g;
    }

    @Override  // androidx.compose.ui.graphics.painter.Painter
    public long getIntrinsicSize-NH-jbRc() {
        return this.j;
    }

    @Override
    public int hashCode() {
        return b0.hashCode-impl(this.g);
    }

    @Override
    public String toString() {
        return "ColorPainter(color=" + b0.toString-impl(this.g) + ')';
    }
}

