package s0;

import android.app.RemoteAction;

public abstract class r1 {
    public static void a(RemoteAction remoteAction0, boolean z) {
        remoteAction0.setShouldShowIcon(z);
    }

    public static boolean b(RemoteAction remoteAction0) {
        return remoteAction0.shouldShowIcon();
    }
}

