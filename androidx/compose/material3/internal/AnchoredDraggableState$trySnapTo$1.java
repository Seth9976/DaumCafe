package androidx.compose.material3.internal;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001\"\u0004\b\u0000\u0010\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"T", "Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AnchoredDraggableState.trySnapTo.1 extends Lambda implements a {
    final Object $targetValue;

    public AnchoredDraggableState.trySnapTo.1(AnchoredDraggableState anchoredDraggableState0, Object object0) {
        AnchoredDraggableState.this = anchoredDraggableState0;
        this.$targetValue = object0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        f f0 = AnchoredDraggableState.access$getAnchoredDragScope$p(AnchoredDraggableState.this);
        AnchoredDraggableState anchoredDraggableState0 = AnchoredDraggableState.this;
        Object object0 = this.$targetValue;
        float f1 = ((E)anchoredDraggableState0.getAnchors()).positionOf(object0);
        if(!Float.isNaN(f1)) {
            f.dragTo$default(f0, f1, 0.0f, 2, null);
            AnchoredDraggableState.access$setDragTarget(anchoredDraggableState0, null);
        }
        AnchoredDraggableState.access$setCurrentValue(anchoredDraggableState0, object0);
    }
}

