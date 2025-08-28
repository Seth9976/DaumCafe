package androidx.compose.foundation.lazy.staggeredgrid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.layout.o0;
import g0.e;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;

public final class r implements l, o0 {
    public static final int $stable = 8;
    public final int[] a;
    public int[] b;
    public float c;
    public final o0 d;
    public boolean e;
    public final boolean f;
    public final boolean g;
    public final y h;
    public final z i;
    public final e j;
    public final int k;
    public final List l;
    public final long m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public final int r;
    public final V s;
    public final Orientation t;

    public r(int[] arr_v, int[] arr_v1, float f, o0 o00, boolean z, boolean z1, boolean z2, y y0, z z3, e e0, int v, List list0, long v1, int v2, int v3, int v4, int v5, int v6, V v7, s s0) {
        super();
        this.a = arr_v;
        this.b = arr_v1;
        this.c = f;
        this.d = o00;
        this.e = z;
        this.f = z1;
        this.g = z2;
        this.h = y0;
        this.i = z3;
        this.j = e0;
        this.k = v;
        this.l = list0;
        this.m = v1;
        this.n = v2;
        this.o = v3;
        this.p = v4;
        this.q = v5;
        this.r = v6;
        this.s = v7;
        this.t = z1 ? Orientation.Vertical : Orientation.Horizontal;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.l
    public int getAfterContentPadding() {
        return this.q;
    }

    @Override  // androidx.compose.ui.layout.o0
    public Map getAlignmentLines() {
        return this.d.getAlignmentLines();
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.l
    public int getBeforeContentPadding() {
        return this.p;
    }

    public final boolean getCanScrollBackward() {
        return this.a[0] != 0 || this.b[0] > 0;
    }

    public final boolean getCanScrollForward() {
        return this.e;
    }

    public final float getConsumedScroll() {
        return this.c;
    }

    public final V getCoroutineScope() {
        return this.s;
    }

    public final e getDensity() {
        return this.j;
    }

    public final int[] getFirstVisibleItemIndices() {
        return this.a;
    }

    public final int[] getFirstVisibleItemScrollOffsets() {
        return this.b;
    }

    @Override  // androidx.compose.ui.layout.o0
    public int getHeight() {
        return this.d.getHeight();
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.l
    public int getMainAxisItemSpacing() {
        return this.r;
    }

    public final o0 getMeasureResult() {
        return this.d;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.l
    public Orientation getOrientation() {
        return this.t;
    }

    public final boolean getRemeasureNeeded() {
        return this.g;
    }

    @Override  // androidx.compose.ui.layout.o0
    public U7.l getRulers() {
        return this.d.getRulers();
    }

    public final y getSlots() {
        return this.h;
    }

    public final z getSpanProvider() {
        return this.i;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.l
    public int getTotalItemsCount() {
        return this.k;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.l
    public int getViewportEndOffset() {
        return this.o;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.l
    public long getViewportSize-YbymL2g() {
        return this.m;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.l
    public int getViewportStartOffset() {
        return this.n;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.l
    public List getVisibleItemsInfo() {
        return this.l;
    }

    @Override  // androidx.compose.ui.layout.o0
    public int getWidth() {
        return this.d.getWidth();
    }

    public final boolean isVertical() {
        return this.f;
    }

    @Override  // androidx.compose.ui.layout.o0
    public void placeChildren() {
        this.d.placeChildren();
    }

    public final void setCanScrollForward(boolean z) {
        this.e = z;
    }

    public final void setConsumedScroll(float f) {
        this.c = f;
    }

    public final void setFirstVisibleItemScrollOffsets(int[] arr_v) {
        this.b = arr_v;
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int v) {
        if(!this.g && !this.getVisibleItemsInfo().isEmpty() && this.a.length != 0 && this.b.length != 0) {
            int v2 = this.getViewportEndOffset();
            int v3 = this.getAfterContentPadding();
            List list0 = this.getVisibleItemsInfo();
            int v4 = list0.size();
            int v5 = 0;
            while(true) {
                int v6 = 1;
                if(v5 >= v4) {
                    break;
                }
                t t0 = (t)list0.get(v5);
                if(!t0.getNonScrollableItem()) {
                    int v7 = t0.getMainAxisOffset() > 0 ? 0 : 1;
                    if(t0.getMainAxisOffset() + v > 0) {
                        v6 = 0;
                    }
                    if(v7 != v6) {
                        return false;
                    }
                    if(t0.getMainAxisOffset() <= this.getViewportStartOffset()) {
                        if(v >= 0) {
                            if(this.getViewportStartOffset() - t0.getMainAxisOffset() <= v) {
                                return false;
                            }
                            goto label_21;
                        }
                        else if(t0.getMainAxisSizeWithSpacings() + t0.getMainAxisOffset() - this.getViewportStartOffset() > -v) {
                            goto label_21;
                        }
                        return false;
                    }
                label_21:
                    if(t0.getMainAxisSizeWithSpacings() + t0.getMainAxisOffset() >= v2 - v3) {
                        if(v >= 0) {
                            if(this.getViewportEndOffset() - t0.getMainAxisOffset() <= v) {
                                return false;
                            }
                            ++v5;
                            continue;
                        }
                        else if(t0.getMainAxisSizeWithSpacings() + t0.getMainAxisOffset() - this.getViewportEndOffset() > -v) {
                            ++v5;
                            continue;
                        }
                        return false;
                    }
                    ++v5;
                    continue;
                }
                return false;
            }
            int v8 = this.b.length;
            int[] arr_v = new int[v8];
            for(int v9 = 0; v9 < v8; ++v9) {
                arr_v[v9] = this.b[v9] - v;
            }
            this.b = arr_v;
            List list1 = this.getVisibleItemsInfo();
            int v10 = list1.size();
            for(int v1 = 0; v1 < v10; ++v1) {
                ((t)list1.get(v1)).applyScrollDelta(v);
            }
            this.c = (float)v;
            if(!this.e && v > 0) {
                this.e = true;
            }
            return true;
        }
        return false;
    }
}

