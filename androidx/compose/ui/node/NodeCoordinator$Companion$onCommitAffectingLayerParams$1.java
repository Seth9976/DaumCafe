package androidx.compose.ui.node;

import U7.l;
import androidx.compose.ui.platform.AndroidComposeView;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/NodeCoordinator;", "coordinator", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/NodeCoordinator;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class NodeCoordinator.Companion.onCommitAffectingLayerParams.1 extends Lambda implements l {
    public static final NodeCoordinator.Companion.onCommitAffectingLayerParams.1 INSTANCE;

    static {
        NodeCoordinator.Companion.onCommitAffectingLayerParams.1.INSTANCE = new NodeCoordinator.Companion.onCommitAffectingLayerParams.1();
    }

    public NodeCoordinator.Companion.onCommitAffectingLayerParams.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((NodeCoordinator)object0));
        return L.INSTANCE;
    }

    public final void invoke(NodeCoordinator nodeCoordinator0) {
        if(nodeCoordinator0.isValidOwnerScope()) {
            E e0 = nodeCoordinator0.E;
            if(e0 == null) {
                nodeCoordinator0.u(true);
                return;
            }
            NodeCoordinator.N.copyFrom(e0);
            nodeCoordinator0.u(true);
            if(!NodeCoordinator.N.hasSameValuesAs(e0)) {
                LayoutNode layoutNode0 = nodeCoordinator0.getLayoutNode();
                LayoutNodeLayoutDelegate layoutNodeLayoutDelegate0 = layoutNode0.getLayoutDelegate$ui_release();
                if(layoutNodeLayoutDelegate0.getChildrenAccessingCoordinatesDuringPlacement() > 0) {
                    if(layoutNodeLayoutDelegate0.getCoordinatesAccessedDuringModifierPlacement() || layoutNodeLayoutDelegate0.getCoordinatesAccessedDuringPlacement()) {
                        LayoutNode.requestRelayout$ui_release$default(layoutNode0, false, 1, null);
                    }
                    layoutNodeLayoutDelegate0.getMeasurePassDelegate$ui_release().notifyChildrenUsingCoordinatesWhilePlacing();
                }
                X0 x00 = layoutNode0.getOwner$ui_release();
                if(x00 != null) {
                    ((AndroidComposeView)x00).requestOnPositionedCallback(layoutNode0);
                }
            }
        }
    }
}

