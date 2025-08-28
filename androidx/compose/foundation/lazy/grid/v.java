package androidx.compose.foundation.lazy.grid;

import Z7.B;
import androidx.compose.foundation.lazy.layout.D;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.S;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.u;
import java.util.List;
import kotlin.jvm.internal.s;

public final class v implements m, S {
    public static final int $stable = 8;
    public final int a;
    public final Object b;
    public final boolean c;
    public final int d;
    public final boolean e;
    public final LayoutDirection f;
    public final int g;
    public final int h;
    public final List i;
    public final long j;
    public final Object k;
    public final D l;
    public final long m;
    public final int n;
    public final int o;
    public final int p;
    public final int q;
    public int r;
    public int s;
    public int t;
    public final long u;
    public long v;
    public int w;
    public int x;
    public boolean y;

    public v(int v, Object object0, boolean z, int v1, int v2, boolean z1, LayoutDirection layoutDirection0, int v3, int v4, List list0, long v5, Object object1, D d0, long v6, int v7, int v8, s s0) {
        super();
        this.a = v;
        this.b = object0;
        this.c = z;
        this.d = v1;
        this.e = z1;
        this.f = layoutDirection0;
        this.g = v3;
        this.h = v4;
        this.i = list0;
        this.j = v5;
        this.k = object1;
        this.l = d0;
        this.m = v6;
        this.n = v7;
        this.o = v8;
        this.r = 0x80000000;
        int v9 = list0.size();
        int v11 = 0;
        for(int v10 = 0; v10 < v9; ++v10) {
            N0 n00 = (N0)list0.get(v10);
            v11 = Math.max(v11, (this.isVertical() ? n00.getHeight() : n00.getWidth()));
        }
        this.p = v11;
        this.q = B.coerceAtLeast(v11 + v2, 0);
        this.u = this.isVertical() ? g0.B.IntSize(this.d, v11) : g0.B.IntSize(v11, this.d);
        this.v = u.Companion.getZero-nOcc-ac();
        this.w = -1;
        this.x = -1;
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
        this.v = g0.v.IntOffset((this.isVertical() ? u.getX-impl(v1) : u.getX-impl(v1) + v), (this.isVertical() ? u.getY-impl(v1) + v : u.getY-impl(v1)));
        int v2 = this.getPlaceablesCount();
        for(int v3 = 0; v3 < v2; ++v3) {
            LazyLayoutItemAnimation lazyLayoutItemAnimation0 = this.l.getAnimation(this.getKey(), v3);
            if(lazyLayoutItemAnimation0 != null) {
                long v4 = lazyLayoutItemAnimation0.getRawOffset-nOcc-ac();
                lazyLayoutItemAnimation0.setRawOffset--gyyYBs(g0.v.IntOffset((this.isVertical() ? u.getX-impl(v4) : u.getX-impl(v4) + v), (this.isVertical() ? u.getY-impl(v4) + v : u.getY-impl(v4))));
            }
        }
    }

    @Override  // androidx.compose.foundation.lazy.grid.m
    public int getColumn() {
        return this.x;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public long getConstraints-msEJaDk() {
        return this.m;
    }

    @Override  // androidx.compose.foundation.lazy.grid.m
    public Object getContentType() {
        return this.k;
    }

    public final int getCrossAxisSize() {
        return this.d;
    }

    @Override  // androidx.compose.foundation.lazy.grid.m, androidx.compose.foundation.lazy.layout.S
    public int getIndex() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.lazy.grid.m, androidx.compose.foundation.lazy.layout.S
    public Object getKey() {
        return this.b;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public int getLane() {
        return this.n;
    }

    public final int getMainAxisSize() {
        return this.p;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public int getMainAxisSizeWithSpacings() {
        return this.q;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public boolean getNonScrollableItem() {
        return this.y;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public long getOffset-Bjo55l4(int v) {
        return this.getOffset-nOcc-ac();
    }

    @Override  // androidx.compose.foundation.lazy.grid.m
    public long getOffset-nOcc-ac() {
        return this.v;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public Object getParentData(int v) {
        return ((N0)this.i.get(v)).getParentData();
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public int getPlaceablesCount() {
        return this.i.size();
    }

    @Override  // androidx.compose.foundation.lazy.grid.m
    public int getRow() {
        return this.w;
    }

    @Override  // androidx.compose.foundation.lazy.grid.m
    public long getSize-YbymL2g() {
        return this.u;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public int getSpan() {
        return this.o;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public boolean isVertical() {
        return this.c;
    }

    public final void place(M0 m00) {
        GraphicsLayer graphicsLayer0;
        if(this.r == 0x80000000) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int v = this.getPlaceablesCount();
        for(int v1 = 0; v1 < v; ++v1) {
            N0 n00 = (N0)this.i.get(v1);
            int v2 = this.s;
            int v3 = this.isVertical() ? n00.getHeight() : n00.getWidth();
            int v4 = this.t;
            long v5 = this.getOffset-nOcc-ac();
            LazyLayoutItemAnimation lazyLayoutItemAnimation0 = this.l.getAnimation(this.getKey(), v1);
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
            if(this.e) {
                v5 = g0.v.IntOffset((this.isVertical() ? u.getX-impl(v5) : this.r - u.getX-impl(v5) - (this.isVertical() ? n00.getHeight() : n00.getWidth())), (this.isVertical() ? this.r - u.getY-impl(v5) - (this.isVertical() ? n00.getHeight() : n00.getWidth()) : u.getY-impl(v5)));
            }
            long v7 = u.plus-qkQi6aY(v5, this.j);
            if(lazyLayoutItemAnimation0 != null) {
                lazyLayoutItemAnimation0.setFinalOffset--gyyYBs(v7);
            }
            if(this.isVertical()) {
                if(graphicsLayer0 == null) {
                    M0.placeWithLayer-aW-9-wM$default(m00, n00, v7, 0.0f, null, 6, null);
                }
                else {
                    M0.placeWithLayer-aW-9-wM$default(m00, n00, v7, graphicsLayer0, 0.0f, 4, null);
                }
            }
            else if(graphicsLayer0 == null) {
                M0.placeRelativeWithLayer-aW-9-wM$default(m00, n00, v7, 0.0f, null, 6, null);
            }
            else {
                M0.placeRelativeWithLayer-aW-9-wM$default(m00, n00, v7, graphicsLayer0, 0.0f, 4, null);
            }
        }
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public void position(int v, int v1, int v2, int v3) {
        this.position(v, v1, v2, v3, -1, -1);
    }

    public final void position(int v, int v1, int v2, int v3, int v4, int v5) {
        this.r = this.isVertical() ? v3 : v2;
        if(!this.isVertical()) {
            v2 = v3;
        }
        if(this.isVertical() && this.f == LayoutDirection.Rtl) {
            v1 = v2 - v1 - this.d;
        }
        this.v = this.isVertical() ? g0.v.IntOffset(v1, v) : g0.v.IntOffset(v, v1);
        this.w = v4;
        this.x = v5;
        this.s = -this.g;
        this.t = this.r + this.h;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public void setNonScrollableItem(boolean z) {
        this.y = z;
    }

    public final void updateMainAxisLayoutSize(int v) {
        this.r = v;
        this.t = v + this.h;
    }
}

