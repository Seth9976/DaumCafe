package androidx.compose.foundation.lazy.layout;

import U7.l;
import androidx.compose.ui.node.TraversableNode.Companion.TraverseDescendantsAction;
import androidx.compose.ui.node.k1;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Landroidx/compose/ui/node/k1;", "it", "Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "invoke", "(Landroidx/compose/ui/node/k1;)Landroidx/compose/ui/node/TraversableNode$Companion$TraverseDescendantsAction;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class PrefetchHandleProvider.HandleAndRequestImpl.resolveNestedPrefetchStates.1 extends Lambda implements l {
    final Ref.ObjectRef $nestedStates;

    public PrefetchHandleProvider.HandleAndRequestImpl.resolveNestedPrefetchStates.1(Ref.ObjectRef ref$ObjectRef0) {
        this.$nestedStates = ref$ObjectRef0;
        super(1);
    }

    public final TraversableNode.Companion.TraverseDescendantsAction invoke(k1 k10) {
        A.checkNotNull(k10, "null cannot be cast to non-null type androidx.compose.foundation.lazy.layout.TraversablePrefetchStateNode");
        c0 c00 = ((v0)k10).getPrefetchState();
        Ref.ObjectRef ref$ObjectRef0 = this.$nestedStates;
        List list0 = (List)ref$ObjectRef0.element;
        if(list0 == null) {
            list0 = h0.mutableListOf(new c0[]{c00});
        }
        else {
            list0.add(c00);
        }
        ref$ObjectRef0.element = list0;
        return TraversableNode.Companion.TraverseDescendantsAction.SkipSubtreeAndContinueTraversal;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((k1)object0));
    }
}

