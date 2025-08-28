package androidx.compose.ui.input.pointer;

import U7.l;
import androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/r;", "it", "Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "invoke", "(Landroidx/compose/ui/input/pointer/r;)Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PointerHoverIconModifierNode.findDescendantNodeWithCursorInBounds.1 extends Lambda implements l {
    final Ref.ObjectRef $descendantNodeWithCursorInBounds;

    public PointerHoverIconModifierNode.findDescendantNodeWithCursorInBounds.1(Ref.ObjectRef ref$ObjectRef0) {
        this.$descendantNodeWithCursorInBounds = ref$ObjectRef0;
        super(1);
    }

    public final TraversableNode.Companion.TraverseDescendantsAction invoke(r r0) {
        TraversableNode.Companion.TraverseDescendantsAction traversableNode$Companion$TraverseDescendantsAction0 = TraversableNode.Companion.TraverseDescendantsAction.ContinueTraversal;
        if(r.access$getCursorInBoundsOfNode$p(r0)) {
            this.$descendantNodeWithCursorInBounds.element = r0;
            return r0.getOverrideDescendants() ? TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal : traversableNode$Companion$TraverseDescendantsAction0;
        }
        return traversableNode$Companion$TraverseDescendantsAction0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((r)object0));
    }
}

