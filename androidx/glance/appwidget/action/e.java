package androidx.glance.appwidget.action;

import android.app.PendingIntent;
import android.content.Intent;
import android.widget.RemoteViews.RemoteResponse;
import android.widget.RemoteViews;

public final class e {
    public static final e INSTANCE;

    static {
        e.INSTANCE = new e();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final void setOnCheckedChangeResponse(RemoteViews remoteViews0, int v, PendingIntent pendingIntent0) {
        remoteViews0.setOnCheckedChangeResponse(v, RemoteViews.RemoteResponse.fromPendingIntent(pendingIntent0));
    }

    public final void setOnCheckedChangeResponse(RemoteViews remoteViews0, int v, Intent intent0) {
        remoteViews0.setOnCheckedChangeResponse(v, RemoteViews.RemoteResponse.fromFillInIntent(intent0));
    }

    public final void unsetOnCheckedChangeResponse(RemoteViews remoteViews0, int v) {
        remoteViews0.setOnCheckedChangeResponse(v, new RemoteViews.RemoteResponse());
    }

    public final void unsetOnClickResponse(RemoteViews remoteViews0, int v) {
        remoteViews0.setOnClickResponse(v, new RemoteViews.RemoteResponse());
    }
}

