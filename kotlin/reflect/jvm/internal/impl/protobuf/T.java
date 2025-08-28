package kotlin.reflect.jvm.internal.impl.protobuf;

public final class t implements m {
    public final w b;
    public final int c;
    public final WireFormat.FieldType d;
    public final boolean e;
    public final boolean f;

    public t(w w0, int v, WireFormat.FieldType wireFormat$FieldType0, boolean z, boolean z1) {
        super();
        this.b = w0;
        this.c = v;
        this.d = wireFormat$FieldType0;
        this.e = z;
        this.f = z1;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((t)object0));
    }

    public int compareTo(t t0) {
        return this.c - t0.c;
    }

    public w getEnumType() {
        return this.b;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.m
    public WireFormat.JavaType getLiteJavaType() {
        return this.d.getJavaType();
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.m
    public WireFormat.FieldType getLiteType() {
        return this.d;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.m
    public int getNumber() {
        return this.c;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.m
    public D internalMergeFrom(D d0, E e0) {
        return ((p)d0).mergeFrom(((GeneratedMessageLite)e0));
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.m
    public boolean isPacked() {
        return this.f;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.protobuf.m
    public boolean isRepeated() {
        return this.e;
    }
}

