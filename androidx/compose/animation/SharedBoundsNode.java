package androidx.compose.animation;

import O.i;
import O.m;
import O.s;
import U7.a;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.ApproachLayoutModifierNode;
import androidx.compose.ui.layout.J;
import androidx.compose.ui.layout.K;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.d;
import androidx.compose.ui.layout.l;
import androidx.compose.ui.layout.m0;
import androidx.compose.ui.layout.o0;
import androidx.compose.ui.layout.q0;
import androidx.compose.ui.modifier.f;
import androidx.compose.ui.modifier.g;
import androidx.compose.ui.modifier.h;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.r;
import androidx.compose.ui.v;
import g0.A;
import g0.B;
import g0.c;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.t;

public final class SharedBoundsNode extends v implements ApproachLayoutModifierNode, g, r {
    public static final int $stable = 8;
    public SharedElementInternalState o;
    public GraphicsLayer p;
    public final f q;

    public SharedBoundsNode(SharedElementInternalState sharedElementInternalState0) {
        super();
        this.o = sharedElementInternalState0;
        this.p = sharedElementInternalState0.getLayer();
        this.q = h.modifierLocalMapOf(t.to(P.getModifierLocalSharedElementInternalState(), sharedElementInternalState0));
    }

    public static final BoundsAnimation access$getBoundsAnimation(SharedBoundsNode sharedBoundsNode0) {
        return sharedBoundsNode0.o.getBoundsAnimation();
    }

    public static final N access$getRootCoords(SharedBoundsNode sharedBoundsNode0) {
        return sharedBoundsNode0.o.getSharedElement().getScope().getRoot$animation_release();
    }

    public static final N access$getRootLookaheadCoords(SharedBoundsNode sharedBoundsNode0) {
        return sharedBoundsNode0.o.getSharedElement().getScope().getLookaheadRoot$animation_release();
    }

    public static final SharedElement access$getSharedElement(SharedBoundsNode sharedBoundsNode0) {
        return sharedBoundsNode0.o.getSharedElement();
    }

    public static final N access$requireLookaheadLayoutCoordinates(SharedBoundsNode sharedBoundsNode0) {
        return sharedBoundsNode0.o.getSharedElement().getScope().toLookaheadCoordinates(k.requireLayoutCoordinates(sharedBoundsNode0));
    }

    public static final void access$updateCurrentBounds(SharedBoundsNode sharedBoundsNode0, N n0) {
        sharedBoundsNode0.o.getSharedElement().setCurrentBounds(m.Rect-tz77jQw(sharedBoundsNode0.o.getSharedElement().getScope().getRoot$animation_release().localPositionOf-R5De75A(n0, i.Companion.getZero-F1C5BW0()), s.Size(A.getWidth-impl(n0.getSize-YbymL2g()), A.getHeight-impl(n0.getSize-YbymL2g()))));
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public o0 approachMeasure-3p2s80s(l l0, m0 m00, long v) {
        if(this.o.getSharedElement().getFoundMatch()) {
            O.l l1 = this.o.getBoundsAnimation().getValue();
            if(l1 == null) {
                l1 = this.o.getSharedElement().getCurrentBounds();
            }
            if(l1 != null) {
                long v1 = B.roundToIntSize-uvyYCjk(l1.getSize-NH-jbRc());
                int v2 = A.getWidth-impl(v1);
                int v3 = A.getHeight-impl(v1);
                if(v2 == 0x7FFFFFFF || v3 == 0x7FFFFFFF) {
                    throw new IllegalArgumentException(("Error: Infinite width/height is invalid. animated bounds: " + this.o.getBoundsAnimation().getValue() + ", current bounds: " + this.o.getSharedElement().getCurrentBounds()).toString());
                }
                v = c.Companion.fixed-JhjzzOo(Z7.B.coerceAtLeast(v2, 0), Z7.B.coerceAtLeast(v3, 0));
            }
        }
        N0 n00 = m00.measure-BRTryo0(v);
        long v4 = this.o.getPlaceHolderSize().calculateSize-JyjRU_E(this.o.getSharedElement().getScope().toLookaheadCoordinates(k.requireLayoutCoordinates(this)).getSize-YbymL2g(), B.IntSize(n00.getWidth(), n00.getHeight()));
        return q0.layout$default(l0, A.getWidth-impl(v4), A.getHeight-impl(v4), null, new SharedBoundsNode.place.1(this, n00), 4, null);
    }

    public final void b(GraphicsLayer graphicsLayer0) {
        if(graphicsLayer0 == null) {
            GraphicsLayer graphicsLayer1 = this.p;
            if(graphicsLayer1 != null) {
                k.requireGraphicsContext(this).releaseGraphicsLayer(graphicsLayer1);
            }
        }
        else {
            this.o.setLayer(graphicsLayer0);
        }
        this.p = graphicsLayer0;
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(androidx.compose.ui.graphics.drawscope.f f0) {
        SharedElementInternalState sharedElementInternalState0 = this.o;
        Q q0 = sharedElementInternalState0.getOverlayClip();
        Y y0 = this.o.getUserState();
        O.l l0 = this.o.getSharedElement().getCurrentBounds();
        kotlin.jvm.internal.A.checkNotNull(l0);
        sharedElementInternalState0.setClipPathInOverlay$animation_release(q0.getClipPath(y0, l0, ((androidx.compose.ui.node.Y)f0).getLayoutDirection(), k.requireDensity(this)));
        GraphicsLayer graphicsLayer0 = this.o.getLayer();
        if(graphicsLayer0 == null) {
            throw new IllegalArgumentException(("Error: Layer is null when accessed for shared bounds/element : " + this.o.getSharedElement().getKey() + ",target: " + this.o.getBoundsAnimation().getTarget() + ", is attached: " + this.isAttached()).toString());
        }
        DrawScope.record-JVtK1S4$default(((androidx.compose.ui.node.Y)f0), graphicsLayer0, 0L, new U7.l(this) {
            final androidx.compose.ui.graphics.drawscope.f $this_draw;

            {
                this.$this_draw = f0;
                SharedBoundsNode.this = sharedBoundsNode0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                ((androidx.compose.ui.node.Y)this.$this_draw).drawContent();
            }
        }, 1, null);
        if(this.o.getShouldRenderInPlace()) {
            androidx.compose.ui.graphics.layer.g.drawLayer(((androidx.compose.ui.node.Y)f0), graphicsLayer0);
        }
    }

    @Override  // androidx.compose.ui.modifier.g
    public Object getCurrent(androidx.compose.ui.modifier.c c0) {
        return g.super.getCurrent(c0);
    }

    @Override  // androidx.compose.ui.modifier.g
    public f getProvidedValues() {
        return this.q;
    }

    public final SharedElementInternalState getState() {
        return this.o;
    }

    // 去混淆评级： 低(20)
    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public boolean isMeasurementApproachInProgress-ozmzZPI(long v) {
        return this.o.getSharedElement().getFoundMatch() && this.o.getSharedElement().getScope().isTransitionActive();
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public boolean isPlacementApproachInProgress(M0 m00, N n0) {
        return ApproachLayoutModifierNode.super.isPlacementApproachInProgress(m00, n0);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int maxApproachIntrinsicHeight(d d0, J j0, int v) {
        return ApproachLayoutModifierNode.super.maxApproachIntrinsicHeight(d0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int maxApproachIntrinsicWidth(d d0, J j0, int v) {
        return ApproachLayoutModifierNode.super.maxApproachIntrinsicWidth(d0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int maxIntrinsicHeight(K k0, J j0, int v) {
        return super.maxIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int maxIntrinsicWidth(K k0, J j0, int v) {
        return super.maxIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public o0 measure-3p2s80s(q0 q00, m0 m00, long v) {
        N0 n00 = m00.measure-BRTryo0(v);
        return q0.layout$default(q00, n00.getWidth(), n00.getHeight(), null, new U7.l(this, s.Size(n00.getWidth(), n00.getHeight())) {
            final long $lookaheadSize;
            final N0 $placeable;

            {
                this.$placeable = n00;
                SharedBoundsNode.this = sharedBoundsNode0;
                this.$lookaheadSize = v;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((M0)object0));
                return L.INSTANCE;
            }

            public final void invoke(M0 m00) {
                i i0;
                N n0 = m00.getCoordinates();
                if(n0 == null) {
                    i0 = null;
                }
                else {
                    SharedBoundsNode sharedBoundsNode0 = SharedBoundsNode.this;
                    long v = this.$lookaheadSize;
                    long v1 = SharedBoundsNode.access$getRootLookaheadCoords(sharedBoundsNode0).localPositionOf-R5De75A(n0, i.Companion.getZero-F1C5BW0());
                    if(SharedBoundsNode.access$getSharedElement(sharedBoundsNode0).getCurrentBounds() == null) {
                        SharedBoundsNode.access$getSharedElement(sharedBoundsNode0).setCurrentBounds(m.Rect-tz77jQw(v1, v));
                    }
                    i0 = i.box-impl(v1);
                }
                M0.place$default(m00, this.$placeable, 0, 0, 0.0f, 4, null);
                if(i0 != null) {
                    SharedBoundsNode.access$getSharedElement(SharedBoundsNode.this).onLookaheadResult-v_w8tDc(SharedBoundsNode.this.getState(), this.$lookaheadSize, i0.unbox-impl());
                }
            }
        }, 4, null);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int minApproachIntrinsicHeight(d d0, J j0, int v) {
        return ApproachLayoutModifierNode.super.minApproachIntrinsicHeight(d0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int minApproachIntrinsicWidth(d d0, J j0, int v) {
        return ApproachLayoutModifierNode.super.minApproachIntrinsicWidth(d0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int minIntrinsicHeight(K k0, J j0, int v) {
        return super.minIntrinsicHeight(k0, j0, v);
    }

    @Override  // androidx.compose.ui.layout.ApproachLayoutModifierNode
    public int minIntrinsicWidth(K k0, J j0, int v) {
        return super.minIntrinsicWidth(k0, j0, v);
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        super.onAttach();
        this.provide(P.getModifierLocalSharedElementInternalState(), this.o);
        this.o.setParentState(((SharedElementInternalState)this.getCurrent(P.getModifierLocalSharedElementInternalState())));
        this.b(k.requireGraphicsContext(this).createGraphicsLayer());
        this.o.setLookaheadCoords(new a() {
            {
                SharedBoundsNode.this = sharedBoundsNode0;
                super(0);
            }

            public final N invoke() {
                return SharedBoundsNode.access$requireLookaheadLayoutCoordinates(SharedBoundsNode.this);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        super.onDetach();
        this.b(null);
        this.o.setParentState(null);
        this.o.setLookaheadCoords(androidx.compose.animation.SharedBoundsNode.onDetach.1.INSTANCE);

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.SharedBoundsNode.onDetach.1 extends Lambda implements a {
            public static final androidx.compose.animation.SharedBoundsNode.onDetach.1 INSTANCE;

            static {
                androidx.compose.animation.SharedBoundsNode.onDetach.1.INSTANCE = new androidx.compose.animation.SharedBoundsNode.onDetach.1();
            }

            public androidx.compose.animation.SharedBoundsNode.onDetach.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return null;
            }

            public final Void invoke() [...] // Inlined contents
        }

    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    @Override  // androidx.compose.ui.v
    public void onReset() {
        super.onReset();
        GraphicsLayer graphicsLayer0 = this.p;
        if(graphicsLayer0 != null) {
            k.requireGraphicsContext(this).releaseGraphicsLayer(graphicsLayer0);
        }
        this.b(k.requireGraphicsContext(this).createGraphicsLayer());
    }

    @Override  // androidx.compose.ui.modifier.g
    public void provide(androidx.compose.ui.modifier.c c0, Object object0) {
        g.super.provide(c0, object0);
    }

    public final void setState$animation_release(SharedElementInternalState sharedElementInternalState0) {
        if(!kotlin.jvm.internal.A.areEqual(sharedElementInternalState0, this.o)) {
            this.o = sharedElementInternalState0;
            if(this.isAttached()) {
                this.provide(P.getModifierLocalSharedElementInternalState(), sharedElementInternalState0);
                this.o.setParentState(((SharedElementInternalState)this.getCurrent(P.getModifierLocalSharedElementInternalState())));
                this.o.setLayer(this.p);
                this.o.setLookaheadCoords(new a() {
                    {
                        SharedBoundsNode.this = sharedBoundsNode0;
                        super(0);
                    }

                    public final N invoke() {
                        return SharedBoundsNode.access$requireLookaheadLayoutCoordinates(SharedBoundsNode.this);
                    }

                    @Override  // U7.a
                    public Object invoke() {
                        return this.invoke();
                    }
                });
            }
        }
    }
}

