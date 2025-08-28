package androidx.compose.ui.draw;

import U7.a;
import U7.l;
import androidx.compose.ui.graphics.drawscope.f;
import androidx.compose.ui.graphics.u0;
import androidx.compose.ui.node.N0;
import androidx.compose.ui.node.O0;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.s;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.v;
import g0.B;
import kotlin.jvm.internal.A;

public final class CacheDrawModifierNodeImpl extends v implements d, e, N0 {
    public final CacheDrawScope o;
    public boolean p;
    public p q;
    public l r;

    public CacheDrawModifierNodeImpl(CacheDrawScope cacheDrawScope0, l l0) {
        super();
        this.o = cacheDrawScope0;
        this.r = l0;
        cacheDrawScope0.setCacheParams$ui_release(this);
        cacheDrawScope0.setGraphicsContextProvider$ui_release(new a() {
            {
                CacheDrawModifierNodeImpl.this = cacheDrawModifierNodeImpl0;
                super(0);
            }

            public final u0 invoke() {
                return CacheDrawModifierNodeImpl.this.getGraphicsContext();
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }
        });
    }

    @Override  // androidx.compose.ui.draw.e
    public void draw(f f0) {
        CacheDrawScope cacheDrawScope0 = this.o;
        if(!this.p) {
            cacheDrawScope0.setDrawResult$ui_release(null);
            cacheDrawScope0.setContentDrawScope$ui_release(f0);
            O0.observeReads(this, new CacheDrawModifierNodeImpl.getOrBuildCachedDrawBlock.1.1(this, cacheDrawScope0));
            if(cacheDrawScope0.getDrawResult$ui_release() == null) {
                throw androidx.compose.ui.contentcapture.a.y("DrawResult not defined, did you forget to call onDraw?");
            }
            this.p = true;
        }
        j j0 = cacheDrawScope0.getDrawResult$ui_release();
        A.checkNotNull(j0);
        j0.getBlock$ui_release().invoke(f0);
    }

    public final l getBlock() {
        return this.r;
    }

    @Override  // androidx.compose.ui.draw.d
    public g0.e getDensity() {
        return k.requireDensity(this);
    }

    public final u0 getGraphicsContext() {
        p p0 = this.q;
        if(p0 == null) {
            p0 = new p();
            this.q = p0;
        }
        if(p0.getGraphicsContext() == null) {
            p0.setGraphicsContext(k.requireGraphicsContext(this));
        }
        return p0;
    }

    @Override  // androidx.compose.ui.draw.d
    public LayoutDirection getLayoutDirection() {
        return k.requireLayoutDirection(this);
    }

    @Override  // androidx.compose.ui.draw.d
    public long getSize-NH-jbRc() {
        return B.toSize-ozmzZPI(k.requireCoordinator-64DMado(this, 0x80).getSize-YbymL2g());
    }

    @Override  // androidx.compose.ui.draw.e
    public void invalidateDrawCache() {
        p p0 = this.q;
        if(p0 != null) {
            p0.releaseGraphicsLayers();
        }
        this.p = false;
        this.o.setDrawResult$ui_release(null);
        s.invalidateDraw(this);
    }

    @Override  // androidx.compose.ui.v
    public void onDetach() {
        super.onDetach();
        p p0 = this.q;
        if(p0 != null) {
            p0.releaseGraphicsLayers();
        }
    }

    @Override  // androidx.compose.ui.draw.e
    public void onMeasureResultChanged() {
        this.invalidateDrawCache();
    }

    @Override  // androidx.compose.ui.node.N0
    public void onObservedReadsChanged() {
        this.invalidateDrawCache();
    }

    public final void setBlock(l l0) {
        this.r = l0;
        this.invalidateDrawCache();
    }
}

