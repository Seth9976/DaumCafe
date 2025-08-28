package androidx.lifecycle;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import kotlin.jvm.internal.A;

public final class c0 {
    public static final c0 INSTANCE;

    static {
        c0.INSTANCE = new c0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static final void registerActivityLifecycleCallbacks(Activity activity0, Application.ActivityLifecycleCallbacks application$ActivityLifecycleCallbacks0) {
        A.checkNotNullParameter(activity0, "activity");
        A.checkNotNullParameter(application$ActivityLifecycleCallbacks0, "callback");
        activity0.registerActivityLifecycleCallbacks(application$ActivityLifecycleCallbacks0);
    }
}

