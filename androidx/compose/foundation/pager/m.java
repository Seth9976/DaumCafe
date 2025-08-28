package androidx.compose.foundation.pager;

import Z7.B;
import androidx.compose.animation.core.e;
import androidx.compose.foundation.gestures.g;

public final class m implements g {
    public final PagerState a;
    public final g b;
    public final e c;

    public m(PagerState pagerState0, g g0) {
        super();
        this.a = pagerState0;
        this.b = g0;
        this.c = g0.getScrollAnimationSpec();
    }

    @Override  // androidx.compose.foundation.gestures.g
    public float calculateScrollDistance(float f, float f1, float f2) {
        float f3 = this.b.calculateScrollDistance(f, f1, f2);
        int v = Float.compare(f3, 0.0f);
        PagerState pagerState0 = this.a;
        if(v == 0) {
            return pagerState0.getFirstVisiblePageOffset$foundation_release() == 0 ? 0.0f : B.coerceIn((pagerState0.getLastScrolledForward() ? ((float)pagerState0.getFirstVisiblePageOffset$foundation_release()) * -1.0f + ((float)pagerState0.getPageSizeWithSpacing$foundation_release()) : ((float)pagerState0.getFirstVisiblePageOffset$foundation_release()) * -1.0f), -f2, f2);
        }
        float f4;
        for(f4 = ((float)pagerState0.getFirstVisiblePageOffset$foundation_release()) * -1.0f; f3 > 0.0f && f4 < f3; f4 += (float)pagerState0.getPageSizeWithSpacing$foundation_release()) {
        }
        float f5;
        for(f5 = f4; v < 0 && f5 > f3; f5 -= (float)pagerState0.getPageSizeWithSpacing$foundation_release()) {
        }
        return f5;
    }

    public final g getDefaultBringIntoViewSpec() {
        return this.b;
    }

    public final PagerState getPagerState() {
        return this.a;
    }

    @Override  // androidx.compose.foundation.gestures.g
    public e getScrollAnimationSpec() {
        return this.c;
    }
}

