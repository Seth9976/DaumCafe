package androidx.compose.material3;

import U7.l;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u000E\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001A\u00020\u00022\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "delta", "Lkotlin/L;", "invoke", "(F)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class AppBarKt.SingleRowTopAppBar.appBarDragModifier.1.1 extends Lambda implements l {
    final U2 $scrollBehavior;

    public AppBarKt.SingleRowTopAppBar.appBarDragModifier.1.1(U2 u20) {
        this.$scrollBehavior = u20;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        this.invoke(((Number)object0).floatValue());
        return L.INSTANCE;
    }

    public final void invoke(float f) {
        W2 w20 = this.$scrollBehavior.getState();
        w20.setHeightOffset(w20.getHeightOffset() + f);
    }
}

