package kotlin.reflect.jvm.internal.impl.protobuf;

public interface m extends Comparable {
    WireFormat.JavaType getLiteJavaType();

    WireFormat.FieldType getLiteType();

    int getNumber();

    D internalMergeFrom(D arg1, E arg2);

    boolean isPacked();

    boolean isRepeated();
}

