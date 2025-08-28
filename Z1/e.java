package z1;

import kotlin.coroutines.k;
import kotlin.jvm.internal.A;
import kotlinx.coroutines.r1;

public abstract class e {
    public static void ThreadLocal$annotations() {
    }

    public static final k asContextElement(ThreadLocal threadLocal0, Object object0) {
        A.checkNotNullParameter(threadLocal0, "<this>");
        return r1.asContextElement(threadLocal0, object0);
    }

    public static final long currentThreadId() {
        return Thread.currentThread().getId();
    }
}

