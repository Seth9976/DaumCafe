package android.support.v4.app;

import J1.d;
import androidx.core.app.RemoteActionCompat;

public final class RemoteActionCompatParcelizer extends androidx.core.app.RemoteActionCompatParcelizer {
    public RemoteActionCompatParcelizer() {
        super();
    }

    @Override  // androidx.core.app.RemoteActionCompatParcelizer
    public static RemoteActionCompat read(d d0) {
        return androidx.core.app.RemoteActionCompatParcelizer.read(d0);
    }

    @Override  // androidx.core.app.RemoteActionCompatParcelizer
    public static void write(RemoteActionCompat remoteActionCompat0, d d0) {
        androidx.core.app.RemoteActionCompatParcelizer.write(remoteActionCompat0, d0);
    }
}

