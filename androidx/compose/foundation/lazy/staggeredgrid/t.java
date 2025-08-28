package androidx.compose.foundation.lazy.staggeredgrid;

import Z7.B;
import androidx.compose.foundation.lazy.layout.D;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.S;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import g0.u;
import g0.v;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.s;

public final class t implements S, f {
    public static final int $stable = 8;
    public final int a;
    public final Object b;
    public final List c;
    public final boolean d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final Object i;
    public final D j;
    public final long k;
    public boolean l;
    public final int m;
    public final int n;
    public final int o;
    public int p;
    public int q;
    public int r;
    public boolean s;
    public final long t;
    public long u;

    public t(int v, Object object0, List list0, boolean z, int v1, int v2, int v3, int v4, int v5, Object object1, D d0, long v6, s s0) {
        super();
        Integer integer1;
        this.a = v;
        this.b = object0;
        this.c = list0;
        this.d = z;
        this.e = v2;
        this.f = v3;
        this.g = v4;
        this.h = v5;
        this.i = object1;
        this.j = d0;
        this.k = v6;
        this.l = true;
        Integer integer0 = null;
        int v8 = 0;
        if(list0.isEmpty()) {
            integer1 = null;
        }
        else {
            N0 n00 = (N0)list0.get(0);
            integer1 = (int)(this.isVertical() ? n00.getHeight() : n00.getWidth());
            int v9 = h0.getLastIndex(list0);
            if(1 <= v9) {
                for(int v10 = 1; true; ++v10) {
                    N0 n01 = (N0)list0.get(v10);
                    Integer integer2 = (int)(this.isVertical() ? n01.getHeight() : n01.getWidth());
                    if(integer2.compareTo(integer1) > 0) {
                        integer1 = integer2;
                    }
                    if(v10 == v9) {
                        break;
                    }
                }
            }
        }
        int v11 = integer1 == null ? 0 : ((int)integer1);
        this.m = v11;
        this.n = B.coerceAtLeast(v11 + v1, 0);
        List list1 = this.c;
        if(!list1.isEmpty()) {
            N0 n02 = (N0)list1.get(0);
            Integer integer3 = (int)(this.isVertical() ? n02.getWidth() : n02.getHeight());
            int v12 = h0.getLastIndex(list1);
            if(1 <= v12) {
                for(int v7 = 1; true; ++v7) {
                    N0 n03 = (N0)list1.get(v7);
                    Integer integer4 = (int)(this.isVertical() ? n03.getWidth() : n03.getHeight());
                    if(integer4.compareTo(integer3) > 0) {
                        integer3 = integer4;
                    }
                    if(v7 == v12) {
                        break;
                    }
                }
            }
            integer0 = integer3;
        }
        if(integer0 != null) {
            v8 = (int)integer0;
        }
        this.o = v8;
        this.p = -1;
        this.t = this.isVertical() ? g0.B.IntSize(v8, this.m) : g0.B.IntSize(this.m, v8);
        this.u = u.Companion.getZero-nOcc-ac();
    }

    // 去混淆评级： 低(20)
    public final int a(long v) {
        return this.isVertical() ? u.getY-impl(v) : u.getX-impl(v);
    }

    public final void applyScrollDelta(int v) {
        if(this.getNonScrollableItem()) {
            return;
        }
        long v1 = this.getOffset-nOcc-ac();
        this.u = v.IntOffset((this.isVertical() ? u.getX-impl(v1) : u.getX-impl(v1) + v), (this.isVertical() ? u.getY-impl(v1) + v : u.getY-impl(v1)));
        int v2 = this.getPlaceablesCount();
        for(int v3 = 0; v3 < v2; ++v3) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation0 = this.j.getAnimation(this.getKey(), v3);
            if(lazyLayoutItemAnimation0 != null) {
                long v4 = lazyLayoutItemAnimation0.getRawOffset-nOcc-ac();
                lazyLayoutItemAnimation0.setRawOffset--gyyYBs(v.IntOffset((this.isVertical() ? u.getX-impl(v4) : u.getX-impl(v4) + v), (this.isVertical() ? u.getY-impl(v4) + v : u.getY-impl(v4))));
            }
        }
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public long getConstraints-msEJaDk() {
        return this.k;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.f
    public Object getContentType() {
        return this.i;
    }

    public final int getCrossAxisSize() {
        return this.o;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.f, androidx.compose.foundation.lazy.layout.S
    public int getIndex() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.f, androidx.compose.foundation.lazy.layout.S
    public Object getKey() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.f, androidx.compose.foundation.lazy.layout.S
    public int getLane() {
        return this.e;
    }

    public final int getMainAxisOffset() {
        return this.isVertical() ? u.getY-impl(this.getOffset-nOcc-ac()) : u.getX-impl(this.getOffset-nOcc-ac());
    }

    public final int getMainAxisSize() {
        return this.m;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public int getMainAxisSizeWithSpacings() {
        return this.n;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public boolean getNonScrollableItem() {
        return this.s;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public long getOffset-Bjo55l4(int v) {
        return this.getOffset-nOcc-ac();
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.f
    public long getOffset-nOcc-ac() {
        return this.u;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public Object getParentData(int v) {
        return ((N0)this.c.get(v)).getParentData();
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public int getPlaceablesCount() {
        return this.c.size();
    }

    @Override  // androidx.compose.foundation.lazy.staggeredgrid.f
    public long getSize-YbymL2g() {
        return this.t;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public int getSpan() {
        return this.f;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public boolean isVertical() {
        return this.d;
    }

    public final boolean isVisible() {
        return this.l;
    }

    public final void place(M0 m00, n n0) {
        GraphicsLayer graphicsLayer0;
        if(this.p == -1) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list0 = this.c;
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            N0 n00 = (N0)list0.get(v1);
            int v2 = this.q;
            int v3 = this.isVertical() ? n00.getHeight() : n00.getWidth();
            int v4 = this.r;
            long v5 = this.getOffset-nOcc-ac();
            LazyLayoutItemAnimation lazyLayoutItemAnimation0 = this.j.getAnimation(this.getKey(), v1);
            if(lazyLayoutItemAnimation0 == null) {
                graphicsLayer0 = null;
            }
            else {
                long v6 = u.plus-qkQi6aY(v5, lazyLayoutItemAnimation0.getPlacementDelta-nOcc-ac());
                if(this.a(v5) <= v2 - v3 && this.a(v6) <= v2 - v3 || this.a(v5) >= v4 && this.a(v6) >= v4) {
                    lazyLayoutItemAnimation0.cancelPlacementAnimation();
                }
                graphicsLayer0 = lazyLayoutItemAnimation0.getLayer();
                v5 = v6;
            }
            if(n0.getReverseLayout()) {
                v5 = v.IntOffset((this.isVertical() ? u.getX-impl(v5) : this.p - u.getX-impl(v5) - (this.isVertical() ? n00.getHeight() : n00.getWidth())), (this.isVertical() ? this.p - u.getY-impl(v5) - (this.isVertical() ? n00.getHeight() : n00.getWidth()) : u.getY-impl(v5)));
            }
            long v7 = u.plus-qkQi6aY(v5, n0.getContentOffset-nOcc-ac());
            if(lazyLayoutItemAnimation0 != null) {
                lazyLayoutItemAnimation0.setFinalOffset--gyyYBs(v7);
            }
            if(graphicsLayer0 == null) {
                M0.placeRelativeWithLayer-aW-9-wM$default(m00, n00, v7, 0.0f, null, 6, null);
            }
            else {
                M0.placeRelativeWithLayer-aW-9-wM$default(m00, n00, v7, graphicsLayer0, 0.0f, 4, null);
            }
        }
    }

    public final void position(int v, int v1, int v2) {
        this.p = v2;
        this.q = -this.g;
        this.r = v2 + this.h;
        this.u = this.isVertical() ? v.IntOffset(v1, v) : v.IntOffset(v, v1);
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public void position(int v, int v1, int v2, int v3) {
        if(this.isVertical()) {
            v2 = v3;
        }
        this.position(v, v1, v2);
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public void setNonScrollableItem(boolean z) {
        this.s = z;
    }

    public final void setVisible(boolean z) {
        this.l = z;
    }

    @Override
    public String toString() {
        return super.toString();
    }

    public final void updateMainAxisLayoutSize(int v) {
        this.p = v;
        this.r = v + this.h;
    }
}

