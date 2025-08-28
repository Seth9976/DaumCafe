package kotlin.reflect.jvm.internal.impl.storage;

public final class f extends v {
    @Override  // kotlin.reflect.jvm.internal.impl.storage.v
    public final u b(Object object0, String s) {
        u u0 = u.fallThrough();
        if(u0 == null) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1", "recursionDetectedDefault"));
        }
        return u0;
    }
}

