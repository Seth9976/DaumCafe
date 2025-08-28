package androidx.compose.ui.layout;

import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import kotlin.L;

public interface ApproachLayoutModifierNode extends K {
    o0 approachMeasure-3p2s80s(l arg1, m0 arg2, long arg3);

    @Override  // androidx.compose.ui.node.K
    v getNode();

    boolean isMeasurementApproachInProgress-ozmzZPI(long arg1);

    default boolean isPlacementApproachInProgress(M0 m00, N n0) {
        return false;
    }

    default int maxApproachIntrinsicHeight(d d0, J j0, int v) {
        g g0 = new g(this);
        return androidx.compose.ui.node.M0.INSTANCE.maxHeight$ui_release(g0, d0, j0, v);
    }

    default int maxApproachIntrinsicWidth(d d0, J j0, int v) {
        h h0 = new h(this);
        return androidx.compose.ui.node.M0.INSTANCE.maxWidth$ui_release(h0, d0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    default int maxIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    default int maxIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    default o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        N0 n00 = m00.measure-BRTryo0(v);
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new U7.l() {
            final N0 $this_run;

            {
                this.$this_run = n00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                M0.place$default(m00, this.$this_run, 0, 0, 0.0f, 4, null);
            }
        }, 4, null);
    }

    default int minApproachIntrinsicHeight(d d0, J j0, int v) {
        i i0 = new i(this);
        return androidx.compose.ui.node.M0.INSTANCE.minHeight$ui_release(i0, d0, j0, v);
    }

    default int minApproachIntrinsicWidth(d d0, J j0, int v) {
        j j1 = new j(this);
        return androidx.compose.ui.node.M0.INSTANCE.minWidth$ui_release(j1, d0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    default int minIntrinsicHeight(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.node.K
    default int minIntrinsicWidth(androidx.compose.ui.layout.K k0, J j0, int v) {
        return K.super.minIntrinsicWidth(k0, j0, v);
    }
}

