package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.A;

public abstract class k {
    public static final boolean isProcessCanceledException(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "<this>");
        Class class0 = throwable0.getClass();
        do {
            if(A.areEqual(class0.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
                return true;
            }
            class0 = class0.getSuperclass();
        }
        while(class0 != null);
        return false;
    }

    public static final RuntimeException rethrow(Throwable throwable0) {
        A.checkNotNullParameter(throwable0, "e");
        throw throwable0;
    }
}

