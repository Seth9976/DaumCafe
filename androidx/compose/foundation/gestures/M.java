package androidx.compose.foundation.gestures;

import O.i;

public final class m implements q {
    public final DefaultDraggable2DState a;

    public m(DefaultDraggable2DState defaultDraggable2DState0) {
        super();
        this.a = defaultDraggable2DState0;
    }

    @Override  // androidx.compose.foundation.gestures.q
    public void dragBy-k-4lQ0M(long v) {
        this.a.getOnDelta().invoke(i.box-impl(v));
    }
}

