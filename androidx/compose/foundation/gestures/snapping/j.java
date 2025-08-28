package androidx.compose.foundation.gestures.snapping;

import U7.q;
import Z7.B;
import androidx.compose.foundation.pager.A;
import androidx.compose.foundation.pager.PagerState;
import androidx.compose.foundation.pager.f;
import androidx.compose.foundation.pager.g;
import androidx.compose.foundation.pager.o;
import androidx.compose.foundation.pager.t;
import java.util.List;
import kotlin.Pair;

public final class j implements m {
    public final PagerState a;
    public final q b;
    public final A c;

    public j(PagerState pagerState0, A a0, q q0) {
        super();
        this.a = pagerState0;
        this.b = q0;
        this.c = a0;
    }

    @Override  // androidx.compose.foundation.gestures.snapping.m
    public float calculateApproachOffset(float f, float f1) {
        PagerState pagerState0 = this.a;
        int v = pagerState0.getPageSize$foundation_release();
        int v1 = pagerState0.getPageSpacing$foundation_release() + v;
        if(v1 == 0) {
            return 0.0f;
        }
        int v2 = f < 0.0f ? pagerState0.getFirstVisiblePage$foundation_release() + 1 : pagerState0.getFirstVisiblePage$foundation_release();
        int v3 = B.coerceIn(((int)(f1 / ((float)v1))) + v2, 0, pagerState0.getPageCount());
        int v4 = pagerState0.getPageSize$foundation_release();
        int v5 = pagerState0.getPageSpacing$foundation_release();
        int v6 = B.coerceAtLeast(Math.abs((B.coerceIn(this.c.calculateTargetPage(v2, v3, f, v4, v5), 0, pagerState0.getPageCount()) - v2) * v1) - v1, 0);
        return v6 == 0 ? 0.0f : Math.signum(f) * ((float)v6);
    }

    @Override  // androidx.compose.foundation.gestures.snapping.m
    public float calculateSnapOffset(float f) {
        PagerState pagerState0 = this.a;
        p p0 = ((t)pagerState0.getLayoutInfo()).getSnapPosition();
        List list0 = ((t)this.getLayoutInfo()).getVisiblePagesInfo();
        int v = list0.size();
        boolean z = false;
        float f1 = -Infinityf;
        float f2 = Infinityf;
        for(int v1 = 0; v1 < v; ++v1) {
            g g0 = (g)list0.get(v1);
            float f3 = androidx.compose.foundation.gestures.snapping.q.calculateDistanceToDesiredSnapPosition(androidx.compose.foundation.pager.p.getMainAxisViewportSize(this.getLayoutInfo()), ((t)this.getLayoutInfo()).getBeforeContentPadding(), ((t)this.getLayoutInfo()).getAfterContentPadding(), ((t)this.getLayoutInfo()).getPageSize(), ((f)g0).getOffset(), ((f)g0).getIndex(), p0, pagerState0.getPageCount());
            if(f3 <= 0.0f && f3 > f1) {
                f1 = f3;
            }
            if(f3 >= 0.0f && f3 < f2) {
                f2 = f3;
            }
        }
        if(f1 == -Infinityf) {
            f1 = f2;
        }
        if(f2 == Infinityf) {
            f2 = f1;
        }
        if(k.access$dragGestureDelta(pagerState0) == 0.0f) {
            z = true;
        }
        if(!pagerState0.getCanScrollForward()) {
            if(!z && k.access$isScrollingForward(pagerState0)) {
                f1 = 0.0f;
            }
            f2 = 0.0f;
        }
        if(!pagerState0.getCanScrollBackward()) {
            if(z || k.access$isScrollingForward(pagerState0)) {
                f1 = 0.0f;
            }
            else {
                f1 = 0.0f;
                f2 = 0.0f;
            }
        }
        Pair pair0 = kotlin.t.to(f1, f2);
        float f4 = ((Number)pair0.component1()).floatValue();
        float f5 = ((Number)pair0.component2()).floatValue();
        float f6 = ((Number)this.b.invoke(f, f4, f5)).floatValue();
        if(f6 != f4 && f6 != f5 && f6 != 0.0f) {
            throw new IllegalStateException(("Final Snapping Offset Should Be one of " + f4 + ", " + f5 + " or 0.0").toString());
        }
        return this.isValidDistance(f6) ? f6 : 0.0f;
    }

    public final o getLayoutInfo() {
        return this.a.getLayoutInfo();
    }

    public final boolean isValidDistance(float f) {
        return f != Infinityf && f != -Infinityf;
    }
}

