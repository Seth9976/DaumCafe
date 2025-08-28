package j4;

import android.os.Handler.Callback;
import android.os.Looper;

public interface d {
    public static final d DEFAULT;

    static {
        d.DEFAULT = new N();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    u createHandler(Looper arg1, Handler.Callback arg2);

    long currentTimeMillis();

    long elapsedRealtime();

    void sleep(long arg1);

    long uptimeMillis();
}

