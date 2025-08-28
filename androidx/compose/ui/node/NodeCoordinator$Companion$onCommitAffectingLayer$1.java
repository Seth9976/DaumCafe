package androidx.compose.ui.node;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/NodeCoordinator;", "coordinator", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NodeCoordinator.Companion.onCommitAffectingLayer.1 extends Lambda implements l {
    public static final NodeCoordinator.Companion.onCommitAffectingLayer.1 INSTANCE;

    static {
        NodeCoordinator.Companion.onCommitAffectingLayer.1.INSTANCE = new NodeCoordinator.Companion.onCommitAffectingLayer.1();
    }

    public NodeCoordinator.Companion.onCommitAffectingLayer.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((NodeCoordinator)object0));
        return L.INSTANCE;
    }

    public final void invoke(NodeCoordinator nodeCoordinator0) {
        U0 u00 = nodeCoordinator0.getLayer();
        if(u00 != null) {
            u00.invalidate();
        }
    }
}

