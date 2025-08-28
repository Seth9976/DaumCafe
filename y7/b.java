package y7;

import android.os.Handler;
import android.os.Looper;

public abstract class b {
    public static final f a;

    static {
        b.a = new f(new Handler(Looper.getMainLooper()), false);
    }
}

