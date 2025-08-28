package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.A;

public final class r {
    public final t a;
    public final DeserializedDescriptorResolver b;

    public r(t t0, DeserializedDescriptorResolver deserializedDescriptorResolver0) {
        A.checkNotNullParameter(t0, "deserializationComponentsForJava");
        A.checkNotNullParameter(deserializedDescriptorResolver0, "deserializedDescriptorResolver");
        super();
        this.a = t0;
        this.b = deserializedDescriptorResolver0;
    }

    public final t getDeserializationComponentsForJava() {
        return this.a;
    }

    public final DeserializedDescriptorResolver getDeserializedDescriptorResolver() {
        return this.b;
    }
}

