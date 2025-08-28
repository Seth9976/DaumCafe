package androidx.compose.animation;

import B.e;
import O.i;
import O.l;
import U7.a;
import androidx.compose.runtime.D0;
import androidx.compose.runtime.S1;
import androidx.compose.runtime.p1;
import androidx.compose.runtime.z0;
import androidx.compose.ui.graphics.U0;
import androidx.compose.ui.graphics.Z;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.b;
import androidx.compose.ui.graphics.drawscope.d;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.graphics.layer.g;
import androidx.compose.ui.layout.N;
import g0.B;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class SharedElementInternalState implements H, p1 {
    public static final int $stable = 8;
    public final z0 b;
    public final D0 c;
    public final D0 d;
    public final D0 e;
    public final D0 f;
    public final D0 g;
    public final D0 h;
    public final D0 i;
    public U0 j;
    public a k;
    public SharedElementInternalState l;
    public final D0 m;

    public SharedElementInternalState(SharedElement sharedElement0, BoundsAnimation boundsAnimation0, V v0, boolean z, Q q0, boolean z1, Y y0, float f) {
        super();
        this.b = androidx.compose.runtime.U0.mutableFloatStateOf(f);
        this.c = S1.mutableStateOf$default(Boolean.valueOf(z1), null, 2, null);
        this.d = S1.mutableStateOf$default(sharedElement0, null, 2, null);
        this.e = S1.mutableStateOf$default(boundsAnimation0, null, 2, null);
        this.f = S1.mutableStateOf$default(v0, null, 2, null);
        this.g = S1.mutableStateOf$default(Boolean.valueOf(z), null, 2, null);
        this.h = S1.mutableStateOf$default(q0, null, 2, null);
        this.i = S1.mutableStateOf$default(y0, null, 2, null);
        this.k = androidx.compose.animation.SharedElementInternalState.lookaheadCoords.1.INSTANCE;
        this.m = S1.mutableStateOf$default(null, null, 2, null);

        @Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0001\n\u0000\u0010\u0000\u001A\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, d2 = {"<anonymous>", "", "invoke"}, k = 3, mv = {1, 8, 0}, xi = 0x30)
        final class androidx.compose.animation.SharedElementInternalState.lookaheadCoords.1 extends Lambda implements a {
            public static final androidx.compose.animation.SharedElementInternalState.lookaheadCoords.1 INSTANCE;

            static {
                androidx.compose.animation.SharedElementInternalState.lookaheadCoords.1.INSTANCE = new androidx.compose.animation.SharedElementInternalState.lookaheadCoords.1();
            }

            public androidx.compose.animation.SharedElementInternalState.lookaheadCoords.1() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return null;
            }

            public final Void invoke() [...] // Inlined contents
        }

    }

    public final long calculateLookaheadOffset-F1C5BW0() {
        Object object0 = this.k.invoke();
        if(object0 == null) {
            throw new IllegalArgumentException("Error: lookahead coordinates is null.");
        }
        return this.getSharedElement().getScope().getLookaheadRoot$animation_release().localPositionOf-R5De75A(((N)object0), i.Companion.getZero-F1C5BW0());
    }

    @Override  // androidx.compose.animation.H
    public void drawInOverlay(DrawScope drawScope0) {
        GraphicsLayer graphicsLayer0 = this.getLayer();
        if(graphicsLayer0 == null) {
            return;
        }
        if(this.getShouldRenderInOverlay$animation_release()) {
            if(this.getSharedElement().getCurrentBounds() == null) {
                throw new IllegalArgumentException("Error: current bounds not set yet.");
            }
            l l0 = this.getSharedElement().getCurrentBounds();
            L l1 = null;
            i i0 = l0 == null ? null : i.box-impl(l0.getTopLeft-F1C5BW0());
            A.checkNotNull(i0);
            long v = i0.unbox-impl();
            float f = i.getX-impl(v);
            float f1 = i.getY-impl(v);
            U0 u00 = this.j;
            if(u00 != null) {
                int v1 = Z.Companion.getIntersect-rtfAjoo();
                b b0 = (b)drawScope0.getDrawContext();
                long v2 = b0.getSize-NH-jbRc();
                b0.getCanvas().save();
                try {
                    ((d)b0.getTransform()).clipPath-mtrdD-E(u00, v1);
                    ((d)((b)drawScope0.getDrawContext()).getTransform()).translate(f, f1);
                    try {
                        g.drawLayer(drawScope0, graphicsLayer0);
                    }
                    catch(Throwable throwable1) {
                        ((d)((b)drawScope0.getDrawContext()).getTransform()).translate(-f, -f1);
                        throw throwable1;
                    }
                    ((d)((b)drawScope0.getDrawContext()).getTransform()).translate(-f, -f1);
                }
                catch(Throwable throwable0) {
                    e.A(b0, v2);
                    throw throwable0;
                }
                e.A(b0, v2);
                l1 = L.INSTANCE;
            }
            if(l1 == null) {
                ((d)((b)drawScope0.getDrawContext()).getTransform()).translate(f, f1);
                try {
                    g.drawLayer(drawScope0, graphicsLayer0);
                }
                catch(Throwable throwable2) {
                    ((d)((b)drawScope0.getDrawContext()).getTransform()).translate(-f, -f1);
                    throw throwable2;
                }
                ((d)((b)drawScope0.getDrawContext()).getTransform()).translate(-f, -f1);
            }
        }
    }

    public final BoundsAnimation getBoundsAnimation() {
        return (BoundsAnimation)this.e.getValue();
    }

    public final U0 getClipPathInOverlay$animation_release() {
        return this.j;
    }

    public final GraphicsLayer getLayer() {
        return (GraphicsLayer)this.m.getValue();
    }

    public final a getLookaheadCoords() {
        return this.k;
    }

    public final long getNonNullLookaheadSize-NH-jbRc() {
        Object object0 = this.k.invoke();
        if(object0 == null) {
            throw new IllegalArgumentException(("Error: lookahead coordinates is null for " + this.getSharedElement().getKey() + '.').toString());
        }
        return B.toSize-ozmzZPI(((N)object0).getSize-YbymL2g());
    }

    public final Q getOverlayClip() {
        return (Q)this.h.getValue();
    }

    @Override  // androidx.compose.animation.H
    public SharedElementInternalState getParentState() {
        return this.l;
    }

    public final V getPlaceHolderSize() {
        return (V)this.f.getValue();
    }

    public final boolean getRenderInOverlayDuringTransition() {
        return ((Boolean)this.c.getValue()).booleanValue();
    }

    public final boolean getRenderOnlyWhenVisible() {
        return ((Boolean)this.g.getValue()).booleanValue();
    }

    public final SharedElement getSharedElement() {
        return (SharedElement)this.d.getValue();
    }

    // 去混淆评级： 低(40)
    public final boolean getShouldRenderInOverlay$animation_release() {
        return (A.areEqual(this.getSharedElement().getTargetBoundsProvider$animation_release(), this) || !this.getRenderOnlyWhenVisible()) && this.getSharedElement().getFoundMatch() && this.getRenderInOverlayDuringTransition();
    }

    // 去混淆评级： 低(40)
    public final boolean getShouldRenderInPlace() {
        return !this.getSharedElement().getFoundMatch() || !this.getShouldRenderInOverlay$animation_release() && (A.areEqual(this.getSharedElement().getTargetBoundsProvider$animation_release(), this) || !this.getRenderOnlyWhenVisible());
    }

    public final boolean getTarget() {
        return this.getBoundsAnimation().getTarget();
    }

    public final Y getUserState() {
        return (Y)this.i.getValue();
    }

    @Override  // androidx.compose.animation.H
    public float getZIndex() {
        return this.b.getFloatValue();
    }

    @Override  // androidx.compose.runtime.p1
    public void onAbandoned() {
    }

    @Override  // androidx.compose.runtime.p1
    public void onForgotten() {
        this.getSharedElement().getScope().onStateRemoved$animation_release(this);
        this.getSharedElement().updateTargetBoundsProvider();
    }

    @Override  // androidx.compose.runtime.p1
    public void onRemembered() {
        this.getSharedElement().getScope().onStateAdded$animation_release(this);
        this.getSharedElement().updateTargetBoundsProvider();
    }

    public final void setBoundsAnimation(BoundsAnimation boundsAnimation0) {
        this.e.setValue(boundsAnimation0);
    }

    public final void setClipPathInOverlay$animation_release(U0 u00) {
        this.j = u00;
    }

    public final void setLayer(GraphicsLayer graphicsLayer0) {
        this.m.setValue(graphicsLayer0);
    }

    public final void setLookaheadCoords(a a0) {
        this.k = a0;
    }

    public final void setOverlayClip(Q q0) {
        this.h.setValue(q0);
    }

    public void setParentState(SharedElementInternalState sharedElementInternalState0) {
        this.l = sharedElementInternalState0;
    }

    public final void setPlaceHolderSize(V v0) {
        this.f.setValue(v0);
    }

    public final void setRenderInOverlayDuringTransition(boolean z) {
        this.c.setValue(Boolean.valueOf(z));
    }

    public final void setRenderOnlyWhenVisible(boolean z) {
        this.g.setValue(Boolean.valueOf(z));
    }

    public final void setSharedElement(SharedElement sharedElement0) {
        this.d.setValue(sharedElement0);
    }

    public final void setUserState(Y y0) {
        this.i.setValue(y0);
    }

    public void setZIndex(float f) {
        this.b.setFloatValue(f);
    }
}

