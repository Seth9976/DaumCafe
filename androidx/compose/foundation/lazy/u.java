package androidx.compose.foundation.lazy;

import androidx.compose.foundation.lazy.layout.K;
import androidx.compose.foundation.lazy.layout.V;
import androidx.compose.runtime.A0;
import androidx.compose.runtime.D1;
import kotlin.jvm.internal.s;

public final class u {
    public static final int $stable = 8;
    public final A0 a;
    public final A0 b;
    public boolean c;
    public Object d;
    public final V e;

    public u() {
        this(0, 0, 3, null);
    }

    public u(int v, int v1) {
        super();
        this.a = D1.mutableIntStateOf(v);
        this.b = D1.mutableIntStateOf(v1);
        this.e = new V(v, 30, 100);
    }

    public u(int v, int v1, int v2, s s0) {
        if((v2 & 1) != 0) {
            v = 0;
        }
        if((v2 & 2) != 0) {
            v1 = 0;
        }
        this(v, v1);
    }

    public final void a(int v, int v1) {
        if(((float)v) < 0.0f) {
            throw new IllegalArgumentException(("Index should be non-negative (" + v + ')').toString());
        }
        this.setIndex(v);
        this.e.update(v);
        this.b.setIntValue(v1);
    }

    public final int getIndex() {
        return this.a.getIntValue();
    }

    public final V getNearestRangeState() {
        return this.e;
    }

    public final int getScrollOffset() {
        return this.b.getIntValue();
    }

    public final void requestPositionAndForgetLastKnownKey(int v, int v1) {
        this.a(v, v1);
        this.d = null;
    }

    public final void setIndex(int v) {
        this.a.setIntValue(v);
    }

    public final void updateFromMeasureResult(o o0) {
        p p0 = o0.getFirstVisibleItem();
        this.d = p0 == null ? null : p0.getKey();
        if(this.c || o0.getTotalItemsCount() > 0) {
            this.c = true;
            int v = o0.getFirstVisibleItemScrollOffset();
            if(((float)v) < 0.0f) {
                throw new IllegalStateException(("scrollOffset should be non-negative (" + v + ')').toString());
            }
            p p1 = o0.getFirstVisibleItem();
            this.a((p1 == null ? 0 : p1.getIndex()), v);
        }
    }

    public final void updateScrollOffset(int v) {
        if(((float)v) < 0.0f) {
            throw new IllegalStateException(("scrollOffset should be non-negative (" + v + ')').toString());
        }
        this.b.setIntValue(v);
    }

    public final int updateScrollPositionIfTheFirstItemWasMoved(l l0, int v) {
        int v1 = K.findIndexByKey(l0, this.d, v);
        if(v != v1) {
            this.setIndex(v1);
            this.e.update(v);
        }
        return v1;
    }
}

