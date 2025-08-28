package androidx.core.os;

import android.os.Handler.Callback;
import android.os.Handler;
import android.os.Looper;

public abstract class k {
    public static Handler createAsync(Looper looper0) {
        return Handler.createAsync(looper0);
    }

    public static Handler createAsync(Looper looper0, Handler.Callback handler$Callback0) {
        return Handler.createAsync(looper0, handler$Callback0);
    }

    public static boolean postDelayed(Handler handler0, Runnable runnable0, Object object0, long v) {
        return handler0.postDelayed(runnable0, object0, v);
    }
}

