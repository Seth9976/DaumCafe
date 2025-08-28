package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.reflect.jvm.internal.impl.utils.k;

public final class l implements m {
    @Override  // kotlin.reflect.jvm.internal.impl.storage.m
    public RuntimeException handleException(Throwable throwable0) {
        if(throwable0 != null) {
            throw k.rethrow(throwable0);
        }
        throw new IllegalArgumentException("Argument for @NotNull parameter \'throwable\' of kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1.handleException must not be null");
    }
}

