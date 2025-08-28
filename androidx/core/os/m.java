package androidx.core.os;

import android.os.Build.VERSION;
import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;
import java.lang.reflect.InvocationTargetException;

public abstract class m {
    public static Handler createAsync(Looper looper0) {
        return k.createAsync(looper0);
    }

    public static Handler createAsync(Looper looper0, Handler.Callback handler$Callback0) {
        return k.createAsync(looper0, handler$Callback0);
    }

    public static boolean hasCallbacks(Handler handler0, Runnable runnable0) {
        if(Build.VERSION.SDK_INT >= 29) {
            return l.hasCallbacks(handler0, runnable0);
        }
        try {
            return ((Boolean)Handler.class.getMethod("hasCallbacks", Runnable.class).invoke(handler0, runnable0)).booleanValue();
        }
        catch(InvocationTargetException invocationTargetException0) {
            Throwable throwable0 = invocationTargetException0.getCause();
            if(throwable0 instanceof RuntimeException) {
                throw (RuntimeException)throwable0;
            }
            if(!(throwable0 instanceof Error)) {
                throw new RuntimeException(throwable0);
            }
            throw (Error)throwable0;
        }
        catch(IllegalAccessException | NoSuchMethodException | NullPointerException illegalAccessException0) {
            throw new UnsupportedOperationException("Failed to call Handler.hasCallbacks(), but there is no safe failure mode for this method. Raising exception.", illegalAccessException0);
        }
    }

    public static boolean postDelayed(Handler handler0, Runnable runnable0, Object object0, long v) {
        return k.postDelayed(handler0, runnable0, object0, v);
    }
}

