package androidx.compose.foundation.lazy.grid;

import U7.l;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.g;
import androidx.compose.ui.layout.o0;
import g0.B;
import g0.e;
import java.util.List;
import java.util.Map;
import kotlin.collections.s0;
import kotlinx.coroutines.V;

public final class u implements t, o0 {
    public static final int $stable = 8;
    public final x a;
    public int b;
    public boolean c;
    public float d;
    public final boolean e;
    public final V f;
    public final e g;
    public final int h;
    public final l i;
    public final List j;
    public final int k;
    public final int l;
    public final int m;
    public final boolean n;
    public final Orientation o;
    public final int p;
    public final int q;
    public final o0 r;

    public u(x x0, int v, boolean z, float f, o0 o00, boolean z1, V v1, e e0, int v2, l l0, List list0, int v3, int v4, int v5, boolean z2, Orientation orientation0, int v6, int v7) {
        super();
        this.a = x0;
        this.b = v;
        this.c = z;
        this.d = f;
        this.e = z1;
        this.f = v1;
        this.g = e0;
        this.h = v2;
        this.i = l0;
        this.j = list0;
        this.k = v3;
        this.l = v4;
        this.m = v5;
        this.n = z2;
        this.o = orientation0;
        this.p = v6;
        this.q = v7;
        this.r = o00;
    }

    @Override  // androidx.compose.foundation.lazy.grid.t
    public int getAfterContentPadding() {
        return this.p;
    }

    @Override  // androidx.compose.ui.layout.o0
    public Map getAlignmentLines() {
        return this.r.getAlignmentLines();
    }

    @Override  // androidx.compose.foundation.lazy.grid.t
    public int getBeforeContentPadding() {
        return -this.getViewportStartOffset();
    }

    public final boolean getCanScrollBackward() {
        return (this.a == null ? 0 : this.a.getIndex()) != 0 || this.b != 0;
    }

    public final boolean getCanScrollForward() {
        return this.c;
    }

    public final float getConsumedScroll() {
        return this.d;
    }

    public final V getCoroutineScope() {
        return this.f;
    }

    public final e getDensity() {
        return this.g;
    }

    public final x getFirstVisibleLine() {
        return this.a;
    }

    public final int getFirstVisibleLineScrollOffset() {
        return this.b;
    }

    @Override  // androidx.compose.ui.layout.o0
    public int getHeight() {
        return this.r.getHeight();
    }

    @Override  // androidx.compose.foundation.lazy.grid.t
    public int getMainAxisItemSpacing() {
        return this.q;
    }

    @Override  // androidx.compose.foundation.lazy.grid.t
    public Orientation getOrientation() {
        return this.o;
    }

    public final l getPrefetchInfoRetriever() {
        return this.i;
    }

    public final boolean getRemeasureNeeded() {
        return this.e;
    }

    @Override  // androidx.compose.foundation.lazy.grid.t
    public boolean getReverseLayout() {
        return this.n;
    }

    @Override  // androidx.compose.ui.layout.o0
    public l getRulers() {
        return this.r.getRulers();
    }

    public final int getSlotsPerLine() {
        return this.h;
    }

    @Override  // androidx.compose.foundation.lazy.grid.t
    public int getTotalItemsCount() {
        return this.m;
    }

    @Override  // androidx.compose.foundation.lazy.grid.t
    public int getViewportEndOffset() {
        return this.l;
    }

    @Override  // androidx.compose.foundation.lazy.grid.t
    public long getViewportSize-YbymL2g() {
        return B.IntSize(this.getWidth(), this.getHeight());
    }

    @Override  // androidx.compose.foundation.lazy.grid.t
    public int getViewportStartOffset() {
        return this.k;
    }

    @Override  // androidx.compose.foundation.lazy.grid.t
    public List getVisibleItemsInfo() {
        return this.j;
    }

    @Override  // androidx.compose.ui.layout.o0
    public int getWidth() {
        return this.r.getWidth();
    }

    @Override  // androidx.compose.ui.layout.o0
    public void placeChildren() {
        this.r.placeChildren();
    }

    public final void setCanScrollForward(boolean z) {
        this.c = z;
    }

    public final void setConsumedScroll(float f) {
        this.d = f;
    }

    public final void setFirstVisibleLineScrollOffset(int v) {
        this.b = v;
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int v) {
        int v1 = 0;
        if(!this.e && !this.getVisibleItemsInfo().isEmpty()) {
            x x0 = this.a;
            if(x0 != null) {
                int v2 = this.b - v;
                if(v2 >= 0 && v2 < x0.getMainAxisSizeWithSpacings()) {
                    v v3 = (v)s0.first(this.getVisibleItemsInfo());
                    v v4 = (v)s0.last(this.getVisibleItemsInfo());
                    if(!v3.getNonScrollableItem() && !v4.getNonScrollableItem()) {
                        if(v >= 0) {
                            if(Math.min(this.getViewportStartOffset() - g.offsetOnMainAxis(v3, this.getOrientation()), this.getViewportEndOffset() - g.offsetOnMainAxis(v4, this.getOrientation())) > v) {
                            label_13:
                                this.b -= v;
                                List list0 = this.getVisibleItemsInfo();
                                int v5 = list0.size();
                                while(v1 < v5) {
                                    ((v)list0.get(v1)).applyScrollDelta(v);
                                    ++v1;
                                }
                                this.d = (float)v;
                                v1 = 1;
                                if(!this.c && v > 0) {
                                    this.c = true;
                                }
                            }
                        }
                        else if(Math.min(v3.getMainAxisSizeWithSpacings() + g.offsetOnMainAxis(v3, this.getOrientation()) - this.getViewportStartOffset(), v4.getMainAxisSizeWithSpacings() + g.offsetOnMainAxis(v4, this.getOrientation()) - this.getViewportEndOffset()) > -v) {
                            goto label_13;
                        }
                    }
                }
            }
        }
        return v1 != 0;
    }
}

