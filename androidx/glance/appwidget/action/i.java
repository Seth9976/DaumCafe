package androidx.glance.appwidget.action;

import android.content.Context;
import android.content.Intent;

public final class i {
    public static final i INSTANCE;

    static {
        i.INSTANCE = new i();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void startForegroundService(Context context0, Intent intent0) {
        context0.startForegroundService(intent0);
    }
}

