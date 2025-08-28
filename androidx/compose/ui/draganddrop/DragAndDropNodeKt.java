package androidx.compose.ui.draganddrop;

import O.i;
import U7.l;
import androidx.compose.ui.layout.N;
import androidx.compose.ui.layout.O;
import androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction;
import androidx.compose.ui.node.k1;
import androidx.compose.ui.node.k;
import androidx.compose.ui.node.l1;
import androidx.compose.ui.v;
import g0.A;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

public abstract class DragAndDropNodeKt {
    public static final d DragAndDropModifierNode() {
        return new DragAndDropNode(androidx.compose.ui.draganddrop.DragAndDropNodeKt.DragAndDropModifierNode.1.INSTANCE);

        @Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/draganddrop/b;", "it", "Landroidx/compose/ui/draganddrop/g;", "invoke", "(Landroidx/compose/ui/draganddrop/b;)Landroidx/compose/ui/draganddrop/g;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
        final class androidx.compose.ui.draganddrop.DragAndDropNodeKt.DragAndDropModifierNode.1 extends Lambda implements l {
            public static final androidx.compose.ui.draganddrop.DragAndDropNodeKt.DragAndDropModifierNode.1 INSTANCE;

            static {
                androidx.compose.ui.draganddrop.DragAndDropNodeKt.DragAndDropModifierNode.1.INSTANCE = new androidx.compose.ui.draganddrop.DragAndDropNodeKt.DragAndDropModifierNode.1();
            }

            public androidx.compose.ui.draganddrop.DragAndDropNodeKt.DragAndDropModifierNode.1() {
                super(1);
            }

            public final g invoke(b b0) {
                return null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((b)object0));
            }
        }

    }

    public static final d DragAndDropModifierNode(l l0, g g0) {
        return new DragAndDropNode(new l(l0, g0) {
            final l $shouldStartDragAndDrop;
            final g $target;

            {
                this.$shouldStartDragAndDrop = l0;
                this.$target = g0;
                super(1);
            }

            // 去混淆评级： 低(20)
            public final g invoke(b b0) {
                return ((Boolean)this.$shouldStartDragAndDrop.invoke(b0)).booleanValue() ? this.$target : null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((b)object0));
            }
        });
    }

    public static final boolean access$contains-Uv8p0NA(d d0, long v) {
        if(((v)d0).getNode().isAttached()) {
            N n0 = k.requireLayoutNode(d0).getCoordinates();
            if(n0.isAttached()) {
                long v1 = n0.getSize-YbymL2g();
                long v2 = O.positionInRoot(n0);
                float f = i.getX-impl(v2);
                float f1 = i.getY-impl(v2);
                float f2 = ((float)A.getHeight-impl(v1)) + f1;
                float f3 = i.getX-impl(v);
                if(f <= f3 && f3 <= ((float)A.getWidth-impl(v1)) + f) {
                    float f4 = i.getY-impl(v);
                    return f1 <= f4 && f4 <= f2;
                }
            }
        }
        return false;
    }

    public static final void access$dispatchEntered(g g0, b b0) {
        g0.onEntered(b0);
        g0.onMoved(b0);
    }

    public static final void access$traverseSelfAndDescendants(k1 k10, l l0) {
        if(l0.invoke(k10) == TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal) {
            l1.traverseDescendants(k10, l0);
        }
    }
}

