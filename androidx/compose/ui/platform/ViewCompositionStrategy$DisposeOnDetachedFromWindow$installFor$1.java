package androidx.compose.ui.platform;

import U7.a;
import kotlin.L;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"Lkotlin/L;", "invoke", "()V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class ViewCompositionStrategy.DisposeOnDetachedFromWindow.installFor.1 extends Lambda implements a {
    final y1 $listener;
    final androidx.compose.ui.platform.a $view;

    public ViewCompositionStrategy.DisposeOnDetachedFromWindow.installFor.1(androidx.compose.ui.platform.a a0, y1 y10) {
        this.$view = a0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        this.invoke();
        return L.INSTANCE;
    }

    public final void invoke() {
        this.$view.removeOnAttachStateChangeListener(null);
    }
}

