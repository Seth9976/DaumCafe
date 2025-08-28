package s0;

import android.app.Notification.Builder;
import android.app.Notification;
import android.content.Context;
import android.widget.RemoteViews;

public abstract class p0 {
    public static RemoteViews a(Notification.Builder notification$Builder0) {
        return notification$Builder0.createHeadsUpContentView();
    }

    public static RemoteViews b(Notification.Builder notification$Builder0) {
        return notification$Builder0.createContentView();
    }

    public static RemoteViews c(Notification.Builder notification$Builder0) {
        return notification$Builder0.createHeadsUpContentView();
    }

    public static Notification.Builder d(Context context0, Notification notification0) {
        return Notification.Builder.recoverBuilder(context0, notification0);
    }
}

