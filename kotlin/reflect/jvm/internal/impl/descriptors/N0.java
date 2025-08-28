package kotlin.reflect.jvm.internal.impl.descriptors;

public final class n0 implements o0 {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o0
    public q0 getContainingFile() {
        q0 q00 = q0.NO_SOURCE_FILE;
        if(q00 == null) {
            throw new IllegalStateException("@NotNull method kotlin/reflect/jvm/internal/impl/descriptors/SourceElement$1.getContainingFile must not return null");
        }
        return q00;
    }

    @Override
    public String toString() {
        return "NO_SOURCE";
    }
}

