package androidx.compose.material3.internal;

import androidx.compose.foundation.gestures.w;

public final class i implements w {
    public final AnchoredDraggableState a;

    public i(AnchoredDraggableState anchoredDraggableState0) {
        super();
        this.a = anchoredDraggableState0;
    }

    @Override  // androidx.compose.foundation.gestures.w
    public void dragBy(float f) {
        float f1 = this.a.newOffsetForDelta$material3_release(f);
        f.dragTo$default(this.a.o, f1, 0.0f, 2, null);
    }
}

