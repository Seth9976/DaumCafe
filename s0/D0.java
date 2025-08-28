package s0;

import android.app.Notification.Action;
import android.app.Notification.BubbleMetadata;
import android.app.Notification;
import android.app.RemoteInput;
import android.content.LocusId;

public abstract class d0 {
    public static boolean a(Notification notification0) {
        return notification0.getAllowSystemGeneratedContextualActions();
    }

    public static Notification.BubbleMetadata b(Notification notification0) {
        return notification0.getBubbleMetadata();
    }

    public static int c(RemoteInput remoteInput0) {
        return remoteInput0.getEditChoicesBeforeSending();
    }

    public static LocusId d(Notification notification0) {
        return notification0.getLocusId();
    }

    public static boolean e(Notification.Action notification$Action0) {
        return notification$Action0.isContextual();
    }
}

