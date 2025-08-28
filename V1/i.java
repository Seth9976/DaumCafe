package V1;

import android.app.ForegroundServiceStartNotAllowedException;
import android.app.Notification;
import android.app.Service;
import androidx.work.impl.foreground.SystemForegroundService;
import androidx.work.z;

public abstract class i {
    public static void a(Service service0, int v, Notification notification0, int v1) {
        try {
            service0.startForeground(v, notification0, v1);
        }
        catch(ForegroundServiceStartNotAllowedException foregroundServiceStartNotAllowedException0) {
            z.get().warning(SystemForegroundService.g, "Unable to start foreground service", foregroundServiceStartNotAllowedException0);
        }
    }
}

