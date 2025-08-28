package kotlin.reflect.jvm.internal.impl.protobuf;

public interface D extends Cloneable, F {
    E build();

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.F
    E getDefaultInstanceForType();

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.F
    boolean isInitialized();

    D mergeFrom(h arg1, k arg2);
}

