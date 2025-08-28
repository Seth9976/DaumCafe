package androidx.glance.appwidget;

import android.widget.RemoteViews;

public final class u0 {
    public static final u0 INSTANCE;

    static {
        u0.INSTANCE = new u0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void addChildView(RemoteViews remoteViews0, int v, RemoteViews remoteViews1, int v1) {
        remoteViews0.addStableView(v, remoteViews1, v1);
    }
}

