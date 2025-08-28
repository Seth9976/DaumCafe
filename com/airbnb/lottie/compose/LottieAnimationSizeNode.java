package com.airbnb.lottie.compose;

import U7.l;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.v;
import g0.B;
import g0.c;
import g0.d;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class LottieAnimationSizeNode extends v implements K {
    public static final int $stable = 8;
    public int o;
    public int p;

    public LottieAnimationSizeNode(int v, int v1) {
        super();
        this.o = v;
        this.p = v1;
    }

    public final int getHeight() {
        return this.p;
    }

    public final int getWidth() {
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
        long v2;
        A.checkNotNullParameter(q00, "$this$measure");
        A.checkNotNullParameter(m00, "measurable");
        long v1 = d.constrain-4WqzIAM(v, B.IntSize(this.o, this.p));
        if(c.getMaxHeight-impl(v) != 0x7FFFFFFF || c.getMaxWidth-impl(v) == 0x7FFFFFFF) {
            v2 = c.getMaxWidth-impl(v) != 0x7FFFFFFF || c.getMaxHeight-impl(v) == 0x7FFFFFFF ? d.Constraints(g0.A.getWidth-impl(v1), g0.A.getWidth-impl(v1), g0.A.getHeight-impl(v1), g0.A.getHeight-impl(v1)) : d.Constraints(g0.A.getHeight-impl(v1) * this.o / this.p, g0.A.getHeight-impl(v1) * this.o / this.p, g0.A.getHeight-impl(v1), g0.A.getHeight-impl(v1));
        }
        else {
            v2 = d.Constraints(g0.A.getWidth-impl(v1), g0.A.getWidth-impl(v1), g0.A.getWidth-impl(v1) * this.p / this.o, g0.A.getWidth-impl(v1) * this.p / this.o);
        }
        N0 n00 = m00.measure-BRTryo0(v2);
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
                A.checkNotNullParameter(m00, "$this$layout");
                M0.placeRelative$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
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

    public final void setHeight(int v) {
        this.p = v;
    }

    public final void setWidth(int v) {
        this.o = v;
    }
}

