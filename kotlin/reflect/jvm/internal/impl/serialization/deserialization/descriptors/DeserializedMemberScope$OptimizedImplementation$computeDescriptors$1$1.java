package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import java.io.ByteArrayInputStream;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.protobuf.G;
import kotlin.reflect.jvm.internal.impl.protobuf.d;
import kotlin.reflect.jvm.internal.impl.protobuf.k;

public final class DeserializedMemberScope.OptimizedImplementation.computeDescriptors.1.1 extends Lambda implements a {
    final ByteArrayInputStream $inputStream;
    final G $parser;

    public DeserializedMemberScope.OptimizedImplementation.computeDescriptors.1.1(G g0, ByteArrayInputStream byteArrayInputStream0, i i0) {
        this.$parser = g0;
        this.$inputStream = byteArrayInputStream0;
        i.this = i0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final E invoke() {
        k k0 = i.this.a.getComponents().getExtensionRegistryLite();
        return (E)((d)this.$parser).parseDelimitedFrom(this.$inputStream, k0);
    }
}

