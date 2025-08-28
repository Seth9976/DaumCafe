package dev.chrisbanes.haze;

import O.i;
import U7.a;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.node.F;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.t;
import androidx.compose.ui.v;
import g0.B;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;

public final class HazeChildNode extends v implements F, h, t {
    public dev.chrisbanes.haze.h o;
    public w1 p;
    public j q;
    public final l r;
    public dev.chrisbanes.haze.h s;

    public HazeChildNode(dev.chrisbanes.haze.h h0, w1 w10, j j0) {
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(w10, "shape");
        A.checkNotNullParameter(j0, "style");
        super();
        this.o = h0;
        this.p = w10;
        this.q = j0;
        this.r = n.lazy(new a() {
            {
                HazeChildNode.this = hazeChildNode0;
                super(0);
            }

            public final c invoke() {
                return new c(0L, 0L, HazeChildNode.this.getShape(), HazeChildNode.this.getStyle(), 3, null);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    public final c b() {
        return (c)this.r.getValue();
    }

    public final dev.chrisbanes.haze.h component1() {
        return this.o;
    }

    public final w1 component2() {
        return this.p;
    }

    public final j component3() {
        return this.q;
    }

    public final HazeChildNode copy(dev.chrisbanes.haze.h h0, w1 w10, j j0) {
        A.checkNotNullParameter(h0, "state");
        A.checkNotNullParameter(w10, "shape");
        A.checkNotNullParameter(j0, "style");
        return new HazeChildNode(h0, w10, j0);
    }

    public static HazeChildNode copy$default(HazeChildNode hazeChildNode0, dev.chrisbanes.haze.h h0, w1 w10, j j0, int v, Object object0) {
        if((v & 1) != 0) {
            h0 = hazeChildNode0.o;
        }
        if((v & 2) != 0) {
            w10 = hazeChildNode0.p;
        }
        if((v & 4) != 0) {
            j0 = hazeChildNode0.q;
        }
        return hazeChildNode0.copy(h0, w10, j0);
    }

    @Override
    public boolean equals(Object object0) {
        if(this == object0) {
            return true;
        }
        if(!(object0 instanceof HazeChildNode)) {
            return false;
        }
        if(!A.areEqual(this.o, ((HazeChildNode)object0).o)) {
            return false;
        }
        return A.areEqual(this.p, ((HazeChildNode)object0).p) ? A.areEqual(this.q, ((HazeChildNode)object0).q) : false;
    }

    public final w1 getShape() {
        return this.p;
    }

    public final dev.chrisbanes.haze.h getState() {
        return this.o;
    }

    public final j getStyle() {
        return this.q;
    }

    @Override
    public int hashCode() {
        return this.q.hashCode() + (this.p.hashCode() + this.o.hashCode() * 0x1F) * 0x1F;
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        this.o.registerArea(this.b());
        this.s = this.o;
        k.invalidateSubtree(this);
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        dev.chrisbanes.haze.h h0 = this.s;
        if(h0 != null) {
            h0.unregisterArea(this.b());
        }
        this.s = null;
    }

    @Override  // androidx.compose.ui.node.t
    public void onGloballyPositioned(N n0) {
        A.checkNotNullParameter(n0, "coordinates");
        this.onPlaced(n0);
    }

    @Override  // androidx.compose.ui.node.F
    public void onPlaced(N n0) {
        A.checkNotNullParameter(n0, "coordinates");
        this.b().setPositionOnScreen-k-4lQ0M$haze_release(i.plus-MK-Hz9U(O.positionInWindow(n0), dev.chrisbanes.haze.k.calculateWindowOffset(this)));
        this.b().setSize-uvyYCjk$haze_release(B.toSize-ozmzZPI(n0.getSize-YbymL2g()));
    }

    @Override  // androidx.compose.ui.node.F
    public void onRemeasured-ozmzZPI(long v) {
        F.super.onRemeasured-ozmzZPI(v);
    }

    @Override  // androidx.compose.ui.v
    public void onReset() {
        this.b().reset$haze_release();
    }

    public final void onUpdate() {
        this.b().setShape$haze_release(this.p);
        this.b().setStyle$haze_release(this.q);
        if(!A.areEqual(this.o, this.s)) {
            dev.chrisbanes.haze.h h0 = this.s;
            if(h0 != null) {
                h0.unregisterArea(this.b());
            }
            this.s = null;
            this.o.registerArea(this.b());
            this.s = this.o;
            k.invalidateSubtree(this);
        }
    }

    public final void setShape(w1 w10) {
        A.checkNotNullParameter(w10, "<set-?>");
        this.p = w10;
    }

    public final void setState(dev.chrisbanes.haze.h h0) {
        A.checkNotNullParameter(h0, "<set-?>");
        this.o = h0;
    }

    public final void setStyle(j j0) {
        A.checkNotNullParameter(j0, "<set-?>");
        this.q = j0;
    }

    @Override
    public String toString() {
        return "HazeChildNode(state=" + this.o + ", shape=" + this.p + ", style=" + this.q + ")";
    }
}

