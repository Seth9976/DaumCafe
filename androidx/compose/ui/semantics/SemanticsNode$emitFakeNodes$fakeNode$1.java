package androidx.compose.ui.semantics;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001A\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/compose/ui/semantics/w;", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/semantics/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class SemanticsNode.emitFakeNodes.fakeNode.1 extends Lambda implements l {
    final androidx.compose.ui.semantics.l $nodeRole;

    public SemanticsNode.emitFakeNodes.fakeNode.1(androidx.compose.ui.semantics.l l0) {
        this.$nodeRole = l0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((w)object0));
        return L.INSTANCE;
    }

    public final void invoke(w w0) {
        SemanticsPropertiesKt.setRole-kuIjeqM(w0, this.$nodeRole.unbox-impl());
    }
}

