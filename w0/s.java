package w0;

import android.content.res.Resources.Theme;
import android.os.Build.VERSION;
import android.util.Log;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public abstract class s {
    public static void rebase(Resources.Theme resources$Theme0) {
        if(Build.VERSION.SDK_INT >= 29) {
            r.a(resources$Theme0);
            return;
        }
        Object object0 = b.e;
        __monitor_enter(object0);
        try {
            if(!b.g) {
                try {
                    Method method0 = Resources.Theme.class.getDeclaredMethod("rebase", null);
                    b.f = method0;
                    method0.setAccessible(true);
                }
                catch(NoSuchMethodException noSuchMethodException0) {
                    Log.i("ResourcesCompat", "Failed to retrieve rebase() method", noSuchMethodException0);
                }
                b.g = true;
            }
            Method method1 = b.f;
            if(method1 != null) {
                try {
                    method1.invoke(resources$Theme0, null);
                }
                catch(IllegalAccessException | InvocationTargetException illegalAccessException0) {
                    Log.i("ResourcesCompat", "Failed to invoke rebase() method via reflection", illegalAccessException0);
                    b.f = null;
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        try {
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
    }
}

