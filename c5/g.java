package C5;

import java.util.concurrent.Executor;

public final class g implements Executor {
    public static final g zza;

    static {
        g.zza = new g();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override
    public final void execute(Runnable runnable0) {
        runnable0.run();
    }
}

