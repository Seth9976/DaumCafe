package s0;

import android.app.Notification.Action.Builder;
import android.app.Notification.Builder;
import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Parcelable;

public abstract class s0 {
    public static Parcelable a(Icon icon0) {
        return icon0;
    }

    public static Notification.Action.Builder b(Icon icon0, CharSequence charSequence0, PendingIntent pendingIntent0) {
        return new Notification.Action.Builder(icon0, charSequence0, pendingIntent0);
    }

    public static void c(Notification.Builder notification$Builder0, Icon icon0) {
        notification$Builder0.setLargeIcon(icon0);
    }
}

