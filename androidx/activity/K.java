package androidx.activity;

import android.app.Activity;
import android.window.OnBackInvokedDispatcher;
import kotlin.jvm.internal.A;

public final class k {
    public static final k INSTANCE;

    static {
        k.INSTANCE = new k();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final OnBackInvokedDispatcher getOnBackInvokedDispatcher(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        OnBackInvokedDispatcher onBackInvokedDispatcher0 = activity0.getOnBackInvokedDispatcher();
        A.checkNotNullExpressionValue(onBackInvokedDispatcher0, "activity.getOnBackInvokedDispatcher()");
        return onBackInvokedDispatcher0;
    }
}

