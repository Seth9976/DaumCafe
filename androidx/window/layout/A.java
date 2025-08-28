package androidx.window.layout;

import android.app.Activity;
import kotlin.jvm.internal.A;

public final class a {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final boolean isInMultiWindowMode(Activity activity0) {
        A.checkNotNullParameter(activity0, "activity");
        return activity0.isInMultiWindowMode();
    }
}

