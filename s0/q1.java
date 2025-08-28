package s0;

import android.app.PendingIntent;
import android.app.RemoteAction;
import android.graphics.drawable.Icon;

public abstract class q1 {
    public static RemoteAction a(Icon icon0, CharSequence charSequence0, CharSequence charSequence1, PendingIntent pendingIntent0) {
        return new RemoteAction(icon0, charSequence0, charSequence1, pendingIntent0);
    }

    public static PendingIntent b(RemoteAction remoteAction0) {
        return remoteAction0.getActionIntent();
    }

    public static CharSequence c(RemoteAction remoteAction0) {
        return remoteAction0.getContentDescription();
    }

    public static Icon d(RemoteAction remoteAction0) {
        return remoteAction0.getIcon();
    }

    public static CharSequence e(RemoteAction remoteAction0) {
        return remoteAction0.getTitle();
    }

    public static boolean f(RemoteAction remoteAction0) {
        return remoteAction0.isEnabled();
    }

    public static void g(RemoteAction remoteAction0, boolean z) {
        remoteAction0.setEnabled(z);
    }
}

