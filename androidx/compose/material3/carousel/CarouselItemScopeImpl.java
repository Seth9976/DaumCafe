package androidx.compose.material3.carousel;

import B.g;
import O.l;
import U7.q;
import androidx.compose.foundation.p;
import androidx.compose.foundation.r;
import androidx.compose.runtime.o;
import androidx.compose.runtime.s;
import androidx.compose.ui.draw.f;
import androidx.compose.ui.graphics.P0;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.w1;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.e;
import kotlin.L;

public final class CarouselItemScopeImpl implements j {
    public static final int $stable = 8;
    public final h a;

    public CarouselItemScopeImpl(h h0) {
        super();
        this.a = h0;
    }

    @Override  // androidx.compose.material3.carousel.j
    public h getCarouselItemInfo() {
        return this.a;
    }

    @Override  // androidx.compose.material3.carousel.j
    public w maskBorder(w w0, r r0, w1 w10, o o0, int v) {
        ((s)o0).startReplaceGroup(0x24698F68);
        w w1 = p.border(w0, r0, this.rememberMaskShape(w10, ((s)o0), v >> 6 & 0x7E));
        ((s)o0).endReplaceGroup();
        return w1;
    }

    @Override  // androidx.compose.material3.carousel.j
    public w maskClip(w w0, w1 w10, o o0, int v) {
        ((s)o0).startReplaceGroup(440683050);
        w w1 = f.clip(w0, this.rememberMaskShape(w10, ((s)o0), v >> 3 & 0x7E));
        ((s)o0).endReplaceGroup();
        return w1;
    }

    @Override  // androidx.compose.material3.carousel.j
    public g rememberMaskShape(w1 w10, o o0, int v) {
        ((s)o0).startReplaceGroup(0x91838A8);
        e e0 = (e)((s)o0).consume(CompositionLocalsKt.getLocalDensity());
        boolean z = ((s)o0).changed(this.getCarouselItemInfo());
        boolean z1 = ((s)o0).changed(e0);
        Object object0 = ((s)o0).rememberedValue();
        if((z | z1) != 0 || object0 == o.Companion.getEmpty()) {
            object0 = new g(new q(w10, e0) {
                final e $density;
                final w1 $shape;

                {
                    CarouselItemScopeImpl.this = carouselItemScopeImpl0;
                    this.$shape = w10;
                    this.$density = e0;
                    super(3);
                }

                @Override  // U7.q
                public Object invoke(Object object0, Object object1, Object object2) {
                    this.invoke-12SF9DM(((U0)object0), ((O.r)object1).unbox-impl(), ((LayoutDirection)object2));
                    return L.INSTANCE;
                }

                public final void invoke-12SF9DM(U0 u00, long v, LayoutDirection layoutDirection0) {
                    l l0 = ((i)CarouselItemScopeImpl.this.getCarouselItemInfo()).getMaskRect().intersect(O.s.toRect-uvyYCjk(v));
                    long v1 = l0.getSize-NH-jbRc();
                    P0.addOutline(u00, this.$shape.createOutline-Pq9zytI(v1, layoutDirection0, this.$density));
                    ((androidx.compose.ui.graphics.r)u00).translate-k-4lQ0M(O.j.Offset(l0.getLeft(), l0.getTop()));
                }
            });
            ((s)o0).updateRememberedValue(object0);
        }
        ((s)o0).endReplaceGroup();
        return (g)object0;
    }
}

