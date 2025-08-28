package androidx.compose.foundation.lazy.staggeredgrid;

import M7.e;
import U7.l;
import kotlin.collections.G;
import kotlin.collections.h0;
import kotlin.collections.s0;
import kotlin.collections.v;

public final class LazyStaggeredGridLaneInfo {
    public static final int $stable = 0;
    public static final j Companion = null;
    public static final int FullSpan = -2;
    public static final int Unset = -1;
    public int a;
    public int[] b;
    public final v c;

    static {
        LazyStaggeredGridLaneInfo.Companion = new j(null);
        LazyStaggeredGridLaneInfo.$stable = 8;
    }

    public LazyStaggeredGridLaneInfo() {
        super();
        this.b = new int[16];
        this.c = new v();
    }

    public final void a(int v, int v1) {
        if(v > 0x20000) {
            throw new IllegalArgumentException(("Requested item capacity " + v + " is larger than max supported: 131072!").toString());
        }
        int[] arr_v = this.b;
        if(arr_v.length < v) {
            int v2;
            for(v2 = arr_v.length; v2 < v; v2 *= 2) {
            }
            this.b = G.copyInto$default(this.b, new int[v2], v1, 0, 0, 12, null);
        }
    }

    public final boolean assignedToLane(int v, int v1) {
        int v2 = this.getLane(v);
        return v2 == v1 || (v2 == -2 || v2 == -1);
    }

    public final void ensureValidIndex(int v) {
        v v5;
        int v1 = this.a;
        int v2 = v - v1;
        if(v2 < 0 || v2 >= 0x20000) {
            int v3 = Math.max(v - this.b.length / 2, 0);
            this.a = v3;
            int v4 = v3 - v1;
            if(v4 >= 0) {
                int[] arr_v = this.b;
                if(v4 < arr_v.length) {
                    G.copyInto(arr_v, arr_v, 0, v4, arr_v.length);
                }
                G.fill(this.b, 0, Math.max(0, this.b.length - v4), this.b.length);
            }
            else {
                int[] arr_v1 = this.b;
                if(arr_v1.length - v4 < 0x20000) {
                    this.a(arr_v1.length - v4 + 1, -v4);
                }
                else {
                    if(-v4 < arr_v1.length) {
                        G.copyInto(arr_v1, arr_v1, -v4, 0, arr_v1.length - -v4);
                    }
                    G.fill(this.b, 0, 0, Math.min(this.b.length, -v4));
                }
            }
        }
        else {
            this.a(v2 + 1, 0);
        }
        while(true) {
            v5 = this.c;
            if(v5.isEmpty() || ((k)v5.first()).getIndex() >= this.lowerBound()) {
                break;
            }
            v5.removeFirst();
        }
        while(!v5.isEmpty() && ((k)v5.last()).getIndex() > this.upperBound()) {
            v5.removeLast();
        }
    }

    public final int findNextItemIndex(int v, int v1) {
        int v2 = v + 1;
        int v3 = this.upperBound();
        while(v2 < v3) {
            if(this.assignedToLane(v2, v1)) {
                return v2;
            }
            ++v2;
        }
        return this.upperBound();
    }

    public final int findPreviousItemIndex(int v, int v1) {
        for(int v2 = v - 1; -1 < v2; --v2) {
            if(this.assignedToLane(v2, v1)) {
                return v2;
            }
        }
        return -1;
    }

    public final int[] getGaps(int v) {
        androidx.compose.foundation.lazy.staggeredgrid.LazyStaggeredGridLaneInfo.getGaps..inlined.binarySearchBy.default.1 lazyStaggeredGridLaneInfo$getGaps$$inlined$binarySearchBy$default$10 = new l() {
            final Comparable $key;

            {
                this.$key = comparable0;
                super(1);
            }

            public final Integer invoke(Object object0) {
                return e.compareValues(((k)object0).getIndex(), this.$key);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        };
        int v1 = h0.binarySearch(this.c, 0, this.c.size(), lazyStaggeredGridLaneInfo$getGaps$$inlined$binarySearchBy$default$10);
        k k0 = (k)s0.getOrNull(this.c, v1);
        return k0 == null ? null : k0.getGaps();
    }

    public final int getLane(int v) {
        return v < this.lowerBound() || v >= this.upperBound() ? -1 : this.b[v - this.a] - 1;
    }

    public final int lowerBound() {
        return this.a;
    }

    public final void reset() {
        G.fill$default(this.b, 0, 0, 0, 6, null);
        this.c.clear();
    }

    public final void setGaps(int v, int[] arr_v) {
        v v1 = this.c;
        int v2 = h0.binarySearch(v1, 0, v1.size(), new l() {
            final Comparable $key;

            {
                this.$key = comparable0;
                super(1);
            }

            public final Integer invoke(Object object0) {
                return e.compareValues(((k)object0).getIndex(), this.$key);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(object0);
            }
        });
        if(v2 < 0) {
            if(arr_v == null) {
                return;
            }
            v1.add(-(v2 + 1), new k(v, arr_v));
            return;
        }
        if(arr_v == null) {
            v1.remove(v2);
            return;
        }
        ((k)v1.get(v2)).setGaps(arr_v);
    }

    public final void setLane(int v, int v1) {
        if(v < 0) {
            throw new IllegalArgumentException("Negative lanes are not supported");
        }
        this.ensureValidIndex(v);
        this.b[v - this.a] = v1 + 1;
    }

    public final int upperBound() {
        return this.a + this.b.length;
    }
}

