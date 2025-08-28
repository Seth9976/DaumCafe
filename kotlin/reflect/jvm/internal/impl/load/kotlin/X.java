package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.g;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.h;
import kotlin.reflect.jvm.internal.impl.utils.j;

public final class x implements h {
    public final L a;
    public final DeserializedDescriptorResolver b;

    public x(L l0, DeserializedDescriptorResolver deserializedDescriptorResolver0) {
        A.checkNotNullParameter(l0, "kotlinClassFinder");
        A.checkNotNullParameter(deserializedDescriptorResolver0, "deserializedDescriptorResolver");
        super();
        this.a = l0;
        this.b = deserializedDescriptorResolver0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.h
    public g findClassData(c c0) {
        A.checkNotNullParameter(c0, "classId");
        DeserializedDescriptorResolver deserializedDescriptorResolver0 = this.b;
        o8.h h0 = j.jvmMetadataVersionOrDefault(deserializedDescriptorResolver0.getComponents().getConfiguration());
        T t0 = M.findKotlinClass(this.a, c0, h0);
        if(t0 == null) {
            return null;
        }
        A.areEqual(((e8.g)t0).getClassId(), c0);
        return deserializedDescriptorResolver0.readClassData$descriptors_jvm(t0);
    }
}

