package kotlinx.coroutines.tasks;

import java.util.concurrent.Executor;

public final class a implements Executor {
    public static final a INSTANCE;

    static {
        a.INSTANCE = new a();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override
    public void execute(Runnable runnable0) {
        runnable0.run();
    }
}

