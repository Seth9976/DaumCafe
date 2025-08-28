package androidx.compose.foundation.gestures;

public final class n implements w {
    public final DefaultDraggableState a;

    public n(DefaultDraggableState defaultDraggableState0) {
        super();
        this.a = defaultDraggableState0;
    }

    @Override  // androidx.compose.foundation.gestures.w
    public void dragBy(float f) {
        this.a.getOnDelta().invoke(f);
    }
}

