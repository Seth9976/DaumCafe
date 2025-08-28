package coil.compose;

import U7.l;
import U7.p;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.U;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.w;
import coil.size.k;
import g0.c;
import kotlin.L;
import kotlin.coroutines.d;
import kotlinx.coroutines.flow.P;
import kotlinx.coroutines.flow.StateFlowImpl;
import kotlinx.coroutines.flow.f0;
import kotlinx.coroutines.flow.j;

public final class ConstraintsSizeResolver implements U, k {
    public final P b;

    public ConstraintsSizeResolver() {
        super();
        this.b = f0.MutableStateFlow(c.box-impl(UtilsKt.getZeroConstraints()));
    }

    @Override  // androidx.compose.ui.layout.U
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.layout.U
    public boolean any(l l0) {
        return super.any(l0);
    }

    @Override  // androidx.compose.ui.layout.U
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.U
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.U
    public int maxIntrinsicHeight(K k0, J j0, int v) {
        return U.super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.U
    public int maxIntrinsicWidth(K k0, J j0, int v) {
        return U.super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.U
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        c c0 = c.box-impl(v);
        ((StateFlowImpl)this.b).setValue(c0);
        N0 n00 = m00.measure-BRTryo0(v);
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l() {
            final N0 $placeable;

            {
                this.$placeable = n00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.U
    public int minIntrinsicHeight(K k0, J j0, int v) {
        return U.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.U
    public int minIntrinsicWidth(K k0, J j0, int v) {
        return U.super.minIntrinsicWidth(k0, j0, v);
    }

    public final void setConstraints-BRTryo0(long v) {
        c c0 = c.box-impl(v);
        ((StateFlowImpl)this.b).setValue(c0);
    }

    @Override  // coil.size.k
    public Object size(d d0) {
        return j.first(new n(this.b), d0);
    }

    @Override  // androidx.compose.ui.layout.U
    public w then(w w0) {
        return super.then(w0);
    }
}

