package s0;

import android.app.Notification;

public abstract class b0 {
    public static int a(Notification notification0) {
        return notification0.getBadgeIconType();
    }

    public static String b(Notification notification0) {
        return notification0.getChannelId();
    }

    public static int c(Notification notification0) {
        return notification0.getGroupAlertBehavior();
    }

    public static CharSequence d(Notification notification0) {
        return notification0.getSettingsText();
    }

    public static String e(Notification notification0) {
        return notification0.getShortcutId();
    }

    public static long f(Notification notification0) {
        return notification0.getTimeoutAfter();
    }
}

