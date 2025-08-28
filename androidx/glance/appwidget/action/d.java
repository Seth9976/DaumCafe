package androidx.glance.appwidget.action;

import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;

public final class d {
    public static final d INSTANCE;

    static {
        d.INSTANCE = new d();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final PendingIntent getForegroundServicePendingIntent(Context context0, Intent intent0) {
        return PendingIntent.getForegroundService(context0, 0, intent0, 0xC000000);
    }
}

