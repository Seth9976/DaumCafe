package androidx.compose.material3;

import U7.l;
import W7.d;
import Z7.B;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.node.h;
import androidx.compose.ui.node.i;
import androidx.compose.ui.v;
import g0.j;
import kotlin.L;

public final class MinimumInteractiveModifierNode extends v implements K, h {
    public static final int $stable;

    public MinimumInteractiveModifierNode() {
        super();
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
        int v3;
        int v1 = 0;
        float f = j.constructor-impl(B.coerceAtLeast(((j)i.currentValueOf(this, O0.getLocalMinimumInteractiveComponentSize())).unbox-impl(), 0.0f));
        N0 n00 = m00.measure-BRTryo0(v);
        boolean z = this.isAttached() && !Float.isNaN(f) && j.compareTo-0680j_4(f, 0.0f) > 0;
        if(!Float.isNaN(f)) {
            v1 = q00.roundToPx-0680j_4(f);
        }
        int v2 = z ? Math.max(n00.getWidth(), v1) : n00.getWidth();
        if(z) {
            v3 = Math.max(n00.getHeight(), v1);
            return q0.layout$default(q00, v2, v3, null, new l(n00, v3) {
                final int $height;
                final N0 $placeable;
                final int $width;

                {
                    this.$width = v;
                    this.$placeable = n00;
                    this.$height = v1;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((M0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(M0 m00) {
                    int v = d.roundToInt(((float)(this.$width - this.$placeable.getWidth())) / 2.0f);
                    int v1 = d.roundToInt(((float)(this.$height - this.$placeable.getHeight())) / 2.0f);
                    M0.place$default(m00, this.$placeable, v, v1, 0.0f, 4, null);
                }
            }, 4, null);
        }
        v3 = n00.getHeight();
        return q0.layout$default(q00, v2, v3, null, new l(n00, v3) {
            final int $height;
            final N0 $placeable;
            final int $width;

            {
                this.$width = v;
                this.$placeable = n00;
                this.$height = v1;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                int v = d.roundToInt(((float)(this.$width - this.$placeable.getWidth())) / 2.0f);
                int v1 = d.roundToInt(((float)(this.$height - this.$placeable.getHeight())) / 2.0f);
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
}

