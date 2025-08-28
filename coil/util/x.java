package coil.util;

import android.content.Context;
import coil.disk.a;
import coil.disk.d;
import kotlin.io.u;

public final class x {
    public static final x INSTANCE;
    public static d a;

    static {
        x.INSTANCE = new x();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    public final d get(Context context0) {
        d d0;
        __monitor_enter(this);
        try {
            d0 = x.a;
            if(d0 == null) {
                d0 = new a().directory(u.resolve(q.getSafeCacheDir(context0), "image_cache")).build();
                x.a = d0;
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return d0;
    }
}

