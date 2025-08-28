package androidx.work;

import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import kotlin.jvm.internal.A;

public abstract class g {
    public static final Executor access$createDefaultExecutor(boolean z) {
        Executor executor0 = Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), new f(z));
        A.checkNotNullExpressionValue(executor0, "newFixedThreadPool(\n    …)),\n        factory\n    )");
        return executor0;
    }

    public static final int getDEFAULT_CONTENT_URI_TRIGGERS_WORKERS_LIMIT() [...] // Inlined contents
}

