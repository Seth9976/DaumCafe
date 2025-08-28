package androidx.compose.foundation.pager;

import androidx.compose.foundation.lazy.layout.K;
import androidx.compose.foundation.lazy.layout.V;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D1;
import androidx.compose.runtime.U0;
import androidx.compose.runtime.z0;
import kotlin.jvm.internal.s;

public final class w {
    public static final int $stable = 8;
    public final PagerState a;
    public final A0 b;
    public final z0 c;
    public boolean d;
    public Object e;
    public final V f;

    public w(int v, float f, PagerState pagerState0) {
        super();
        this.a = pagerState0;
        this.b = D1.mutableIntStateOf(v);
        this.c = U0.mutableFloatStateOf(f);
        this.f = new V(v, 30, 100);
    }

    public w(int v, float f, PagerState pagerState0, int v1, s s0) {
        if((v1 & 1) != 0) {
            v = 0;
        }
        if((v1 & 2) != 0) {
            f = 0.0f;
        }
        this(v, f, pagerState0);
    }

    public final void applyScrollDelta(int v) {
        float f = this.a.getPageSizeWithSpacing$foundation_release() == 0 ? 0.0f : ((float)v) / ((float)this.a.getPageSizeWithSpacing$foundation_release());
        float f1 = this.getCurrentPageOffsetFraction();
        this.c.setFloatValue(f1 + f);
    }

    public final int getCurrentPage() {
        return this.b.getIntValue();
    }

    public final float getCurrentPageOffsetFraction() {
        return this.c.getFloatValue();
    }

    public final V getNearestRangeState() {
        return this.f;
    }

    public final PagerState getState() {
        return this.a;
    }

    public final int matchPageWithKey(PagerLazyLayoutItemProvider pagerLazyLayoutItemProvider0, int v) {
        int v1 = K.findIndexByKey(pagerLazyLayoutItemProvider0, this.e, v);
        if(v != v1) {
            this.b.setIntValue(v1);
            this.f.update(v);
        }
        return v1;
    }

    public final void requestPositionAndForgetLastKnownKey(int v, float f) {
        this.b.setIntValue(v);
        this.f.update(v);
        this.c.setFloatValue(f);
        this.e = null;
    }

    public final void updateCurrentPageOffsetFraction(float f) {
        this.c.setFloatValue(f);
    }

    public final void updateFromMeasureResult(t t0) {
        f f0 = t0.getCurrentPage();
        this.e = f0 == null ? null : f0.getKey();
        if(this.d || !t0.getVisiblePagesInfo().isEmpty()) {
            this.d = true;
            f f1 = t0.getCurrentPage();
            int v = f1 == null ? 0 : f1.getIndex();
            this.b.setIntValue(v);
            this.f.update(v);
            this.c.setFloatValue(t0.getCurrentPageOffsetFraction());
        }
    }
}

