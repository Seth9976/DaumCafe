package kotlin.reflect.jvm.internal.impl.storage;

import U7.a;

public final class g extends q {
    public final Object e;

    public g(v v0, a a0, Object object0) {
        this.e = object0;
        super(v0, a0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.storage.o
    public final u c(boolean z) {
        u u0 = u.value(this.e);
        if(u0 == null) {
            throw new IllegalStateException("@NotNull method kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4.recursionDetected must not return null");
        }
        return u0;
    }
}

