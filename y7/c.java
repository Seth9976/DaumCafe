package y7;

import android.annotation.SuppressLint;
import android.os.Handler;
import android.os.Looper;
import v7.M;
import x7.a;

public abstract class c {
    public static final M a;

    static {
        c.a = a.initMainThreadScheduler(new y7.a());  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public static M from(Looper looper0) {
        return c.from(looper0, false);
    }

    @SuppressLint({"NewApi"})
    public static M from(Looper looper0, boolean z) {
        if(looper0 == null) {
            throw new NullPointerException("looper == null");
        }
        return new f(new Handler(looper0), z);
    }

    public static M mainThread() {
        return a.onMainThreadScheduler(c.a);
    }
}

