package h;

import android.app.Notification;
import android.os.IInterface;

public interface c extends IInterface {
    public static final String DESCRIPTOR;

    static {
        c.DESCRIPTOR = "android.support.v4.app.INotificationSideChannel";
    }

    void cancel(String arg1, int arg2, String arg3);

    void cancelAll(String arg1);

    void notify(String arg1, int arg2, String arg3, Notification arg4);
}

