package androidx.compose.animation;

import U7.a;
import U7.l;
import androidx.compose.animation.core.H;
import androidx.compose.animation.core.Transition;
import androidx.compose.animation.core.t0;
import androidx.compose.animation.core.u0;
import androidx.compose.runtime.a2;
import androidx.compose.ui.g;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.B;
import g0.d;
import g0.u;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Lambda;

public final class EnterExitTransitionModifierNode extends I {
    public Transition o;
    public t0 p;
    public t0 q;
    public t0 r;
    public x s;
    public A t;
    public a u;
    public G v;
    public long w;
    public g x;
    public final l y;
    public final l z;

    public EnterExitTransitionModifierNode(Transition transition0, t0 t00, t0 t01, t0 t02, x x0, A a0, a a1, G g0) {
        super();
        this.o = transition0;
        this.p = t00;
        this.q = t01;
        this.r = t02;
        this.s = x0;
        this.t = a0;
        this.u = a1;
        this.v = g0;
        this.w = k.getInvalidSize();
        d.Constraints$default(0, 0, 0, 0, 15, null);
        this.y = new l() {
            {
                EnterExitTransitionModifierNode.this = enterExitTransitionModifierNode0;
                super(1);
            }

            public final H invoke(u0 u00) {
                EnterExitState enterExitState0 = EnterExitState.Visible;
                H h0 = null;
                if(u00.isTransitioningTo(EnterExitState.PreEnter, enterExitState0)) {
                    ChangeSize changeSize0 = EnterExitTransitionModifierNode.this.getEnter().getData$animation_release().getChangeSize();
                    if(changeSize0 != null) {
                        h0 = changeSize0.getAnimationSpec();
                    }
                }
                else if(u00.isTransitioningTo(enterExitState0, EnterExitState.PostExit)) {
                    ChangeSize changeSize1 = EnterExitTransitionModifierNode.this.getExit().getData$animation_release().getChangeSize();
                    if(changeSize1 != null) {
                        h0 = changeSize1.getAnimationSpec();
                    }
                }
                else {
                    h0 = EnterExitTransitionKt.d;
                }
                return h0 == null ? EnterExitTransitionKt.d : h0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((u0)object0));
            }
        };
        this.z = new l() {
            {
                EnterExitTransitionModifierNode.this = enterExitTransitionModifierNode0;
                super(1);
            }

            public final H invoke(u0 u00) {
                H h0;
                EnterExitState enterExitState0 = EnterExitState.Visible;
                if(u00.isTransitioningTo(EnterExitState.PreEnter, enterExitState0)) {
                    i0 i00 = EnterExitTransitionModifierNode.this.getEnter().getData$animation_release().getSlide();
                    if(i00 != null) {
                        h0 = i00.getAnimationSpec();
                        return h0 == null ? EnterExitTransitionKt.c : h0;
                    }
                    return EnterExitTransitionKt.c;
                }
                if(u00.isTransitioningTo(enterExitState0, EnterExitState.PostExit)) {
                    i0 i01 = EnterExitTransitionModifierNode.this.getExit().getData$animation_release().getSlide();
                    if(i01 != null) {
                        h0 = i01.getAnimationSpec();
                        if(h0 != null) {
                            return h0;
                        }
                    }
                    return EnterExitTransitionKt.c;
                }
                return EnterExitTransitionKt.c;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((u0)object0));
            }
        };
    }

    public final g getAlignment() {
        g g0;
        if(this.o.getSegment().isTransitioningTo(EnterExitState.PreEnter, EnterExitState.Visible)) {
            ChangeSize changeSize0 = this.s.getData$animation_release().getChangeSize();
            if(changeSize0 != null) {
                g0 = changeSize0.getAlignment();
                if(g0 == null) {
                    goto label_5;
                }
                return g0;
            }
        label_5:
            ChangeSize changeSize1 = this.t.getData$animation_release().getChangeSize();
            return changeSize1 == null ? null : changeSize1.getAlignment();
        }
        ChangeSize changeSize2 = this.t.getData$animation_release().getChangeSize();
        if(changeSize2 != null) {
            g0 = changeSize2.getAlignment();
            if(g0 != null) {
                return g0;
            }
        }
        ChangeSize changeSize3 = this.s.getData$animation_release().getChangeSize();
        return changeSize3 == null ? null : changeSize3.getAlignment();
    }

    public final g getCurrentAlignment() {
        return this.x;
    }

    public final x getEnter() {
        return this.s;
    }

    public final A getExit() {
        return this.t;
    }

    public final G getGraphicsLayerBlock() {
        return this.v;
    }

    public final t0 getOffsetAnimation() {
        return this.q;
    }

    public final t0 getSizeAnimation() {
        return this.p;
    }

    public final l getSizeTransitionSpec() {
        return this.y;
    }

    public final t0 getSlideAnimation() {
        return this.r;
    }

    public final l getSlideSpec() {
        return this.z;
    }

    public final Transition getTransition() {
        return this.o;
    }

    public final a isEnabled() {
        return this.u;
    }

    @Override  // androidx.compose.animation.I
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        long v6;
        long v5;
        a2 a20 = null;
        if(this.o.getCurrentState() == this.o.getTargetState()) {
            this.x = null;
        }
        else if(this.x == null) {
            g g0 = this.getAlignment();
            if(g0 == null) {
                g0 = g.Companion.getTopStart();
            }
            this.x = g0;
        }
        if(q00.isLookingAhead()) {
            N0 n00 = m00.measure-BRTryo0(v);
            long v1 = B.IntSize(n00.getWidth(), n00.getHeight());
            this.w = v1;
            return q0.layout$default(q00, g0.A.getWidth-impl(v1), g0.A.getHeight-impl(v1), null, new l() {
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
        if(((Boolean)this.u.invoke()).booleanValue()) {
            l l0 = ((r)this.v).init();
            N0 n01 = m00.measure-BRTryo0(v);
            long v2 = B.IntSize(n01.getWidth(), n01.getHeight());
            long v3 = k.isValid-ozmzZPI(this.w) ? this.w : v2;
            t0 t00 = this.p;
            if(t00 != null) {
                androidx.compose.animation.EnterExitTransitionModifierNode.measure.animSize.1 enterExitTransitionModifierNode$measure$animSize$10 = new l(v3) {
                    final long $target;

                    {
                        EnterExitTransitionModifierNode.this = enterExitTransitionModifierNode0;
                        this.$target = v;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return g0.A.box-impl(this.invoke-YEO4UFw(((EnterExitState)object0)));
                    }

                    public final long invoke-YEO4UFw(EnterExitState enterExitState0) {
                        return EnterExitTransitionModifierNode.this.sizeByState-Uzc_VyU(enterExitState0, this.$target);
                    }
                };
                a20 = t00.animate(this.y, enterExitTransitionModifierNode$measure$animSize$10);
            }
            if(a20 != null) {
                v2 = ((g0.A)a20.getValue()).unbox-impl();
            }
            long v4 = d.constrain-4WqzIAM(v, v2);
            t0 t01 = this.q;
            if(t01 == null) {
                v5 = u.Companion.getZero-nOcc-ac();
            }
            else {
                androidx.compose.animation.EnterExitTransitionModifierNode.measure.offsetDelta.2 enterExitTransitionModifierNode$measure$offsetDelta$20 = new l(v3) {
                    final long $target;

                    {
                        EnterExitTransitionModifierNode.this = enterExitTransitionModifierNode0;
                        this.$target = v;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return u.box-impl(this.invoke-Bjo55l4(((EnterExitState)object0)));
                    }

                    public final long invoke-Bjo55l4(EnterExitState enterExitState0) {
                        return EnterExitTransitionModifierNode.this.targetOffsetByState-oFUgxo0(enterExitState0, this.$target);
                    }
                };
                a2 a21 = t01.animate(androidx.compose.animation.EnterExitTransitionModifierNode.measure.offsetDelta.1.INSTANCE, enterExitTransitionModifierNode$measure$offsetDelta$20);
                v5 = a21 == null ? u.Companion.getZero-nOcc-ac() : ((u)a21.getValue()).unbox-impl();
            }
            t0 t02 = this.r;
            if(t02 == null) {
                v6 = u.Companion.getZero-nOcc-ac();
            }
            else {
                androidx.compose.animation.EnterExitTransitionModifierNode.measure.slideOffset.1 enterExitTransitionModifierNode$measure$slideOffset$10 = new l(v3) {
                    final long $target;

                    {
                        EnterExitTransitionModifierNode.this = enterExitTransitionModifierNode0;
                        this.$target = v;
                        super(1);
                    }

                    @Override  // U7.l
                    public Object invoke(Object object0) {
                        return u.box-impl(this.invoke-Bjo55l4(((EnterExitState)object0)));
                    }

                    public final long invoke-Bjo55l4(EnterExitState enterExitState0) {
                        return EnterExitTransitionModifierNode.this.slideTargetValueByState-oFUgxo0(enterExitState0, this.$target);
                    }
                };
                a2 a22 = t02.animate(this.z, enterExitTransitionModifierNode$measure$slideOffset$10);
                v6 = a22 == null ? u.Companion.getZero-nOcc-ac() : ((u)a22.getValue()).unbox-impl();
            }
            g g1 = this.x;
            return g1 == null ? q0.layout$default(q00, g0.A.getWidth-impl(v4), g0.A.getHeight-impl(v4), null, new l(u.plus-qkQi6aY(u.Companion.getZero-nOcc-ac(), v6), v5, l0) {
                final l $layerBlock;
                final long $offset;
                final long $offsetDelta;
                final N0 $placeable;

                {
                    this.$placeable = n00;
                    this.$offset = v;
                    this.$offsetDelta = v1;
                    this.$layerBlock = l0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((M0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(M0 m00) {
                    m00.placeWithLayer(this.$placeable, u.getX-impl(this.$offsetDelta) + u.getX-impl(this.$offset), u.getY-impl(this.$offsetDelta) + u.getY-impl(this.$offset), 0.0f, this.$layerBlock);
                }
            }, 4, null) : q0.layout$default(q00, g0.A.getWidth-impl(v4), g0.A.getHeight-impl(v4), null, new l(u.plus-qkQi6aY(g1.align-KFBX0sM(v3, v4, LayoutDirection.Ltr), v6), v5, l0) {
                final l $layerBlock;
                final long $offset;
                final long $offsetDelta;
                final N0 $placeable;

                {
                    this.$placeable = n00;
                    this.$offset = v;
                    this.$offsetDelta = v1;
                    this.$layerBlock = l0;
                    super(1);
                }

                @Override  // U7.l
                public Object invoke(Object object0) {
                    this.invoke(((M0)object0));
                    return L.INSTANCE;
                }

                public final void invoke(M0 m00) {
                    m00.placeWithLayer(this.$placeable, u.getX-impl(this.$offsetDelta) + u.getX-impl(this.$offset), u.getY-impl(this.$offsetDelta) + u.getY-impl(this.$offset), 0.0f, this.$layerBlock);
                }
            }, 4, null);
        }
        N0 n02 = m00.measure-BRTryo0(v);
        return q0.layout$default(q00, n02.getWidth(), n02.getHeight(), null, new l() {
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

        @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\b\u0012\u0004\u0012\u00020\u00030\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/animation/core/u0;", "Landroidx/compose/animation/EnterExitState;", "Landroidx/compose/animation/core/H;", "Lg0/u;", "invoke", "(Landroidx/compose/animation/core/u0;)Landroidx/compose/animation/core/H;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.animation.EnterExitTransitionModifierNode.measure.offsetDelta.1 extends Lambda implements l {
            public static final androidx.compose.animation.EnterExitTransitionModifierNode.measure.offsetDelta.1 INSTANCE;

            static {
                androidx.compose.animation.EnterExitTransitionModifierNode.measure.offsetDelta.1.INSTANCE = new androidx.compose.animation.EnterExitTransitionModifierNode.measure.offsetDelta.1();
            }

            public androidx.compose.animation.EnterExitTransitionModifierNode.measure.offsetDelta.1() {
                super(1);
            }

            public final H invoke(u0 u00) {
                return EnterExitTransitionKt.c;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((u0)object0));
            }
        }

    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        super.onAttach();
        this.w = k.getInvalidSize();
    }

    public final void setCurrentAlignment(g g0) {
        this.x = g0;
    }

    public final void setEnabled(a a0) {
        this.u = a0;
    }

    public final void setEnter(x x0) {
        this.s = x0;
    }

    public final void setExit(A a0) {
        this.t = a0;
    }

    public final void setGraphicsLayerBlock(G g0) {
        this.v = g0;
    }

    public final void setOffsetAnimation(t0 t00) {
        this.q = t00;
    }

    public final void setSizeAnimation(t0 t00) {
        this.p = t00;
    }

    public final void setSlideAnimation(t0 t00) {
        this.r = t00;
    }

    public final void setTransition(Transition transition0) {
        this.o = transition0;
    }

    public final long sizeByState-Uzc_VyU(EnterExitState enterExitState0, long v) {
        switch(v.$EnumSwitchMapping$0[enterExitState0.ordinal()]) {
            case 1: {
                break;
            }
            case 2: {
                ChangeSize changeSize0 = this.s.getData$animation_release().getChangeSize();
                if(changeSize0 != null) {
                    l l0 = changeSize0.getSize();
                    return l0 == null ? v : ((g0.A)l0.invoke(g0.A.box-impl(v))).unbox-impl();
                }
                break;
            }
            case 3: {
                ChangeSize changeSize1 = this.t.getData$animation_release().getChangeSize();
                if(changeSize1 != null) {
                    l l1 = changeSize1.getSize();
                    return l1 == null ? v : ((g0.A)l1.invoke(g0.A.box-impl(v))).unbox-impl();
                }
                break;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
        return v;
    }

    public final long slideTargetValueByState-oFUgxo0(EnterExitState enterExitState0, long v) {
        long v2;
        long v1;
        i0 i00 = this.s.getData$animation_release().getSlide();
        if(i00 == null) {
            v1 = u.Companion.getZero-nOcc-ac();
        }
        else {
            l l0 = i00.getSlideOffset();
            v1 = l0 == null ? u.Companion.getZero-nOcc-ac() : ((u)l0.invoke(g0.A.box-impl(v))).unbox-impl();
        }
        i0 i01 = this.t.getData$animation_release().getSlide();
        if(i01 == null) {
            v2 = u.Companion.getZero-nOcc-ac();
        }
        else {
            l l1 = i01.getSlideOffset();
            v2 = l1 == null ? u.Companion.getZero-nOcc-ac() : ((u)l1.invoke(g0.A.box-impl(v))).unbox-impl();
        }
        switch(v.$EnumSwitchMapping$0[enterExitState0.ordinal()]) {
            case 1: {
                return u.Companion.getZero-nOcc-ac();
            }
            case 2: {
                return v1;
            }
            case 3: {
                return v2;
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }

    public final long targetOffsetByState-oFUgxo0(EnterExitState enterExitState0, long v) {
        if(this.x == null) {
            return u.Companion.getZero-nOcc-ac();
        }
        if(this.getAlignment() == null) {
            return u.Companion.getZero-nOcc-ac();
        }
        if(kotlin.jvm.internal.A.areEqual(this.x, this.getAlignment())) {
            return u.Companion.getZero-nOcc-ac();
        }
        switch(v.$EnumSwitchMapping$0[enterExitState0.ordinal()]) {
            case 1: {
                return u.Companion.getZero-nOcc-ac();
            }
            case 2: {
                return u.Companion.getZero-nOcc-ac();
            }
            case 3: {
                ChangeSize changeSize0 = this.t.getData$animation_release().getChangeSize();
                if(changeSize0 != null) {
                    long v1 = ((g0.A)changeSize0.getSize().invoke(g0.A.box-impl(v))).unbox-impl();
                    g g0 = this.getAlignment();
                    kotlin.jvm.internal.A.checkNotNull(g0);
                    long v2 = g0.align-KFBX0sM(v, v1, LayoutDirection.Ltr);
                    g g1 = this.x;
                    kotlin.jvm.internal.A.checkNotNull(g1);
                    return u.minus-qkQi6aY(v2, g1.align-KFBX0sM(v, v1, LayoutDirection.Ltr));
                }
                return u.Companion.getZero-nOcc-ac();
            }
            default: {
                throw new NoWhenBranchMatchedException();
            }
        }
    }
}

