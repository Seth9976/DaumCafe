package androidx.compose.foundation.relocation;

import O.l;
import O.s;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.node.j;
import androidx.compose.ui.node.k;
import androidx.compose.ui.v;
import g0.B;
import kotlin.L;
import kotlin.coroutines.d;

public abstract class ScrollIntoView__ScrollIntoViewRequesterKt {
    public static final Object scrollIntoView(j j0, l l0, d d0) {
        if(!((v)j0).getNode().isAttached()) {
            return L.INSTANCE;
        }
        N n0 = k.requireLayoutCoordinates(((v)j0));
        a a0 = c.findBringIntoViewParent(((v)j0));
        if(a0 == null) {
            return L.INSTANCE;
        }
        Object object0 = a0.bringChildIntoView(n0, new U7.a(l0, n0) {
            final N $layoutCoordinates;
            final l $rect;

            {
                this.$rect = l0;
                this.$layoutCoordinates = n0;
                super(0);
            }

            public final l invoke() {
                l l0 = this.$rect;
                if(l0 == null) {
                    N n0 = this.$layoutCoordinates.isAttached() ? this.$layoutCoordinates : null;
                    return n0 == null ? null : s.toRect-uvyYCjk(B.toSize-ozmzZPI(n0.getSize-YbymL2g()));
                }
                return l0;
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        }, d0);
        return object0 == kotlin.coroutines.intrinsics.a.getCOROUTINE_SUSPENDED() ? object0 : L.INSTANCE;
    }

    public static Object scrollIntoView$default(j j0, l l0, d d0, int v, Object object0) {
        if((v & 1) != 0) {
            l0 = null;
        }
        return androidx.compose.foundation.relocation.k.scrollIntoView(j0, l0, d0);
    }
}

