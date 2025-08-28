package kotlin.reflect.jvm.internal.impl.utils;

public class WrappedValues.WrappedProcessCanceledException extends RuntimeException {
    public WrappedValues.WrappedProcessCanceledException(Throwable throwable0) {
        super("Rethrow stored exception", throwable0);
    }
}

