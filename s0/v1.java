package s0;

import android.app.RemoteInput.Builder;
import android.app.RemoteInput;

public abstract class v1 {
    public static int a(Object object0) {
        return ((RemoteInput)object0).getEditChoicesBeforeSending();
    }

    public static RemoteInput.Builder b(RemoteInput.Builder remoteInput$Builder0, int v) {
        return remoteInput$Builder0.setEditChoicesBeforeSending(v);
    }
}

