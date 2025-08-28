package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import c8.b;
import c8.f;
import e8.h;
import java.io.InputStream;
import java.util.List;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.load.kotlin.L;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractDeserializedPackageFragmentProvider;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.c;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.m;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.n;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.r;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.v;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.z;
import kotlin.reflect.jvm.internal.impl.storage.E;
import s8.a;

public final class q extends AbstractDeserializedPackageFragmentProvider {
    public static final p Companion;

    static {
        q.Companion = new p(null);
    }

    public q(E e0, L l0, U u0, NotFoundClasses notFoundClasses0, b b0, f f0, kotlin.reflect.jvm.internal.impl.serialization.deserialization.p p0, kotlin.reflect.jvm.internal.impl.types.checker.p p1, a a0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(l0, "finder");
        A.checkNotNullParameter(u0, "moduleDescriptor");
        A.checkNotNullParameter(notFoundClasses0, "notFoundClasses");
        A.checkNotNullParameter(b0, "additionalClassPartsProvider");
        A.checkNotNullParameter(f0, "platformDependentDeclarationFilter");
        A.checkNotNullParameter(p0, "deserializationConfiguration");
        A.checkNotNullParameter(p1, "kotlinTypeChecker");
        A.checkNotNullParameter(a0, "samConversionResolver");
        super(e0, l0, u0);
        r r0 = new r(this);
        c c0 = new c(u0, notFoundClasses0, kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.INSTANCE);
        A.checkNotNullExpressionValue(u.DO_NOTHING, "DO_NOTHING");
        List list0 = h0.listOf(new c8.c[]{new b8.a(e0, u0), new JvmBuiltInClassDescriptorFactory(e0, u0, null, 4, null)});
        n n0 = new n(e0, u0, p0, r0, c0, this, z.INSTANCE, u.DO_NOTHING, g8.c.INSTANCE, v.INSTANCE, list0, notFoundClasses0, m.Companion.getDEFAULT(), b0, f0, kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.a.INSTANCE.getExtensionRegistry(), p1, a0, null, null, 0xC0000, null);
        A.checkNotNullParameter(n0, "<set-?>");
        this.d = n0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.AbstractDeserializedPackageFragmentProvider
    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c a(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        InputStream inputStream0 = ((h)this.b).findBuiltInsData(d0);
        return inputStream0 == null ? null : kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.c.Companion.create(d0, this.a, this.c, inputStream0, false);
    }
}

