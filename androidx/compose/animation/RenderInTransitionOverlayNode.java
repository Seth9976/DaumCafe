package androidx.compose.animation;

import U7.a;
import U7.l;
import U7.p;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.modifier.c;
import androidx.compose.ui.modifier.g;
import androidx.compose.ui.node.Y;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.r;
import androidx.compose.ui.v;
import kotlin.L;

public final class RenderInTransitionOverlayNode extends v implements g, r {
    public static final int $stable = 8;
    public SharedTransitionScopeImpl o;
    public a p;
    public p q;
    public final z0 r;
    public M s;

    public RenderInTransitionOverlayNode(SharedTransitionScopeImpl sharedTransitionScopeImpl0, a a0, float f, p p0) {
        super();
        this.o = sharedTransitionScopeImpl0;
        this.p = a0;
        this.q = p0;
        this.r = U0.mutableFloatStateOf(f);
    }

    @Override  // androidx.compose.ui.node.r
    public void draw(f f0) {
        GraphicsLayer graphicsLayer0 = this.getLayer();
        if(graphicsLayer0 == null) {
            throw new IllegalArgumentException("Error: layer never initialized");
        }
        DrawScope.record-JVtK1S4$default(f0, graphicsLayer0, 0L, new l() {
            final f $this_draw;

            {
                this.$this_draw = f0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((DrawScope)object0));
                return L.INSTANCE;
            }

            public final void invoke(DrawScope drawScope0) {
                ((Y)this.$this_draw).drawContent();
            }
        }, 1, null);
        if(!((Boolean)this.p.invoke()).booleanValue()) {
            androidx.compose.ui.graphics.layer.g.drawLayer(f0, graphicsLayer0);
        }
    }

    public final p getClipInOverlay() {
        return this.q;
    }

    @Override  // androidx.compose.ui.modifier.g
    public Object getCurrent(c c0) {
        return g.super.getCurrent(c0);
    }

    public final GraphicsLayer getLayer() {
        return this.s == null ? null : this.s.getLayer();
    }

    public final SharedElementInternalState getParentState() {
        return (SharedElementInternalState)this.getCurrent(P.getModifierLocalSharedElementInternalState());
    }

    @Override  // androidx.compose.ui.modifier.g
    public androidx.compose.ui.modifier.f getProvidedValues() {
        return g.super.getProvidedValues();
    }

    public final a getRenderInOverlay() {
        return this.p;
    }

    public final SharedTransitionScopeImpl getSharedScope() {
        return this.o;
    }

    public final float getZIndexInOverlay() {
        return this.r.getFloatValue();
    }

    @Override  // androidx.compose.ui.v
    public void onAttach() {
        M m0 = new M(this, k.requireGraphicsContext(this).createGraphicsLayer());
        this.o.onLayerRendererCreated$animation_release(m0);
        this.s = m0;
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        M m0 = this.s;
        if(m0 != null) {
            this.o.onLayerRendererRemoved$animation_release(m0);
            k.requireGraphicsContext(this).releaseGraphicsLayer(m0.getLayer());
        }
    }

    @Override  // androidx.compose.ui.node.r
    public void onMeasureResultChanged() {
        r.super.onMeasureResultChanged();
    }

    @Override  // androidx.compose.ui.modifier.g
    public void provide(c c0, Object object0) {
        g.super.provide(c0, object0);
    }

    public final void setClipInOverlay(p p0) {
        this.q = p0;
    }

    public final void setRenderInOverlay(a a0) {
        this.p = a0;
    }

    public final void setSharedScope(SharedTransitionScopeImpl sharedTransitionScopeImpl0) {
        this.o = sharedTransitionScopeImpl0;
    }

    public final void setZIndexInOverlay(float f) {
        this.r.setFloatValue(f);
    }
}

