package androidx.glance.appwidget;

import android.widget.RemoteViews;

public final class t0 {
    public static final t0 INSTANCE;

    static {
        t0.INSTANCE = new t0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final RemoteViews copyRemoteViews(RemoteViews remoteViews0) {
        return new RemoteViews(remoteViews0);
    }
}

