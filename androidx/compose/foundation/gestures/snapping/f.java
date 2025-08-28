package androidx.compose.foundation.gestures.snapping;

import Z7.B;
import androidx.compose.foundation.lazy.grid.LazyGridState;
import androidx.compose.foundation.lazy.grid.u;
import androidx.compose.foundation.lazy.grid.v;
import java.util.List;

public final class f implements m {
    public final LazyGridState a;
    public final p b;

    public f(LazyGridState lazyGridState0, p p0) {
        super();
        this.a = lazyGridState0;
        this.b = p0;
    }

    @Override  // androidx.compose.foundation.gestures.snapping.m
    public float calculateApproachOffset(float f, float f1) {
        float f2 = Math.abs(f1);
        u u0 = (u)this.a.getLayoutInfo();
        int v = 0;
        if(!u0.getVisibleItemsInfo().isEmpty()) {
            int v1 = u0.getVisibleItemsInfo().size();
            for(Object object0: u0.getVisibleItemsInfo()) {
                v += g.sizeOnMainAxis(((androidx.compose.foundation.lazy.grid.m)object0), u0.getOrientation());
            }
            v /= v1;
        }
        return Math.signum(f1) * B.coerceAtLeast(f2 - ((float)v), 0.0f);
    }

    @Override  // androidx.compose.foundation.gestures.snapping.m
    public float calculateSnapOffset(float f) {
        LazyGridState lazyGridState0 = this.a;
        List list0 = ((u)lazyGridState0.getLayoutInfo()).getVisibleItemsInfo();
        int v = list0.size();
        float f1 = -Infinityf;
        float f2 = Infinityf;
        for(int v1 = 0; v1 < v; ++v1) {
            androidx.compose.foundation.lazy.grid.m m0 = (androidx.compose.foundation.lazy.grid.m)list0.get(v1);
            int v2 = g.getSingleAxisViewportSize(lazyGridState0.getLayoutInfo());
            int v3 = ((u)lazyGridState0.getLayoutInfo()).getBeforeContentPadding();
            int v4 = ((u)lazyGridState0.getLayoutInfo()).getAfterContentPadding();
            int v5 = g.sizeOnMainAxis(m0, ((u)lazyGridState0.getLayoutInfo()).getOrientation());
            int v6 = g.offsetOnMainAxis(m0, ((u)lazyGridState0.getLayoutInfo()).getOrientation());
            int v7 = ((v)m0).getIndex();
            int v8 = ((u)lazyGridState0.getLayoutInfo()).getTotalItemsCount();
            float f3 = q.calculateDistanceToDesiredSnapPosition(v2, v3, v4, v5, v6, v7, this.b, v8);
            if(f3 <= 0.0f && f3 > f1) {
                f1 = f3;
            }
            if(f3 >= 0.0f && f3 < f2) {
                f2 = f3;
            }
        }
        return l.calculateFinalOffset-Fhqu1e0(i.calculateFinalSnappingItem(lazyGridState0.getDensity$foundation_release(), f), f1, f2);
    }
}

