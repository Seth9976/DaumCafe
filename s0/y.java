package s0;

import android.app.Notification.Action;
import android.app.Notification;
import android.app.RemoteInput;
import android.os.Bundle;

public abstract class Y {
    public static boolean a(RemoteInput remoteInput0) {
        return remoteInput0.getAllowFreeFormInput();
    }

    public static CharSequence[] b(RemoteInput remoteInput0) {
        return remoteInput0.getChoices();
    }

    public static Bundle c(Notification.Action notification$Action0) {
        return notification$Action0.getExtras();
    }

    public static Bundle d(RemoteInput remoteInput0) {
        return remoteInput0.getExtras();
    }

    public static String e(Notification notification0) {
        return notification0.getGroup();
    }

    public static CharSequence f(RemoteInput remoteInput0) {
        return remoteInput0.getLabel();
    }

    public static RemoteInput[] g(Notification.Action notification$Action0) {
        return notification$Action0.getRemoteInputs();
    }

    public static String h(RemoteInput remoteInput0) {
        return remoteInput0.getResultKey();
    }

    public static String i(Notification notification0) {
        return notification0.getSortKey();
    }
}

