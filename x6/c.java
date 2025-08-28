package x6;

import android.os.Looper;
import v7.H;

public abstract class c {
    public static boolean checkMainThread(H h0) {
        if(Looper.myLooper() != Looper.getMainLooper()) {
            h0.onSubscribe(io.reactivex.disposables.c.empty());
            h0.onError(new IllegalStateException("Expected to be called on the main thread but was " + Thread.currentThread().getName()));
            return false;
        }
        return true;
    }

    public static void checkNotNull(Object object0, String s) {
        if(object0 == null) {
            throw new NullPointerException(s);
        }
    }
}

