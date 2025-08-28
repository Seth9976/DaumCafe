package androidx.compose.ui.draganddrop;

import U7.l;
import androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction;
import androidx.compose.ui.node.k1;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003\"\b\b\u0000\u0010\u0001*\u00020\u00002\u0006\u0010\u0002\u001A\u00028\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/k1;", "T", "child", "Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "invoke", "(Landroidx/compose/ui/node/k1;)Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
public final class DragAndDropNodeKt.firstDescendantOrNull.1 extends Lambda implements l {
    final Ref.ObjectRef $match;
    final l $predicate;

    public DragAndDropNodeKt.firstDescendantOrNull.1(l l0, Ref.ObjectRef ref$ObjectRef0) {
        this.$predicate = l0;
        this.$match = ref$ObjectRef0;
        super(1);
    }

    public final TraversableNode.Companion.TraverseDescendantsAction invoke(k1 k10) {
        if(((Boolean)this.$predicate.invoke(k10)).booleanValue()) {
            this.$match.element = k10;
            return TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal;
        }
        return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((k1)object0));
    }
}

