package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.o;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.p;
import m8.b;
import o8.h;

public abstract class j {
    public static final h jvmMetadataVersionOrDefault(p p0) {
        A.checkNotNullParameter(p0, "<this>");
        b b0 = ((o)p0).getBinaryVersion();
        h h0 = b0 instanceof h ? ((h)b0) : null;
        return h0 == null ? h.INSTANCE : h0;
    }
}

