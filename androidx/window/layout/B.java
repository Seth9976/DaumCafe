package androidx.window.layout;

import android.app.Activity;
import android.graphics.Rect;
import kotlin.jvm.internal.A;

public final class b {
    public static final b INSTANCE;

    static {
        b.INSTANCE = new b();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final Rect currentWindowBounds(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        Rect rect0 = activity0.getWindowManager().getCurrentWindowMetrics().getBounds();
        A.checkNotNullExpressionValue(rect0, "activity.windowManager.currentWindowMetrics.bounds");
        return rect0;
    }

    public final Rect maximumWindowBounds(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        Rect rect0 = activity0.getWindowManager().getMaximumWindowMetrics().getBounds();
        A.checkNotNullExpressionValue(rect0, "activity.windowManager.maximumWindowMetrics.bounds");
        return rect0;
    }
}

