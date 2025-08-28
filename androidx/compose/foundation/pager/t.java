package androidx.compose.foundation.pager;

import U7.l;
import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.p;
import androidx.compose.ui.layout.o0;
import g0.B;
import java.util.List;
import java.util.Map;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.jvm.internal.s;
import kotlinx.coroutines.V;

public final class t implements o, o0 {
    public static final int $stable = 8;
    public final List a;
    public final int b;
    public final int c;
    public final int d;
    public final Orientation e;
    public final int f;
    public final int g;
    public final boolean h;
    public final int i;
    public final f j;
    public final f k;
    public float l;
    public int m;
    public boolean n;
    public final p o;
    public final boolean p;
    public final List q;
    public final List r;
    public final V s;
    public final o0 t;

    public t(List list0, int v, int v1, int v2, Orientation orientation0, int v3, int v4, boolean z, int v5, f f0, f f1, float f2, int v6, boolean z1, p p0, o0 o00, boolean z2, List list1, List list2, V v7) {
        super();
        this.a = list0;
        this.b = v;
        this.c = v1;
        this.d = v2;
        this.e = orientation0;
        this.f = v3;
        this.g = v4;
        this.h = z;
        this.i = v5;
        this.j = f0;
        this.k = f1;
        this.l = f2;
        this.m = v6;
        this.n = z1;
        this.o = p0;
        this.p = z2;
        this.q = list1;
        this.r = list2;
        this.s = v7;
        this.t = o00;
    }

    public t(List list0, int v, int v1, int v2, Orientation orientation0, int v3, int v4, boolean z, int v5, f f0, f f1, float f2, int v6, boolean z1, p p0, o0 o00, boolean z2, List list1, List list2, V v7, int v8, s s0) {
        this(list0, v, v1, v2, orientation0, v3, v4, z, v5, f0, f1, f2, v6, z1, p0, o00, z2, ((v8 & 0x20000) == 0 ? list1 : h0.emptyList()), ((v8 & 0x40000) == 0 ? list2 : h0.emptyList()), v7);
    }

    @Override  // androidx.compose.foundation.pager.o
    public int getAfterContentPadding() {
        return this.d;
    }

    @Override  // androidx.compose.ui.layout.o0
    public Map getAlignmentLines() {
        return this.t.getAlignmentLines();
    }

    @Override  // androidx.compose.foundation.pager.o
    public int getBeforeContentPadding() {
        return -this.getViewportStartOffset();
    }

    @Override  // androidx.compose.foundation.pager.o
    public int getBeyondViewportPageCount() {
        return this.i;
    }

    public final boolean getCanScrollBackward() {
        return (this.j == null ? 0 : this.j.getIndex()) != 0 || this.m != 0;
    }

    public final boolean getCanScrollForward() {
        return this.n;
    }

    public final V getCoroutineScope() {
        return this.s;
    }

    public final f getCurrentPage() {
        return this.k;
    }

    public final float getCurrentPageOffsetFraction() {
        return this.l;
    }

    public final List getExtraPagesAfter() {
        return this.r;
    }

    public final List getExtraPagesBefore() {
        return this.q;
    }

    public final f getFirstVisiblePage() {
        return this.j;
    }

    public final int getFirstVisiblePageScrollOffset() {
        return this.m;
    }

    @Override  // androidx.compose.ui.layout.o0
    public int getHeight() {
        return this.t.getHeight();
    }

    @Override  // androidx.compose.foundation.pager.o
    public Orientation getOrientation() {
        return this.e;
    }

    @Override  // androidx.compose.foundation.pager.o
    public int getPageSize() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.pager.o
    public int getPageSpacing() {
        return this.c;
    }

    public final boolean getRemeasureNeeded() {
        return this.p;
    }

    @Override  // androidx.compose.foundation.pager.o
    public boolean getReverseLayout() {
        return this.h;
    }

    @Override  // androidx.compose.ui.layout.o0
    public l getRulers() {
        return this.t.getRulers();
    }

    @Override  // androidx.compose.foundation.pager.o
    public p getSnapPosition() {
        return this.o;
    }

    @Override  // androidx.compose.foundation.pager.o
    public int getViewportEndOffset() {
        return this.g;
    }

    @Override  // androidx.compose.foundation.pager.o
    public long getViewportSize-YbymL2g() {
        return B.IntSize(this.getWidth(), this.getHeight());
    }

    @Override  // androidx.compose.foundation.pager.o
    public int getViewportStartOffset() {
        return this.f;
    }

    @Override  // androidx.compose.foundation.pager.o
    public List getVisiblePagesInfo() {
        return this.a;
    }

    @Override  // androidx.compose.ui.layout.o0
    public int getWidth() {
        return this.t.getWidth();
    }

    @Override  // androidx.compose.ui.layout.o0
    public void placeChildren() {
        this.t.placeChildren();
    }

    public final void setCanScrollForward(boolean z) {
        this.n = z;
    }

    public final void setCurrentPageOffsetFraction(float f) {
        this.l = f;
    }

    public final void setFirstVisiblePageScrollOffset(int v) {
        this.m = v;
    }

    public final boolean tryToApplyScrollWithoutRemeasure(int v) {
        int v1 = this.getPageSpacing() + this.getPageSize();
        int v2 = 0;
        if(!this.p && !this.getVisiblePagesInfo().isEmpty() && this.j != null) {
            int v3 = this.m - v;
            if(v3 >= 0 && v3 < v1) {
                float f = v1 == 0 ? 0.0f : ((float)v) / ((float)v1);
                float f1 = this.l - f;
                if(this.k != null && f1 < 0.5f && f1 > -0.5f) {
                    f f2 = (f)s0.first(this.getVisiblePagesInfo());
                    f f3 = (f)s0.last(this.getVisiblePagesInfo());
                    if(v >= 0) {
                        if(Math.min(this.getViewportStartOffset() - f2.getOffset(), this.getViewportEndOffset() - f3.getOffset()) > v) {
                        label_14:
                            this.l -= f;
                            this.m -= v;
                            List list0 = this.getVisiblePagesInfo();
                            int v4 = list0.size();
                            for(int v5 = 0; v5 < v4; ++v5) {
                                ((f)list0.get(v5)).applyScrollDelta(v);
                            }
                            List list1 = this.q;
                            int v6 = list1.size();
                            for(int v7 = 0; v7 < v6; ++v7) {
                                ((f)list1.get(v7)).applyScrollDelta(v);
                            }
                            List list2 = this.r;
                            int v8 = list2.size();
                            while(v2 < v8) {
                                ((f)list2.get(v2)).applyScrollDelta(v);
                                ++v2;
                            }
                            v2 = 1;
                            if(!this.n && v > 0) {
                                this.n = true;
                            }
                        }
                    }
                    else if(Math.min(f2.getOffset() + v1 - this.getViewportStartOffset(), f3.getOffset() + v1 - this.getViewportEndOffset()) > -v) {
                        goto label_14;
                    }
                }
            }
        }
        return v2 != 0;
    }
}

