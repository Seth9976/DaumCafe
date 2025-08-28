package androidx.compose.ui.input.pointer;

import U7.l;
import androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.BooleanRef;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/r;", "it", "Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "invoke", "(Landroidx/compose/ui/input/pointer/r;)Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PointerHoverIconModifierNode.displayIconIfDescendantsDoNotHavePriority.1 extends Lambda implements l {
    final Ref.BooleanRef $hasIconRightsOverDescendants;

    public PointerHoverIconModifierNode.displayIconIfDescendantsDoNotHavePriority.1(Ref.BooleanRef ref$BooleanRef0) {
        this.$hasIconRightsOverDescendants = ref$BooleanRef0;
        super(1);
    }

    public final TraversableNode.Companion.TraverseDescendantsAction invoke(r r0) {
        if(r.access$getCursorInBoundsOfNode$p(r0)) {
            this.$hasIconRightsOverDescendants.element = false;
            return TraversableNode.Companion.TraverseDescendantsAction.CancelTraversal;
        }
        return TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((r)object0));
    }
}

