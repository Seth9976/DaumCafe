package androidx.compose.ui.node;

import U7.a;
import androidx.compose.ui.v;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NodeCoordinator.hit.1 extends Lambda implements a {
    final w $hitTestResult;
    final E0 $hitTestSource;
    final boolean $isInLayer;
    final boolean $isTouchEvent;
    final long $pointerPosition;
    final v $this_hit;

    public NodeCoordinator.hit.1(NodeCoordinator nodeCoordinator0, v v0, E0 e00, long v1, w w0, boolean z, boolean z1) {
        NodeCoordinator.this = nodeCoordinator0;
        this.$this_hit = v0;
        this.$hitTestSource = e00;
        this.$pointerPosition = v1;
        this.$hitTestResult = w0;
        this.$isTouchEvent = z;
        this.$isInLayer = z1;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        int v = this.$hitTestSource.entityType-OLwlOKw();
        v v1 = F0.access$nextUntil-hw7D004(this.$this_hit, v, 2);
        NodeCoordinator.access$hit-1hIXUjU(NodeCoordinator.this, v1, this.$hitTestSource, this.$pointerPosition, this.$hitTestResult, this.$isTouchEvent, this.$isInLayer);
    }
}

