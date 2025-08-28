package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.a0;
import androidx.compose.foundation.lazy.layout.b0;
import androidx.compose.foundation.lazy.layout.j0;
import androidx.compose.foundation.lazy.layout.r0;
import kotlin.collections.s0;

public final class a implements s {
    public final int a;
    public int b;
    public b0 c;
    public boolean d;

    public a() {
        this(0, 1, null);
    }

    public a(int v) {
        super();
        this.a = v;
        this.b = -1;
    }

    public a(int v, int v1, kotlin.jvm.internal.s s0) {
        if((v1 & 1) != 0) {
            v = 2;
        }
        this(v);
    }

    @Override  // androidx.compose.foundation.lazy.s
    public r0 getPrefetchScheduler() {
        return s.super.getPrefetchScheduler();
    }

    @Override  // androidx.compose.foundation.lazy.s
    public void onNestedPrefetch(j0 j00, int v) {
        for(int v1 = 0; v1 < this.a; ++v1) {
            ((a0)j00).schedulePrefetch(v + v1);
        }
    }

    @Override  // androidx.compose.foundation.lazy.s
    public void onScroll(r r0, float f, n n0) {
        if(!((o)n0).getVisibleItemsInfo().isEmpty()) {
            boolean z = Float.compare(f, 0.0f) < 0;
            int v = z ? ((p)(((k)s0.last(((o)n0).getVisibleItemsInfo())))).getIndex() + 1 : ((p)(((k)s0.first(((o)n0).getVisibleItemsInfo())))).getIndex() - 1;
            if(v >= 0 && v < ((o)n0).getTotalItemsCount()) {
                if(v != this.b) {
                    if(this.d != z) {
                        b0 b00 = this.c;
                        if(b00 != null) {
                            b00.cancel();
                        }
                    }
                    this.d = z;
                    this.b = v;
                    this.c = ((w)r0).schedulePrefetch(v);
                }
                if(z) {
                    k k0 = (k)s0.last(((o)n0).getVisibleItemsInfo());
                    if(((float)(((p)k0).getSize() + ((p)k0).getOffset() + ((o)n0).getMainAxisItemSpacing() - ((o)n0).getViewportEndOffset())) < -f) {
                        b0 b01 = this.c;
                        if(b01 != null) {
                            b01.markAsUrgent();
                        }
                    }
                }
                else if(((float)(((o)n0).getViewportStartOffset() - ((p)(((k)s0.first(((o)n0).getVisibleItemsInfo())))).getOffset())) < f) {
                    b0 b02 = this.c;
                    if(b02 != null) {
                        b02.markAsUrgent();
                    }
                }
            }
        }
    }

    @Override  // androidx.compose.foundation.lazy.s
    public void onVisibleItemsUpdated(r r0, n n0) {
        if(this.b != -1 && !((o)n0).getVisibleItemsInfo().isEmpty()) {
            int v = this.d ? ((p)(((k)s0.last(((o)n0).getVisibleItemsInfo())))).getIndex() + 1 : ((p)(((k)s0.first(((o)n0).getVisibleItemsInfo())))).getIndex() - 1;
            if(this.b != v) {
                this.b = -1;
                b0 b00 = this.c;
                if(b00 != null) {
                    b00.cancel();
                }
                this.c = null;
            }
        }
    }
}

