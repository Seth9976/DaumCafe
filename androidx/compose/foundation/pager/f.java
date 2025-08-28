package androidx.compose.foundation.pager;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.ui.e;
import androidx.compose.ui.k;
import androidx.compose.ui.layout.M0;
import androidx.compose.ui.layout.N0;
import androidx.compose.ui.unit.LayoutDirection;
import g0.u;
import g0.v;
import java.util.List;
import kotlin.jvm.internal.s;

public final class f implements g {
    public static final int $stable = 8;
    public final int a;
    public final int b;
    public final List c;
    public final long d;
    public final Object e;
    public final e f;
    public final androidx.compose.ui.f g;
    public final LayoutDirection h;
    public final boolean i;
    public final boolean j;
    public final int k;
    public final int[] l;
    public int m;
    public int n;

    public f(int v, int v1, List list0, long v2, Object object0, Orientation orientation0, e e0, androidx.compose.ui.f f0, LayoutDirection layoutDirection0, boolean z, s s0) {
        super();
        this.a = v;
        this.b = v1;
        this.c = list0;
        this.d = v2;
        this.e = object0;
        this.f = e0;
        this.g = f0;
        this.h = layoutDirection0;
        this.i = z;
        this.j = orientation0 == Orientation.Vertical;
        int v4 = list0.size();
        int v5 = 0;
        for(int v3 = 0; v3 < v4; ++v3) {
            N0 n00 = (N0)list0.get(v3);
            v5 = Math.max(v5, (this.j ? n00.getWidth() : n00.getHeight()));
        }
        this.k = v5;
        this.l = new int[this.c.size() * 2];
        this.n = 0x80000000;
    }

    public final void applyScrollDelta(int v) {
        this.m = this.getOffset() + v;
        int[] arr_v = this.l;
        for(int v1 = 0; v1 < arr_v.length; ++v1) {
            if(this.j && v1 % 2 == 1 || !this.j && v1 % 2 == 0) {
                arr_v[v1] += v;
            }
        }
    }

    public final int getCrossAxisSize() {
        return this.k;
    }

    @Override  // androidx.compose.foundation.pager.g
    public int getIndex() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.pager.g
    public Object getKey() {
        return this.e;
    }

    @Override  // androidx.compose.foundation.pager.g
    public int getOffset() {
        return this.m;
    }

    public final int getSize() {
        return this.b;
    }

    public final void place(M0 m00) {
        if(this.n == 0x80000000) {
            throw new IllegalArgumentException("position() should be called first");
        }
        List list0 = this.c;
        int v = list0.size();
        for(int v1 = 0; v1 < v; ++v1) {
            N0 n00 = (N0)list0.get(v1);
            long v2 = v.IntOffset(this.l[v1 * 2], this.l[v1 * 2 + 1]);
            boolean z = this.j;
            if(this.i) {
                v2 = v.IntOffset((z ? u.getX-impl(v2) : this.n - u.getX-impl(v2) - n00.getWidth()), (z ? this.n - u.getY-impl(v2) - n00.getHeight() : u.getY-impl(v2)));
            }
            long v3 = u.plus-qkQi6aY(v2, this.d);
            if(z) {
                M0.placeWithLayer-aW-9-wM$default(m00, n00, v3, 0.0f, null, 6, null);
            }
            else {
                M0.placeRelativeWithLayer-aW-9-wM$default(m00, n00, v3, 0.0f, null, 6, null);
            }
        }
    }

    public final void position(int v, int v1, int v2) {
        int v5;
        this.m = v;
        boolean z = this.j;
        this.n = z ? v2 : v1;
        List list0 = this.c;
        int v3 = list0.size();
        for(int v4 = 0; v4 < v3; ++v4) {
            N0 n00 = (N0)list0.get(v4);
            int[] arr_v = this.l;
            if(z) {
                e e0 = this.f;
                if(e0 == null) {
                    throw new IllegalArgumentException("null horizontalAlignment");
                }
                arr_v[v4 * 2] = e0.align(n00.getWidth(), v1, this.h);
                arr_v[v4 * 2 + 1] = v;
                v5 = n00.getHeight();
            }
            else {
                arr_v[v4 * 2] = v;
                androidx.compose.ui.f f0 = this.g;
                if(f0 == null) {
                    throw new IllegalArgumentException("null verticalAlignment");
                }
                arr_v[v4 * 2 + 1] = ((k)f0).align(n00.getHeight(), v2);
                v5 = n00.getWidth();
            }
            v = v5 + v;
        }
    }
}

