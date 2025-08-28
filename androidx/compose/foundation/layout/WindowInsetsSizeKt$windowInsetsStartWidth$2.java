package androidx.compose.foundation.layout;

import U7.q;
import androidx.compose.ui.unit.LayoutDirection;
import g0.e;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;

@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\u0010\b\u001A\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001A\u00020\u00012\u0006\u0010\u0004\u001A\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Landroidx/compose/foundation/layout/p1;", "Landroidx/compose/ui/unit/LayoutDirection;", "layoutDirection", "Lg0/e;", "density", "", "invoke", "(Landroidx/compose/foundation/layout/p1;Landroidx/compose/ui/unit/LayoutDirection;Lg0/e;)Ljava/lang/Integer;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
final class WindowInsetsSizeKt.windowInsetsStartWidth.2 extends Lambda implements q {
    public static final WindowInsetsSizeKt.windowInsetsStartWidth.2 INSTANCE;

    static {
        WindowInsetsSizeKt.windowInsetsStartWidth.2.INSTANCE = new WindowInsetsSizeKt.windowInsetsStartWidth.2();
    }

    public WindowInsetsSizeKt.windowInsetsStartWidth.2() {
        super(3);
    }

    public final Integer invoke(p1 p10, LayoutDirection layoutDirection0, e e0) {
        return layoutDirection0 == LayoutDirection.Ltr ? p10.getLeft(e0, layoutDirection0) : p10.getRight(e0, layoutDirection0);
    }

    @Override  // U7.q
    public Object invoke(Object object0, Object object1, Object object2) {
        return this.invoke(((p1)object0), ((LayoutDirection)object1), ((e)object2));
    }
}

