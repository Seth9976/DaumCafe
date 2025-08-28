package androidx.compose.ui.platform;

import M0.b;
import U7.a;
import kotlin.L;

public final class ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool implements C1 {
    public static final int $stable;
    public static final ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool INSTANCE;

    static {
        ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool.INSTANCE = new ViewCompositionStrategy.DisposeOnDetachedFromWindowOrReleasedFromPool();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // androidx.compose.ui.platform.C1
    public a installFor(androidx.compose.ui.platform.a a0) {
        A1 a10 = new A1(a0);
        a0.addOnAttachStateChangeListener(a10);
        z1 z10 = new z1(a0);
        M0.a.addPoolingContainerListener(a0, z10);
        return new a(a10, z10) {
            final A1 $listener;
            final b $poolingContainerListener;
            final androidx.compose.ui.platform.a $view;

            {
                this.$view = a0;
                this.$listener = a10;
                this.$poolingContainerListener = b0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                this.invoke();
                return L.INSTANCE;
            }

            public final void invoke() {
                this.$view.removeOnAttachStateChangeListener(this.$listener);
                M0.a.removePoolingContainerListener(this.$view, this.$poolingContainerListener);
            }
        };
    }
}

