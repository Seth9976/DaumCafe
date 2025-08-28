package androidx.compose.animation;

import U7.l;
import U7.p;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.f;
import androidx.compose.animation.core.t0;
import androidx.compose.animation.core.u0;
import androidx.compose.runtime.a2;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.w;
import g0.A;
import g0.B;
import kotlin.L;

public final class AnimatedContentTransitionScopeImpl.SizeModifier extends J {
    public final t0 b;
    public final a2 c;
    public final AnimatedContentTransitionScopeImpl d;

    public AnimatedContentTransitionScopeImpl.SizeModifier(AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl0, t0 t00, a2 a20) {
        this.d = animatedContentTransitionScopeImpl0;
        super();
        this.b = t00;
        this.c = a20;
    }

    @Override  // androidx.compose.animation.J
    public boolean all(l l0) {
        return super.all(l0);
    }

    @Override  // androidx.compose.animation.J
    public boolean any(l l0) {
        return super.any(l0);
    }

    @Override  // androidx.compose.animation.J
    public Object foldIn(Object object0, p p0) {
        return super.foldIn(object0, p0);
    }

    @Override  // androidx.compose.animation.J
    public Object foldOut(Object object0, p p0) {
        return super.foldOut(object0, p0);
    }

    public final t0 getSizeAnimation() {
        return this.b;
    }

    public final a2 getSizeTransform() {
        return this.c;
    }

    @Override  // androidx.compose.animation.J
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        long v1;
        N0 n00 = m00.measure-BRTryo0(v);
        AnimatedContentTransitionScopeImpl animatedContentTransitionScopeImpl0 = this.d;
        androidx.compose.animation.AnimatedContentTransitionScopeImpl.SizeModifier.measure.size.1 animatedContentTransitionScopeImpl$SizeModifier$measure$size$10 = new l(this) {
            {
                AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                AnimatedContentTransitionScopeImpl.SizeModifier.this = animatedContentTransitionScopeImpl$SizeModifier0;
                super(1);
            }

            public final H invoke(u0 u00) {
                Object object0 = u00.getInitialState();
                a2 a20 = (a2)AnimatedContentTransitionScopeImpl.this.getTargetSizeMap$animation_release().get(object0);
                long v = a20 == null ? A.Companion.getZero-YbymL2g() : ((A)a20.getValue()).unbox-impl();
                Object object1 = u00.getTargetState();
                a2 a21 = (a2)AnimatedContentTransitionScopeImpl.this.getTargetSizeMap$animation_release().get(object1);
                long v1 = a21 == null ? A.Companion.getZero-YbymL2g() : ((A)a21.getValue()).unbox-impl();
                g0 g00 = (g0)AnimatedContentTransitionScopeImpl.SizeModifier.this.getSizeTransform().getValue();
                if(g00 != null) {
                    H h0 = ((h0)g00).createAnimationSpec-TemP2vQ(v, v1);
                    if(h0 != null) {
                        return h0;
                    }
                }
                return f.spring$default(0.0f, 0.0f, null, 7, null);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((u0)object0));
            }
        };
        androidx.compose.animation.AnimatedContentTransitionScopeImpl.SizeModifier.measure.size.2 animatedContentTransitionScopeImpl$SizeModifier$measure$size$20 = new l() {
            {
                AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return A.box-impl(this.invoke-YEO4UFw(object0));
            }

            public final long invoke-YEO4UFw(Object object0) {
                a2 a20 = (a2)AnimatedContentTransitionScopeImpl.this.getTargetSizeMap$animation_release().get(object0);
                return a20 == null ? A.Companion.getZero-YbymL2g() : ((A)a20.getValue()).unbox-impl();
            }
        };
        a2 a20 = this.b.animate(animatedContentTransitionScopeImpl$SizeModifier$measure$size$10, animatedContentTransitionScopeImpl$SizeModifier$measure$size$20);
        animatedContentTransitionScopeImpl0.setAnimatedSize$animation_release(a20);
        if(q00.isLookingAhead()) {
            v1 = B.IntSize(n00.getWidth(), n00.getHeight());
            return q0.layout$default(q00, A.getWidth-impl(v1), A.getHeight-impl(v1), null, new l(n00, v1) {
                final long $measuredSize;
                final N0 $placeable;

                {
                    AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                    this.$placeable = n00;
                    this.$measuredSize = v;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((M0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(M0 m00) {
                    long v = AnimatedContentTransitionScopeImpl.this.getContentAlignment().align-KFBX0sM(B.IntSize(this.$placeable.getWidth(), this.$placeable.getHeight()), this.$measuredSize, LayoutDirection.Ltr);
                    M0.place-70tqf50$default(m00, this.$placeable, v, 0.0f, 2, null);
                }
            }, 4, null);
        }
        v1 = ((A)a20.getValue()).unbox-impl();
        return q0.layout$default(q00, A.getWidth-impl(v1), A.getHeight-impl(v1), null, new l(n00, v1) {
            final long $measuredSize;
            final N0 $placeable;

            {
                AnimatedContentTransitionScopeImpl.this = animatedContentTransitionScopeImpl0;
                this.$placeable = n00;
                this.$measuredSize = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                long v = AnimatedContentTransitionScopeImpl.this.getContentAlignment().align-KFBX0sM(B.IntSize(this.$placeable.getWidth(), this.$placeable.getHeight()), this.$measuredSize, LayoutDirection.Ltr);
                M0.place-70tqf50$default(m00, this.$placeable, v, 0.0f, 2, null);
            }
        }, 4, null);
    }

    @Override  // androidx.compose.animation.J
    public w then(w w0) {
        return super.then(w0);
    }
}

