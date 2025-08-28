package androidx.glance.appwidget;

import android.widget.RemoteViews;

public final class c0 {
    public static final c0 INSTANCE;

    static {
        c0.INSTANCE = new c0();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final RemoteViews remoteViews(String s, int v, int v1) {
        return new RemoteViews(s, v, v1);
    }
}

