package androidx.compose.ui.draw;

import U7.l;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.r;
import androidx.compose.ui.v;

public final class g extends v implements r {
    public static final int $stable = 8;
    public l o;

    public g(l l0) {
        super();
        this.o = l0;
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        this.o.invoke(f0);
        ((Y)f0).drawContent();
    }

    public final l getOnDraw() {
        return this.o;
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    public final void setOnDraw(l l0) {
        this.o = l0;
    }
}

