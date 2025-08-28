package androidx.compose.foundation.gestures.snapping;

import Z7.B;
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.k;
import androidx.compose.foundation.lazy.o;
import java.util.List;

public final class h implements m {
    public final LazyListState a;
    public final p b;

    public h(LazyListState lazyListState0, p p0) {
        super();
        this.a = lazyListState0;
        this.b = p0;
    }

    @Override  // androidx.compose.foundation.gestures.snapping.m
    public float calculateApproachOffset(float f, float f1) {
        float f2 = Math.abs(f1);
        o o0 = (o)this.a.getLayoutInfo();
        int v = 0;
        if(!o0.getVisibleItemsInfo().isEmpty()) {
            int v1 = o0.getVisibleItemsInfo().size();
            for(Object object0: o0.getVisibleItemsInfo()) {
                v += ((androidx.compose.foundation.lazy.p)(((k)object0))).getSize();
            }
            v /= v1;
        }
        return Math.signum(f1) * B.coerceAtLeast(f2 - ((float)v), 0.0f);
    }

    @Override  // androidx.compose.foundation.gestures.snapping.m
    public float calculateSnapOffset(float f) {
        LazyListState lazyListState0 = this.a;
        List list0 = ((o)lazyListState0.getLayoutInfo()).getVisibleItemsInfo();
        int v = list0.size();
        float f1 = -Infinityf;
        float f2 = Infinityf;
        for(int v1 = 0; v1 < v; ++v1) {
            k k0 = (k)list0.get(v1);
            int v2 = i.getSingleAxisViewportSize(lazyListState0.getLayoutInfo());
            int v3 = ((o)lazyListState0.getLayoutInfo()).getBeforeContentPadding();
            int v4 = ((o)lazyListState0.getLayoutInfo()).getAfterContentPadding();
            int v5 = ((androidx.compose.foundation.lazy.p)k0).getSize();
            int v6 = ((androidx.compose.foundation.lazy.p)k0).getOffset();
            int v7 = ((androidx.compose.foundation.lazy.p)k0).getIndex();
            int v8 = ((o)lazyListState0.getLayoutInfo()).getTotalItemsCount();
            float f3 = q.calculateDistanceToDesiredSnapPosition(v2, v3, v4, v5, v6, v7, this.b, v8);
            if(f3 <= 0.0f && f3 > f1) {
                f1 = f3;
            }
            if(f3 >= 0.0f && f3 < f2) {
                f2 = f3;
            }
        }
        return l.calculateFinalOffset-Fhqu1e0(i.calculateFinalSnappingItem(lazyListState0.getDensity$foundation_release(), f), f1, f2);
    }
}

