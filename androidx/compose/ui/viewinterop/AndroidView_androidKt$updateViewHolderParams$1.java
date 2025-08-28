package androidx.compose.ui.viewinterop;

import U7.p;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.w;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001A\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/w;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/w;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AndroidView_androidKt.updateViewHolderParams.1 extends Lambda implements p {
    public static final AndroidView_androidKt.updateViewHolderParams.1 INSTANCE;

    static {
        AndroidView_androidKt.updateViewHolderParams.1.INSTANCE = new AndroidView_androidKt.updateViewHolderParams.1();
    }

    public AndroidView_androidKt.updateViewHolderParams.1() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((LayoutNode)object0), ((w)object1));
        return L.INSTANCE;
    }

    public final void invoke(LayoutNode layoutNode0, w w0) {
        AndroidView_androidKt.access$requireViewFactoryHolder(layoutNode0).setModifier(w0);
    }
}

