package androidx.compose.animation;

import U7.a;
import U7.l;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.ui.graphics.K1;
import androidx.compose.ui.graphics.q1;
import androidx.compose.ui.graphics.x0;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.U0;
import androidx.compose.ui.layout.V0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.node.K;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.v;
import g0.B;
import g0.c;
import g0.d;
import g0.u;
import kotlin.L;
import kotlin.jvm.internal.A;

public final class SkipToLookaheadNode extends v implements K {
    public c o;
    public final D0 p;
    public final D0 q;

    public SkipToLookaheadNode(O o0, a a0) {
        super();
        this.p = S1.mutableStateOf$default(o0, null, 2, null);
        this.q = S1.mutableStateOf$default(a0, null, 2, null);
    }

    public final c getLookaheadConstraints-DWUhwKw() {
        return this.o;
    }

    public final O getScaleToBounds() {
        return (O)this.p.getValue();
    }

    public final a isEnabled() {
        return (a)this.q.getValue();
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
        if(q00.isLookingAhead()) {
            this.o = c.box-impl(v);
        }
        c c0 = this.o;
        A.checkNotNull(c0);
        N0 n00 = m00.measure-BRTryo0(c0.unbox-impl());
        long v1 = B.IntSize(n00.getWidth(), n00.getHeight());
        long v2 = d.constrain-4WqzIAM(v, v1);
        return q0.layout$default(q00, g0.A.getWidth-impl(v2), g0.A.getHeight-impl(v2), null, new l(n00, v1, v2, q00) {
            final long $constrainedSize;
            final long $contentSize;
            final N0 $p;
            final q0 $this_measure;

            {
                SkipToLookaheadNode.this = skipToLookaheadNode0;
                this.$p = n00;
                this.$contentSize = v;
                this.$constrainedSize = v1;
                this.$this_measure = q00;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                O o0 = SkipToLookaheadNode.this.getScaleToBounds();
                if(((Boolean)SkipToLookaheadNode.this.isEnabled().invoke()).booleanValue() && o0 != null) {
                    long v = g0.A.getWidth-impl(this.$contentSize) == 0 || g0.A.getHeight-impl(this.$contentSize) == 0 ? V0.ScaleFactor(1.0f, 1.0f) : o0.getContentScale().computeScaleFactor-H7hwNQA(B.toSize-ozmzZPI(this.$contentSize), B.toSize-ozmzZPI(this.$constrainedSize));
                    long v1 = B.IntSize(W7.d.roundToInt(U0.getScaleX-impl(v) * ((float)g0.A.getWidth-impl(this.$contentSize))), W7.d.roundToInt(U0.getScaleY-impl(v) * ((float)g0.A.getHeight-impl(this.$contentSize))));
                    LayoutDirection layoutDirection0 = this.$this_measure.getLayoutDirection();
                    long v2 = o0.getAlignment().align-KFBX0sM(v1, this.$constrainedSize, layoutDirection0);
                    androidx.compose.animation.SkipToLookaheadNode.measure.1.1 skipToLookaheadNode$measure$1$10 = new l() {
                        final long $resolvedScale;

                        {
                            this.$resolvedScale = v;
                            super(1);
                        }

                        @Override  // U7.l
                        public Object invoke(Object object0) {
                            this.invoke(((x0)object0));
                            return L.INSTANCE;
                        }

                        public final void invoke(x0 x00) {
                            ((q1)x00).setScaleX(U0.getScaleX-impl(this.$resolvedScale));
                            ((q1)x00).setScaleY(U0.getScaleY-impl(this.$resolvedScale));
                            ((q1)x00).setTransformOrigin-__ExYCQ(K1.TransformOrigin(0.0f, 0.0f));
                        }
                    };
                    M0.placeWithLayer$default(m00, this.$p, u.getX-impl(v2), u.getY-impl(v2), 0.0f, skipToLookaheadNode$measure$1$10, 4, null);
                    return;
                }
                M0.place$default(m00, this.$p, 0, 0, 0.0f, 4, null);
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

    public final void setEnabled(a a0) {
        this.q.setValue(a0);
    }

    public final void setLookaheadConstraints-_Sx5XlM(c c0) {
        this.o = c0;
    }

    public final void setScaleToBounds(O o0) {
        this.p.setValue(o0);
    }
}

