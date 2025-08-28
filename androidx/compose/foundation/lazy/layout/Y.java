package androidx.compose.foundation.lazy.layout;

import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.g;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.r;
import androidx.compose.ui.v;
import g0.u;
import java.util.List;
import kotlin.jvm.internal.A;

public final class y extends v implements r {
    public D o;

    public y(D d0) {
        super();
        this.o = d0;
    }

    public final y copy(D d0) {
        return new y(d0);
    }

    public static y copy$default(y y0, D d0, int v, Object object0) {
        if((v & 1) != 0) {
            d0 = y0.o;
        }
        return y0.copy(d0);
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        List list0 = this.o.i;
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation0 = (LazyLayoutItemAnimation)list0.get(v1);
            GraphicsLayer graphicsLayer0 = lazyLayoutItemAnimation0.getLayer();
            if(graphicsLayer0 != null) {
                float f1 = ((float)u.getX-impl(lazyLayoutItemAnimation0.getFinalOffset-nOcc-ac())) - ((float)u.getX-impl(graphicsLayer0.getTopLeft-nOcc-ac()));
                float f2 = ((float)u.getY-impl(lazyLayoutItemAnimation0.getFinalOffset-nOcc-ac())) - ((float)u.getY-impl(graphicsLayer0.getTopLeft-nOcc-ac()));
                ((d)((b)f0.getDrawContext()).getTransform()).translate(f1, f2);
                try {
                    g.drawLayer(f0, graphicsLayer0);
                }
                catch(Throwable throwable0) {
                    ((d)((b)f0.getDrawContext()).getTransform()).translate(-f1, -f2);
                    throw throwable0;
                }
                ((d)((b)f0.getDrawContext()).getTransform()).translate(-f1, -f2);
            }
        }
        ((Y)f0).drawContent();
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        return object0 instanceof y ? A.areEqual(this.o, ((y)object0).o) : false;
    }

    @Override
    public int hashCode() {
        return this.o.hashCode();
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.o.j = this;
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        this.o.reset();
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    public final void setAnimator(D d0) {
        if(!A.areEqual(this.o, d0) && this.getNode().isAttached()) {
            this.o.reset();
            d0.j = this;
            this.o = d0;
        }
    }

    @Override
    public String toString() {
        return "DisplayingDisappearingItemsNode(animator=" + this.o + ')';
    }
}

