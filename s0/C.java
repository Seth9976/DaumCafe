package s0;

import android.app.Activity;
import android.app.SharedElementCallback.OnSharedElementsReadyListener;

public abstract class c {
    public static void a(Object object0) {
        ((SharedElementCallback.OnSharedElementsReadyListener)object0).onSharedElementsReady();
    }

    public static void b(Activity activity0, String[] arr_s, int v) {
        activity0.requestPermissions(arr_s, v);
    }

    public static boolean c(Activity activity0, String s) {
        return activity0.shouldShowRequestPermissionRationale(s);
    }
}

