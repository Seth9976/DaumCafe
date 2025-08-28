package androidx.compose.material3;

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
import androidx.compose.ui.platform.O0;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public final class VisibleModifier extends O0 implements U {
    public final boolean d;

    public VisibleModifier(boolean z, l l0) {
        super(l0);
        this.d = z;
    }

    @Override  // androidx.compose.ui.layout.U
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.ui.layout.U
    public boolean any(l l0) {
        return super.any(l0);
    }

    @Override
    public boolean equals(Object object0) {
        VisibleModifier visibleModifier0 = object0 instanceof VisibleModifier ? ((VisibleModifier)object0) : null;
        return visibleModifier0 == null ? false : this.d == visibleModifier0.d;
    }

    @Override  // androidx.compose.ui.layout.U
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.ui.layout.U
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final boolean getVisible() {
        return this.d;
    }

    @Override
    public int hashCode() {
        return Boolean.hashCode(this.d);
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
        N0 n00 = m00.measure-BRTryo0(v);
        return this.d ? q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new l() {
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
        }, 4, null) : q0.layout$default(q00, 0, 0, null, androidx.compose.material3.VisibleModifier.measure.1.INSTANCE, 4, null);

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/M0;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/layout/M0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.material3.VisibleModifier.measure.1 extends Lambda implements l {
            public static final androidx.compose.material3.VisibleModifier.measure.1 INSTANCE;

            static {
                androidx.compose.material3.VisibleModifier.measure.1.INSTANCE = new androidx.compose.material3.VisibleModifier.measure.1();
            }

            public androidx.compose.material3.VisibleModifier.measure.1() {
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
            }
        }

    }

    @Override  // androidx.compose.ui.layout.U
    public int minIntrinsicHeight(K k0, J j0, int v) {
        return U.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.U
    public int minIntrinsicWidth(K k0, J j0, int v) {
        return U.super.minIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.U
    public w then(w w0) {
        return super.then(w0);
    }
}

