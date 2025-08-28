package androidx.compose.foundation.lazy.layout;

import U7.l;
import Z7.q;
import androidx.collection.Y;
import androidx.collection.q0;
import androidx.collection.r0;
import kotlin.L;
import kotlin.collections.b0;

public final class NearestRangeKeyIndexMap implements N {
    public static final int $stable = 8;
    public final q0 a;
    public final Object[] b;
    public final int c;

    public NearestRangeKeyIndexMap(q q0, v v0) {
        super();
        h h0 = v0.getIntervals();
        int v1 = q0.getFirst();
        if(v1 < 0) {
            throw new IllegalStateException("negative nearestRange.first");
        }
        int v2 = Math.min(q0.getLast(), ((i0)h0).getSize() - 1);
        if(v2 < v1) {
            this.a = r0.emptyObjectIntMap();
            this.b = new Object[0];
            this.c = 0;
            return;
        }
        int v3 = v2 - v1 + 1;
        this.b = new Object[v3];
        this.c = v1;
        Y y0 = new Y(v3);
        ((i0)h0).forEach(v1, v2, new l(v2, y0, this) {
            final int $first;
            final int $last;
            final Y $map;

            {
                this.$first = v;
                this.$last = v1;
                this.$map = y0;
                NearestRangeKeyIndexMap.this = nearestRangeKeyIndexMap0;
                super(1);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                this.invoke(((g)object0));
                return L.INSTANCE;
            }

            public final void invoke(g g0) {
                Object object1;
                l l0 = ((LazyLayoutIntervalContent.Interval)g0.getValue()).getKey();
                int v = Math.max(this.$first, g0.getStartIndex());
                int v1 = Math.min(this.$last, g0.getSize() + g0.getStartIndex() - 1);
                if(v <= v1) {
                    while(true) {
                        if(l0 == null) {
                            object1 = h0.getDefaultLazyLayoutKey(v);
                        }
                        else {
                            Object object0 = l0.invoke(((int)(v - g0.getStartIndex())));
                            if(object0 != null) {
                                object1 = object0;
                            }
                        }
                        this.$map.set(object1, v);
                        NearestRangeKeyIndexMap.access$getKeys$p(NearestRangeKeyIndexMap.this)[v - NearestRangeKeyIndexMap.access$getKeysStartIndex$p(NearestRangeKeyIndexMap.this)] = object1;
                        if(v == v1) {
                            break;
                        }
                        ++v;
                    }
                }
            }
        });
        this.a = y0;
    }

    public static final Object[] access$getKeys$p(NearestRangeKeyIndexMap nearestRangeKeyIndexMap0) {
        return nearestRangeKeyIndexMap0.b;
    }

    public static final int access$getKeysStartIndex$p(NearestRangeKeyIndexMap nearestRangeKeyIndexMap0) {
        return nearestRangeKeyIndexMap0.c;
    }

    @Override  // androidx.compose.foundation.lazy.layout.N
    public int getIndex(Object object0) {
        int v = this.a.findKeyIndex(object0);
        return v < 0 ? -1 : this.a.values[v];
    }

    @Override  // androidx.compose.foundation.lazy.layout.N
    public Object getKey(int v) {
        int v1 = v - this.c;
        if(v1 >= 0) {
            return v1 > b0.getLastIndex(this.b) ? null : this.b[v1];
        }
        return null;
    }
}

