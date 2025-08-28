package androidx.compose.ui.node;

import U7.p;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001A\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Landroidx/compose/ui/node/g;", "Landroidx/compose/ui/w;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/g;Landroidx/compose/ui/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ComposeUiNode.Companion.SetModifier.1 extends Lambda implements p {
    public static final ComposeUiNode.Companion.SetModifier.1 INSTANCE;

    static {
        ComposeUiNode.Companion.SetModifier.1.INSTANCE = new ComposeUiNode.Companion.SetModifier.1();
    }

    public ComposeUiNode.Companion.SetModifier.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((g)object0), ((w)object1));
        return L.INSTANCE;
    }

    public final void invoke(g g0, w w0) {
        ((LayoutNode)g0).setModifier(w0);
    }
}

