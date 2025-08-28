package androidx.glance.appwidget.action;

import android.os.StrictMode.VmPolicy.Builder;

public final class w {
    public static final w INSTANCE;

    static {
        w.INSTANCE = new w();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final StrictMode.VmPolicy.Builder permitUnsafeIntentLaunch(StrictMode.VmPolicy.Builder strictMode$VmPolicy$Builder0) {
        return strictMode$VmPolicy$Builder0.permitUnsafeIntentLaunch();
    }
}

