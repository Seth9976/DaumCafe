package androidx.compose.foundation.layout;

import U7.l;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import g0.d;
import g0.j;
import kotlin.L;

public final class PaddingValuesModifier extends v implements K {
    public O0 o;

    public PaddingValuesModifier(O0 o00) {
        super();
        this.o = o00;
    }

    public final O0 getPaddingValues() {
        return this.o;
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        if(j.compareTo-0680j_4(this.o.calculateLeftPadding-u2uoSUM(q00.getLayoutDirection()), 0.0f) < 0 || j.compareTo-0680j_4(this.o.calculateTopPadding-D9Ej5fM(), 0.0f) < 0 || j.compareTo-0680j_4(this.o.calculateRightPadding-u2uoSUM(q00.getLayoutDirection()), 0.0f) < 0 || j.compareTo-0680j_4(this.o.calculateBottomPadding-D9Ej5fM(), 0.0f) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int v1 = q00.roundToPx-0680j_4(this.o.calculateLeftPadding-u2uoSUM(q00.getLayoutDirection()));
        int v2 = q00.roundToPx-0680j_4(this.o.calculateRightPadding-u2uoSUM(q00.getLayoutDirection())) + v1;
        int v3 = q00.roundToPx-0680j_4(this.o.calculateTopPadding-D9Ej5fM());
        int v4 = q00.roundToPx-0680j_4(this.o.calculateBottomPadding-D9Ej5fM()) + v3;
        N0 n00 = m00.measure-BRTryo0(d.offset-NN6Ew-U(v, -v2, -v4));
        return q0.layout$default(q00, d.constrainWidth-K40F9xA(v, n00.getWidth() + v2), d.constrainHeight-K40F9xA(v, n00.getHeight() + v4), null, new l(q00, this) {
            final N0 $placeable;
            final q0 $this_measure;

            {
                this.$placeable = n00;
                this.$this_measure = q00;
                PaddingValuesModifier.this = paddingValuesModifier0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                float f = PaddingValuesModifier.this.getPaddingValues().calculateLeftPadding-u2uoSUM(this.$this_measure.getLayoutDirection());
                int v = this.$this_measure.roundToPx-0680j_4(f);
                float f1 = PaddingValuesModifier.this.getPaddingValues().calculateTopPadding-D9Ej5fM();
                int v1 = this.$this_measure.roundToPx-0680j_4(f1);
                M0.place$default(m00, this.$placeable, v, v1, 0.0f, 4, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    public int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }

    public final void setPaddingValues(O0 o00) {
        this.o = o00;
    }
}

