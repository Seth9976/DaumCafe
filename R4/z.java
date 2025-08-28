package r4;

import java.util.concurrent.Executor;

public final class z implements Executor {
    public static final z zza;

    static {
        z.zza = new z();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override
    public final void execute(Runnable runnable0) {
        runnable0.run();
    }
}

