package androidx.compose.foundation.lazy.grid;

import androidx.compose.foundation.gestures.Orientation;
import androidx.compose.foundation.gestures.snapping.g;
import androidx.compose.foundation.lazy.layout.a0;
import androidx.compose.foundation.lazy.layout.b0;
import androidx.compose.foundation.lazy.layout.j0;
import androidx.compose.foundation.lazy.layout.r0;
import androidx.compose.runtime.collection.e;
import kotlin.collections.s0;
import kotlin.jvm.internal.s;

public final class a implements A {
    public final int a;
    public int b;
    public final e c;
    public boolean d;

    public a() {
        this(0, 1, null);
    }

    public a(int v) {
        super();
        this.a = v;
        this.b = -1;
        this.c = new e(new b0[16], 0);
    }

    public a(int v, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 2;
        }
        this(v);
    }

    @Override  // androidx.compose.foundation.lazy.grid.A
    public r0 getPrefetchScheduler() {
        return A.super.getPrefetchScheduler();
    }

    @Override  // androidx.compose.foundation.lazy.grid.A
    public void onNestedPrefetch(j0 j00, int v) {
        for(int v1 = 0; v1 < this.a; ++v1) {
            ((a0)j00).schedulePrefetch(v + v1);
        }
    }

    @Override  // androidx.compose.foundation.lazy.grid.A
    public void onScroll(z z0, float f, t t0) {
        int v2;
        int v1;
        int v = 0;
        if(!((u)t0).getVisibleItemsInfo().isEmpty()) {
            boolean z1 = Float.compare(f, 0.0f) < 0;
            if(z1) {
                m m0 = (m)s0.last(((u)t0).getVisibleItemsInfo());
                v1 = (((u)t0).getOrientation() == Orientation.Vertical ? ((v)m0).getRow() : ((v)m0).getColumn()) + 1;
                v2 = ((v)(((m)s0.last(((u)t0).getVisibleItemsInfo())))).getIndex() + 1;
            }
            else {
                m m1 = (m)s0.first(((u)t0).getVisibleItemsInfo());
                v1 = (((u)t0).getOrientation() == Orientation.Vertical ? ((v)m1).getRow() : ((v)m1).getColumn()) - 1;
                v2 = ((v)(((m)s0.first(((u)t0).getVisibleItemsInfo())))).getIndex() - 1;
            }
            if(v2 >= 0 && v2 < ((u)t0).getTotalItemsCount()) {
                e e0 = this.c;
                if(v1 != this.b && v1 >= 0) {
                    if(this.d != z1) {
                        int v3 = e0.getSize();
                        if(v3 > 0) {
                            Object[] arr_object = e0.getContent();
                            int v4 = 0;
                            while(true) {
                                ((b0)arr_object[v4]).cancel();
                                ++v4;
                                if(v4 >= v3) {
                                    break;
                                }
                            }
                        }
                    }
                    this.d = z1;
                    this.b = v1;
                    e0.clear();
                    e0.addAll(e0.getSize(), ((J)z0).scheduleLinePrefetch(v1));
                }
                if(z1) {
                    m m2 = (m)s0.last(((u)t0).getVisibleItemsInfo());
                    if(((float)(g.offsetOnMainAxis(m2, ((u)t0).getOrientation()) + g.sizeOnMainAxis(m2, ((u)t0).getOrientation()) + ((u)t0).getMainAxisItemSpacing() - ((u)t0).getViewportEndOffset())) < -f) {
                        int v5 = e0.getSize();
                        if(v5 > 0) {
                            Object[] arr_object1 = e0.getContent();
                            do {
                                ((b0)arr_object1[v]).markAsUrgent();
                                ++v;
                            }
                            while(v < v5);
                        }
                    }
                }
                else if(((float)(((u)t0).getViewportStartOffset() - g.offsetOnMainAxis(((m)s0.first(((u)t0).getVisibleItemsInfo())), ((u)t0).getOrientation()))) < f) {
                    int v6 = e0.getSize();
                    if(v6 > 0) {
                        Object[] arr_object2 = e0.getContent();
                        while(true) {
                            ((b0)arr_object2[v]).markAsUrgent();
                            ++v;
                            if(v >= v6) {
                                break;
                            }
                        }
                    }
                }
            }
        }
    }

    @Override  // androidx.compose.foundation.lazy.grid.A
    public void onVisibleItemsUpdated(z z0, t t0) {
        int v;
        if(this.b != -1 && !((u)t0).getVisibleItemsInfo().isEmpty()) {
            if(this.d) {
                m m0 = (m)s0.last(((u)t0).getVisibleItemsInfo());
                v = (((u)t0).getOrientation() == Orientation.Vertical ? ((v)m0).getRow() : ((v)m0).getColumn()) + 1;
            }
            else {
                m m1 = (m)s0.first(((u)t0).getVisibleItemsInfo());
                v = (((u)t0).getOrientation() == Orientation.Vertical ? ((v)m1).getRow() : ((v)m1).getColumn()) - 1;
            }
            if(this.b != v) {
                this.b = -1;
                e e0 = this.c;
                int v1 = e0.getSize();
                if(v1 > 0) {
                    Object[] arr_object = e0.getContent();
                    int v2 = 0;
                    while(true) {
                        ((b0)arr_object[v2]).cancel();
                        ++v2;
                        if(v2 >= v1) {
                            break;
                        }
                    }
                }
                e0.clear();
            }
        }
    }
}

