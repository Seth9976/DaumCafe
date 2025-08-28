package androidx.compose.foundation.lazy;

import Z7.B;
import androidx.compose.foundation.lazy.layout.D;
import androidx.compose.foundation.lazy.layout.LazyLayoutItemAnimation;
import androidx.compose.foundation.lazy.layout.S;
import androidx.compose.ui.e;
import androidx.compose.ui.f;
import androidx.compose.ui.graphics.layer.GraphicsLayer;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.u;
import g0.v;
import java.util.List;
import kotlin.jvm.internal.s;

public final class p implements k, S {
    public static final int $stable = 8;
    public final int a;
    public final List b;
    public final boolean c;
    public final e d;
    public final f e;
    public final LayoutDirection f;
    public final boolean g;
    public final int h;
    public final int i;
    public final int j;
    public final long k;
    public final Object l;
    public final Object m;
    public final D n;
    public final long o;
    public int p;
    public final int q;
    public final int r;
    public final int s;
    public boolean t;
    public int u;
    public int v;
    public int w;
    public final int[] x;

    public p(int v, List list0, boolean z, e e0, f f0, LayoutDirection layoutDirection0, boolean z1, int v1, int v2, int v3, long v4, Object object0, Object object1, D d0, long v5, s s0) {
        super();
        this.a = v;
        this.b = list0;
        this.c = z;
        this.d = e0;
        this.e = f0;
        this.f = layoutDirection0;
        this.g = z1;
        this.h = v1;
        this.i = v2;
        this.j = v3;
        this.k = v4;
        this.l = object0;
        this.m = object1;
        this.n = d0;
        this.o = v5;
        this.u = 0x80000000;
        int v6 = list0.size();
        int v8 = 0;
        int v9 = 0;
        for(int v7 = 0; v7 < v6; ++v7) {
            N0 n00 = (N0)list0.get(v7);
            v8 += (this.isVertical() ? n00.getHeight() : n00.getWidth());
            v9 = Math.max(v9, (this.isVertical() ? n00.getWidth() : n00.getHeight()));
        }
        this.q = v8;
        this.r = B.coerceAtLeast(this.getSize() + this.j, 0);
        this.s = v9;
        this.x = new int[this.b.size() * 2];
    }

    // 去混淆评级： 低(20)
    public final int a(long v) {
        return this.isVertical() ? u.getY-impl(v) : u.getX-impl(v);
    }

    public final void applyScrollDelta(int v, boolean z) {
        if(this.getNonScrollableItem()) {
            return;
        }
        this.p = this.getOffset() + v;
        int[] arr_v = this.x;
        for(int v2 = 0; v2 < arr_v.length; ++v2) {
            if(this.isVertical() && v2 % 2 == 1 || !this.isVertical() && v2 % 2 == 0) {
                arr_v[v2] += v;
            }
        }
        if(z) {
            int v3 = this.getPlaceablesCount();
            for(int v1 = 0; v1 < v3; ++v1) {
                LazyLayoutItemAnimation lazyLayoutItemAnimation0 = this.n.getAnimation(this.getKey(), v1);
                if(lazyLayoutItemAnimation0 != null) {
                    long v4 = lazyLayoutItemAnimation0.getRawOffset-nOcc-ac();
                    lazyLayoutItemAnimation0.setRawOffset--gyyYBs(v.IntOffset((this.isVertical() ? u.getX-impl(v4) : u.getX-impl(v4) + v), (this.isVertical() ? u.getY-impl(v4) + v : u.getY-impl(v4))));
                }
            }
        }
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public long getConstraints-msEJaDk() {
        return this.o;
    }

    @Override  // androidx.compose.foundation.lazy.k
    public Object getContentType() {
        return this.m;
    }

    public final int getCrossAxisSize() {
        return this.s;
    }

    @Override  // androidx.compose.foundation.lazy.k, androidx.compose.foundation.lazy.layout.S
    public int getIndex() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.lazy.k, androidx.compose.foundation.lazy.layout.S
    public Object getKey() {
        return this.l;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public int getLane() {
        return 0;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public int getMainAxisSizeWithSpacings() {
        return this.r;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public boolean getNonScrollableItem() {
        return this.t;
    }

    @Override  // androidx.compose.foundation.lazy.k
    public int getOffset() {
        return this.p;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public long getOffset-Bjo55l4(int v) {
        return v.IntOffset(this.x[v * 2], this.x[v * 2 + 1]);
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public Object getParentData(int v) {
        return ((N0)this.b.get(v)).getParentData();
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public int getPlaceablesCount() {
        return this.b.size();
    }

    @Override  // androidx.compose.foundation.lazy.k
    public int getSize() {
        return this.q;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public int getSpan() {
        return 1;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public boolean isVertical() {
        return this.c;
    }

    public final void place(M0 m00, boolean z) {
        GraphicsLayer graphicsLayer0;
        if(this.u == 0x80000000) {
            throw new IllegalArgumentException("position() should be called first");
        }
        int v = this.getPlaceablesCount();
        for(int v1 = 0; v1 < v; ++v1) {
            N0 n00 = (N0)this.b.get(v1);
            int v2 = this.v;
            int v3 = this.isVertical() ? n00.getHeight() : n00.getWidth();
            int v4 = this.w;
            long v5 = this.getOffset-Bjo55l4(v1);
            LazyLayoutItemAnimation lazyLayoutItemAnimation0 = this.n.getAnimation(this.getKey(), v1);
            if(lazyLayoutItemAnimation0 == null) {
                graphicsLayer0 = null;
            }
            else {
                if(z) {
                    lazyLayoutItemAnimation0.setLookaheadOffset--gyyYBs(v5);
                }
                else {
                    if(!u.equals-impl0(lazyLayoutItemAnimation0.getLookaheadOffset-nOcc-ac(), LazyLayoutItemAnimation.Companion.getNotInitialized-nOcc-ac())) {
                        v5 = lazyLayoutItemAnimation0.getLookaheadOffset-nOcc-ac();
                    }
                    long v6 = u.plus-qkQi6aY(v5, lazyLayoutItemAnimation0.getPlacementDelta-nOcc-ac());
                    if(this.a(v5) <= v2 - v3 && this.a(v6) <= v2 - v3 || this.a(v5) >= v4 && this.a(v6) >= v4) {
                        lazyLayoutItemAnimation0.cancelPlacementAnimation();
                    }
                    v5 = v6;
                }
                graphicsLayer0 = lazyLayoutItemAnimation0.getLayer();
            }
            if(this.g) {
                v5 = v.IntOffset((this.isVertical() ? u.getX-impl(v5) : this.u - u.getX-impl(v5) - (this.isVertical() ? n00.getHeight() : n00.getWidth())), (this.isVertical() ? this.u - u.getY-impl(v5) - (this.isVertical() ? n00.getHeight() : n00.getWidth()) : u.getY-impl(v5)));
            }
            long v7 = u.plus-qkQi6aY(v5, this.k);
            if(!z && lazyLayoutItemAnimation0 != null) {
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

    public final void position(int v, int v1, int v2) {
        int v5;
        this.p = v;
        this.u = this.isVertical() ? v2 : v1;
        List list0 = this.b;
        int v3 = list0.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            N0 n00 = (N0)list0.get(v4);
            int[] arr_v = this.x;
            if(this.isVertical()) {
                e e0 = this.d;
                if(e0 == null) {
                    throw new IllegalArgumentException("null horizontalAlignment when isVertical == true");
                }
                arr_v[v4 * 2] = e0.align(n00.getWidth(), v1, this.f);
                arr_v[v4 * 2 + 1] = v;
                v5 = n00.getHeight();
            }
            else {
                arr_v[v4 * 2] = v;
                f f0 = this.e;
                if(f0 == null) {
                    throw new IllegalArgumentException("null verticalAlignment when isVertical == false");
                }
                arr_v[v4 * 2 + 1] = ((androidx.compose.ui.k)f0).align(n00.getHeight(), v2);
                v5 = n00.getWidth();
            }
            v = v5 + v;
        }
        this.v = -this.h;
        this.w = this.u + this.i;
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public void position(int v, int v1, int v2, int v3) {
        this.position(v, v2, v3);
    }

    @Override  // androidx.compose.foundation.lazy.layout.S
    public void setNonScrollableItem(boolean z) {
        this.t = z;
    }

    public final void updateMainAxisLayoutSize(int v) {
        this.u = v;
        this.w = v + this.i;
    }
}

