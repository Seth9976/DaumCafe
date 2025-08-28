package androidx.compose.material3.internal;

public final class h implements f {
    public final AnchoredDraggableState a;

    public h(AnchoredDraggableState anchoredDraggableState0) {
        super();
        this.a = anchoredDraggableState0;
    }

    @Override  // androidx.compose.material3.internal.f
    public void dragTo(float f, float f1) {
        AnchoredDraggableState.access$setOffset(this.a, f);
        AnchoredDraggableState.access$setLastVelocity(this.a, f1);
    }
}

