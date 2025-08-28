package m7;

import android.os.Looper;

public abstract class b {
    public static Thread a;

    public static void ensureMainThread() {
        if(!b.isMainThread()) {
            throw new IllegalStateException("Must be called on the Main thread.");
        }
    }

    public static boolean isMainThread() {
        if(b.a == null) {
            b.a = Looper.getMainLooper().getThread();
        }
        return Thread.currentThread() == b.a;
    }
}

