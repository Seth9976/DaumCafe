package androidx.compose.ui.node;

import U7.p;
import androidx.compose.ui.layout.n0;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/g;", "Landroidx/compose/ui/layout/n0;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/g;Landroidx/compose/ui/layout/n0;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposeUiNode.Companion.SetMeasurePolicy.1 extends Lambda implements p {
    public static final ComposeUiNode.Companion.SetMeasurePolicy.1 INSTANCE;

    static {
        ComposeUiNode.Companion.SetMeasurePolicy.1.INSTANCE = new ComposeUiNode.Companion.SetMeasurePolicy.1();
    }

    public ComposeUiNode.Companion.SetMeasurePolicy.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((g)object0), ((n0)object1));
        return L.INSTANCE;
    }

    public final void invoke(g g0, n0 n00) {
        ((LayoutNode)g0).setMeasurePolicy(n00);
    }
}

