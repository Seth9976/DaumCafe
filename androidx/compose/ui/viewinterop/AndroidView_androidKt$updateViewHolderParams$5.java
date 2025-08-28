package androidx.compose.ui.viewinterop;

import U7.p;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.L;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\b\u001A\u00020\u0005\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\u0006\u0010\u0004\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroid/view/View;", "T", "Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/unit/LayoutDirection;", "it", "Lkotlin/L;", "invoke", "(Landroidx/compose/ui/node/LayoutNode;Landroidx/compose/ui/unit/LayoutDirection;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AndroidView_androidKt.updateViewHolderParams.5 extends Lambda implements p {
    public static final AndroidView_androidKt.updateViewHolderParams.5 INSTANCE;

    static {
        AndroidView_androidKt.updateViewHolderParams.5.INSTANCE = new AndroidView_androidKt.updateViewHolderParams.5();
    }

    public AndroidView_androidKt.updateViewHolderParams.5() {
        super(2);
    }

    @Override  // U7.p
    public Object invoke(Object object0, Object object1) {
        this.invoke(((LayoutNode)object0), ((LayoutDirection)object1));
        return L.INSTANCE;
    }

    public final void invoke(LayoutNode layoutNode0, LayoutDirection layoutDirection0) {
        ViewFactoryHolder viewFactoryHolder0 = AndroidView_androidKt.access$requireViewFactoryHolder(layoutNode0);
        int v = e.$EnumSwitchMapping$0[layoutDirection0.ordinal()];
        int v1 = 1;
        if(v == 1) {
            v1 = 0;
        }
        else if(v != 2) {
            throw new NoWhenBranchMatchedException();
        }
        viewFactoryHolder0.setLayoutDirection(v1);
    }
}

