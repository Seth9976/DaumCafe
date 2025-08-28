package androidx.compose.material3.carousel;

import androidx.compose.foundation.gestures.snapping.p;

public final class w implements p {
    public final m a;

    public w(m m0) {
        super();
        this.a = m0;
    }

    @Override  // androidx.compose.foundation.gestures.snapping.p
    public int position(int v, int v1, int v2, int v3, int v4, int v5) {
        return x.getSnapPositionOffset(this.a.getStrategy(), v4, v5);
    }
}

