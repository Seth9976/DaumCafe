package androidx.work;

import androidx.compose.animation.j0;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.A;

public final class f implements ThreadFactory {
    public final AtomicInteger b;
    public final boolean c;

    public f(boolean z) {
        super();
        this.c = z;
        this.b = new AtomicInteger(0);
    }

    @Override
    public Thread newThread(Runnable runnable0) {
        A.checkNotNullParameter(runnable0, "runnable");
        StringBuilder stringBuilder0 = j0.s((this.c ? "WM.task-" : "androidx.work-"));
        stringBuilder0.append(this.b.incrementAndGet());
        return new Thread(runnable0, stringBuilder0.toString());
    }
}

