package androidx.window.layout;

import U7.l;
import com.google.common.base.z;
import kotlin.Metadata;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;

public final class WindowMetricsCalculator.Companion {
    public static final WindowMetricsCalculator.Companion a;
    public static Object b;

    static {
        WindowMetricsCalculator.Companion.a = new WindowMetricsCalculator.Companion();  // 初始化器: Ljava/lang/Object;-><init>()V
        WindowMetricsCalculator.Companion.b = WindowMetricsCalculator.Companion.decorator.1.INSTANCE;
    }

    public final P getOrCreate() {
        return (P)((l)WindowMetricsCalculator.Companion.b).invoke(Q.INSTANCE);
    }

    public final void overrideDecorator(S s0) {
        A.checkNotNullParameter(s0, "overridingDecorator");
        WindowMetricsCalculator.Companion.b = new l() {
            {
                super(1, object0, S.class, "decorate", "decorate(Landroidx/window/layout/WindowMetricsCalculator;)Landroidx/window/layout/WindowMetricsCalculator;", 0);
            }

            public final P invoke(P p0) {
                A.checkNotNullParameter(p0, "p0");
                z.y(this.receiver);
                throw null;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((P)object0));
            }
        };
    }

    public final void reset() {
        WindowMetricsCalculator.Companion.b = androidx.window.layout.WindowMetricsCalculator.Companion.reset.1.INSTANCE;

        @Metadata(d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0004\u001A\u00020\u00002\u0006\u0010\u0001\u001A\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Landroidx/window/layout/P;", "it", "invoke", "(Landroidx/window/layout/P;)Landroidx/window/layout/P;", "<anonymous>"}, k = 3, mv = {1, 6, 0})
        final class androidx.window.layout.WindowMetricsCalculator.Companion.reset.1 extends Lambda implements l {
            public static final androidx.window.layout.WindowMetricsCalculator.Companion.reset.1 INSTANCE;

            static {
                androidx.window.layout.WindowMetricsCalculator.Companion.reset.1.INSTANCE = new androidx.window.layout.WindowMetricsCalculator.Companion.reset.1();
            }

            public androidx.window.layout.WindowMetricsCalculator.Companion.reset.1() {
                super(1);
            }

            public final P invoke(P p0) {
                A.checkNotNullParameter(p0, "it");
                return p0;
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((P)object0));
            }
        }

    }
}

