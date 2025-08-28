package androidx.compose.ui.input.pointer;

import U7.l;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/input/pointer/r;", "it", "", "invoke", "(Landroidx/compose/ui/input/pointer/r;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PointerHoverIconModifierNode.displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon.1 extends Lambda implements l {
    final Ref.ObjectRef $pointerHoverIconModifierNode;

    public PointerHoverIconModifierNode.displayIconFromAncestorNodeWithCursorInBoundsOrDefaultIcon.1(Ref.ObjectRef ref$ObjectRef0) {
        this.$pointerHoverIconModifierNode = ref$ObjectRef0;
        super(1);
    }

    public final Boolean invoke(r r0) {
        if(this.$pointerHoverIconModifierNode.element == null && r.access$getCursorInBoundsOfNode$p(r0)) {
            this.$pointerHoverIconModifierNode.element = r0;
            return true;
        }
        if(this.$pointerHoverIconModifierNode.element != null && r0.getOverrideDescendants() && r.access$getCursorInBoundsOfNode$p(r0)) {
            this.$pointerHoverIconModifierNode.element = r0;
        }
        return true;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((r)object0));
    }
}

