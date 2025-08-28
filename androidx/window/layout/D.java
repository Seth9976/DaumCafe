package androidx.window.layout;

import android.view.DisplayCutout;
import kotlin.jvm.internal.A;

public final class d {
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final int safeInsetBottom(DisplayCutout displayCutout0) {
        A.checkNotNullParameter(displayCutout0, "displayCutout");
        return displayCutout0.getSafeInsetBottom();
    }

    public final int safeInsetLeft(DisplayCutout displayCutout0) {
        A.checkNotNullParameter(displayCutout0, "displayCutout");
        return displayCutout0.getSafeInsetLeft();
    }

    public final int safeInsetRight(DisplayCutout displayCutout0) {
        A.checkNotNullParameter(displayCutout0, "displayCutout");
        return displayCutout0.getSafeInsetRight();
    }

    public final int safeInsetTop(DisplayCutout displayCutout0) {
        A.checkNotNullParameter(displayCutout0, "displayCutout");
        return displayCutout0.getSafeInsetTop();
    }
}

