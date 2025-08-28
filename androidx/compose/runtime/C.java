package androidx.compose.runtime;

import U7.a;
import U7.p;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.M;

public abstract class c {
    public static void AtomicReference$annotations() {
    }

    public static final long currentThreadId() {
        return Thread.currentThread().getId();
    }

    public static final String currentThreadName() {
        return Thread.currentThread().getName();
    }

    public static final void ensureMutable(Object object0) {
    }

    public static final int identityHashCode(Object object0) {
        return System.identityHashCode(object0);
    }

    public static final void invokeComposable(o o0, p p0) {
        A.checkNotNull(p0, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, kotlin.Unit>");
        ((p)M.beforeCheckcastToFunctionOfArity(p0, 2)).invoke(o0, 1);
    }

    public static final Object invokeComposableForResult(o o0, p p0) {
        A.checkNotNull(p0, "null cannot be cast to non-null type kotlin.Function2<androidx.compose.runtime.Composer, kotlin.Int, T of androidx.compose.runtime.ActualJvm_jvmKt.invokeComposableForResult>");
        return ((p)M.beforeCheckcastToFunctionOfArity(p0, 2)).invoke(o0, 1);
    }

    public static final Object synchronized(Object object0, a a0) {
        Object object1;
        __monitor_enter(object0);
        try {
            object1 = a0.invoke();
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        return object1;
    }
}

