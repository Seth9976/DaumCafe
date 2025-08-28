package androidx.compose.foundation.lazy;

import U7.l;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.o0;
import g0.B;
import g0.e;
import java.util.List;
import java.util.Map;
import kotlin.collections.s0;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;

public final class o implements n, o0 {
    public static final int $stable = 8;
    public final p a;
    public int b;
    public boolean c;
    public float d;
    public final float e;
    public final boolean f;
    public final V g;
    public final e h;
    public final long i;
    public final List j;
    public final int k;
    public final int l;
    public final int m;
    public final boolean n;
    public final Orientation o;
    public final int p;
    public final int q;
    public final o0 r;

    public o(p p0, int v, boolean z, float f, o0 o00, float f1, boolean z1, V v1, e e0, long v2, List list0, int v3, int v4, int v5, boolean z2, Orientation orientation0, int v6, int v7, s s0) {
        super();
        this.a = p0;
        this.b = v;
        this.c = z;
        this.d = f;
        this.e = f1;
        this.f = z1;
        this.g = v1;
        this.h = e0;
        this.i = v2;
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

    @Override  // androidx.compose.foundation.lazy.n
    public int getAfterContentPadding() {
        return this.p;
    }

    @Override  // androidx.compose.ui.layout.o0
    public Map getAlignmentLines() {
        return this.r.getAlignmentLines();
    }

    @Override  // androidx.compose.foundation.lazy.n
    public int getBeforeContentPadding() {
        return -this.getViewportStartOffset();
    }

    public final boolean getCanScrollBackward() {
        return (this.a == null ? 0 : this.a.getIndex()) != 0 || this.b != 0;
    }

    public final boolean getCanScrollForward() {
        return this.c;
    }

    public final long getChildConstraints-msEJaDk() {
        return this.i;
    }

    public final float getConsumedScroll() {
        return this.d;
    }

    public final V getCoroutineScope() {
        return this.g;
    }

    public final e getDensity() {
        return this.h;
    }

    public final p getFirstVisibleItem() {
        return this.a;
    }

    public final int getFirstVisibleItemScrollOffset() {
        return this.b;
    }

    @Override  // androidx.compose.ui.layout.o0
    public int getHeight() {
        return this.r.getHeight();
    }

    @Override  // androidx.compose.foundation.lazy.n
    public int getMainAxisItemSpacing() {
        return this.q;
    }

    @Override  // androidx.compose.foundation.lazy.n
    public Orientation getOrientation() {
        return this.o;
    }

    public final boolean getRemeasureNeeded() {
        return this.f;
    }

    @Override  // androidx.compose.foundation.lazy.n
    public boolean getReverseLayout() {
        return this.n;
    }

    @Override  // androidx.compose.ui.layout.o0
    public l getRulers() {
        return this.r.getRulers();
    }

    public final float getScrollBackAmount() {
        return this.e;
    }

    @Override  // androidx.compose.foundation.lazy.n
    public int getTotalItemsCount() {
        return this.m;
    }

    @Override  // androidx.compose.foundation.lazy.n
    public int getViewportEndOffset() {
        return this.l;
    }

    @Override  // androidx.compose.foundation.lazy.n
    public long getViewportSize-YbymL2g() {
        return B.IntSize(this.getWidth(), this.getHeight());
    }

    @Override  // androidx.compose.foundation.lazy.n
    public int getViewportStartOffset() {
        return this.k;
    }

    @Override  // androidx.compose.foundation.lazy.n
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

    public final void setFirstVisibleItemScrollOffset(int v) {
        this.b = v;
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int v, boolean z) {
        int v1 = 0;
        if(!this.f && !this.getVisibleItemsInfo().isEmpty()) {
            p p0 = this.a;
            if(p0 != null) {
                int v2 = this.b - v;
                if(v2 >= 0 && v2 < p0.getMainAxisSizeWithSpacings()) {
                    p p1 = (p)s0.first(this.getVisibleItemsInfo());
                    p p2 = (p)s0.last(this.getVisibleItemsInfo());
                    if(!p1.getNonScrollableItem() && !p2.getNonScrollableItem()) {
                        if(v >= 0) {
                            if(Math.min(this.getViewportStartOffset() - p1.getOffset(), this.getViewportEndOffset() - p2.getOffset()) > v) {
                            label_13:
                                this.b -= v;
                                List list0 = this.getVisibleItemsInfo();
                                int v3 = list0.size();
                                while(v1 < v3) {
                                    ((p)list0.get(v1)).applyScrollDelta(v, z);
                                    ++v1;
                                }
                                this.d = (float)v;
                                v1 = 1;
                                if(!this.c && v > 0) {
                                    this.c = true;
                                }
                            }
                        }
                        else if(Math.min(p1.getMainAxisSizeWithSpacings() + p1.getOffset() - this.getViewportStartOffset(), p2.getMainAxisSizeWithSpacings() + p2.getOffset() - this.getViewportEndOffset()) > -v) {
                            goto label_13;
                        }
                    }
                }
            }
        }
        return v1 != 0;
    }
}

