package e8;

import kotlin.L;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.load.kotlin.r;
import kotlin.reflect.jvm.internal.impl.load.kotlin.t;

public final class l {
    public l(s s0) {
        super();
    }

    public final m create(ClassLoader classLoader0) {
        A.checkNotNullParameter(classLoader0, "classLoader");
        h h0 = new h(classLoader0);
        ClassLoader classLoader1 = L.class.getClassLoader();
        A.checkNotNullExpressionValue(classLoader1, "Unit::class.java.classLoader");
        h h1 = new h(classLoader1);
        d d0 = new d(classLoader0);
        r r0 = t.Companion.createModuleData(h0, h1, d0, "runtime module for " + classLoader0, k.INSTANCE, o.INSTANCE);
        return new m(r0.getDeserializationComponentsForJava().getComponents(), new a(r0.getDeserializedDescriptorResolver(), h0), null);
    }
}

