package kotlin.reflect.jvm.internal.impl.load.kotlin;

import c8.e;
import g8.d;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.f;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.m;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.n;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.p;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.z;
import kotlin.reflect.jvm.internal.impl.storage.E;
import s8.b;
import w8.a;

public final class t {
    public static final s Companion;
    public final n a;

    static {
        t.Companion = new s(null);
    }

    public t(E e0, U u0, p p0, x x0, o o0, f f0, NotFoundClasses notFoundClasses0, u u1, d d0, m m0, kotlin.reflect.jvm.internal.impl.types.checker.p p1, a a0) {
        A.checkNotNullParameter(e0, "storageManager");
        JvmBuiltInsCustomizer jvmBuiltInsCustomizer1;
        JvmBuiltInsCustomizer jvmBuiltInsCustomizer0;
        A.checkNotNullParameter(u0, "moduleDescriptor");
        A.checkNotNullParameter(p0, "configuration");
        A.checkNotNullParameter(x0, "classDataFinder");
        A.checkNotNullParameter(o0, "annotationAndConstantLoader");
        A.checkNotNullParameter(f0, "packageFragmentProvider");
        A.checkNotNullParameter(notFoundClasses0, "notFoundClasses");
        A.checkNotNullParameter(u1, "errorReporter");
        A.checkNotNullParameter(d0, "lookupTracker");
        A.checkNotNullParameter(m0, "contractDeserializer");
        A.checkNotNullParameter(p1, "kotlinTypeChecker");
        A.checkNotNullParameter(a0, "typeAttributeTranslators");
        super();
        kotlin.reflect.jvm.internal.impl.builtins.n n0 = u0.getBuiltIns();
        JvmBuiltIns jvmBuiltIns0 = n0 instanceof JvmBuiltIns ? ((JvmBuiltIns)n0) : null;
        z z0 = z.INSTANCE;
        y y0 = y.INSTANCE;
        List list0 = h0.emptyList();
        if(jvmBuiltIns0 == null) {
            jvmBuiltInsCustomizer0 = c8.a.INSTANCE;
        }
        else {
            jvmBuiltInsCustomizer0 = jvmBuiltIns0.getCustomizer();
            if(jvmBuiltInsCustomizer0 == null) {
                jvmBuiltInsCustomizer0 = c8.a.INSTANCE;
            }
        }
        if(jvmBuiltIns0 == null) {
            jvmBuiltInsCustomizer1 = e.INSTANCE;
        }
        else {
            jvmBuiltInsCustomizer1 = jvmBuiltIns0.getCustomizer();
            if(jvmBuiltInsCustomizer1 == null) {
                jvmBuiltInsCustomizer1 = e.INSTANCE;
            }
        }
        this.a = new n(e0, u0, p0, x0, o0, f0, z0, u1, d0, y0, list0, notFoundClasses0, m0, jvmBuiltInsCustomizer0, jvmBuiltInsCustomizer1, o8.n.INSTANCE.getEXTENSION_REGISTRY(), p1, new b(e0, h0.emptyList()), null, a0.getTranslators(), 0x40000, null);
    }

    public final n getComponents() {
        return this.a;
    }
}

