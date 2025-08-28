package s0;

import android.app.Notification.Builder;

public abstract class r0 {
    public static Notification.Builder a(Notification.Builder notification$Builder0, String s) {
        return notification$Builder0.addPerson(s);
    }

    public static Notification.Builder b(Notification.Builder notification$Builder0, String s) {
        return notification$Builder0.setCategory(s);
    }
}

