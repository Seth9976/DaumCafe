package androidx.compose.foundation;

import U7.a;
import androidx.compose.runtime.Z0;
import androidx.compose.ui.layout.L0;
import androidx.compose.ui.node.i;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref.ObjectRef;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class FocusablePinnableContainerNode.retrievePinnableContainer.1 extends Lambda implements a {
    final Ref.ObjectRef $container;

    public FocusablePinnableContainerNode.retrievePinnableContainer.1(Ref.ObjectRef ref$ObjectRef0, L l0) {
        this.$container = ref$ObjectRef0;
        L.this = l0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return kotlin.L.INSTANCE;
    }

    public final void invoke() {
        Z0 z00 = L0.getLocalPinnableContainer();
        this.$container.element = i.currentValueOf(L.this, z00);
    }
}

