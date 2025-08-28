package androidx.compose.ui.focus;

import U7.l;
import androidx.compose.ui.layout.o;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000B\n\u0002\b\u0003\u0010\u0004\u001A\u0004\u0018\u00010\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/layout/o;", "", "invoke", "(Landroidx/compose/ui/layout/o;)Ljava/lang/Boolean;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class OneDimensionalFocusSearchKt.generateAndSearchChildren.1 extends Lambda implements l {
    final int $direction;
    final FocusTargetNode $focusedItem;
    final l $onFound;
    final FocusTargetNode $this_generateAndSearchChildren;

    public OneDimensionalFocusSearchKt.generateAndSearchChildren.1(FocusTargetNode focusTargetNode0, FocusTargetNode focusTargetNode1, int v, l l0) {
        this.$this_generateAndSearchChildren = focusTargetNode0;
        this.$focusedItem = focusTargetNode1;
        this.$direction = v;
        this.$onFound = l0;
        super(1);
    }

    public final Boolean invoke(o o0) {
        boolean z = P.access$searchChildren-4C6V_qg(this.$this_generateAndSearchChildren, this.$focusedItem, this.$direction, this.$onFound);
        return z || !o0.getHasMoreContent() ? Boolean.valueOf(z) : null;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((o)object0));
    }
}

