package kotlin.reflect.jvm.internal.impl.load.kotlin;

import g8.c;
import h8.b;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.s0;
import kotlin.reflect.jvm.internal.impl.load.java.C;
import kotlin.reflect.jvm.internal.impl.load.java.components.e;
import kotlin.reflect.jvm.internal.impl.load.java.components.k;
import kotlin.reflect.jvm.internal.impl.load.java.d;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.f;
import kotlin.reflect.jvm.internal.impl.load.java.n;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.m;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.q;
import o8.h;
import w8.a;

public abstract class v {
    public static final t makeDeserializationComponentsForJava(U u0, E e0, NotFoundClasses notFoundClasses0, f f0, L l0, DeserializedDescriptorResolver deserializedDescriptorResolver0, u u1, h h0) {
        A.checkNotNullParameter(u0, "module");
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(notFoundClasses0, "notFoundClasses");
        A.checkNotNullParameter(f0, "lazyJavaPackageFragmentProvider");
        A.checkNotNullParameter(l0, "reflectKotlinClassFinder");
        A.checkNotNullParameter(deserializedDescriptorResolver0, "deserializedDescriptorResolver");
        A.checkNotNullParameter(u1, "errorReporter");
        A.checkNotNullParameter(h0, "jvmMetadataVersion");
        x x0 = new x(l0, deserializedDescriptorResolver0);
        o o0 = p.createBinaryClassAnnotationAndConstantLoader(u0, notFoundClasses0, e0, l0, h0);
        a a0 = new a(f0.listOf(q.INSTANCE));
        return new t(e0, u0, kotlin.reflect.jvm.internal.impl.serialization.deserialization.o.INSTANCE, x0, o0, f0, notFoundClasses0, u1, c.INSTANCE, m.Companion.getDEFAULT(), kotlin.reflect.jvm.internal.impl.types.checker.p.Companion.getDefault(), a0);
    }

    public static final f makeLazyJavaPackageFragmentProvider(n n0, U u0, E e0, NotFoundClasses notFoundClasses0, L l0, DeserializedDescriptorResolver deserializedDescriptorResolver0, u u1, b b0, kotlin.reflect.jvm.internal.impl.load.java.lazy.h h0, b0 b00) {
        A.checkNotNullParameter(n0, "javaClassFinder");
        A.checkNotNullParameter(u0, "module");
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(notFoundClasses0, "notFoundClasses");
        A.checkNotNullParameter(l0, "reflectKotlinClassFinder");
        A.checkNotNullParameter(deserializedDescriptorResolver0, "deserializedDescriptorResolver");
        A.checkNotNullParameter(u1, "errorReporter");
        A.checkNotNullParameter(b0, "javaSourceElementFactory");
        A.checkNotNullParameter(h0, "singleModuleClassResolver");
        A.checkNotNullParameter(b00, "packagePartProvider");
        A.checkNotNullExpressionValue(k.DO_NOTHING, "DO_NOTHING");
        A.checkNotNullExpressionValue(kotlin.reflect.jvm.internal.impl.load.java.components.h.EMPTY, "EMPTY");
        s8.b b1 = new s8.b(e0, h0.emptyList());
        ReflectionTypes reflectionTypes0 = new ReflectionTypes(u0, notFoundClasses0);
        d d0 = new d(C.Companion.getDEFAULT());
        SignatureEnhancement signatureEnhancement0 = new SignatureEnhancement(new kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.f(kotlin.reflect.jvm.internal.impl.load.java.lazy.c.INSTANCE));
        kotlin.reflect.jvm.internal.impl.load.kotlin.u u2 = new kotlin.reflect.jvm.internal.impl.load.kotlin.u();  // 初始化器: Ljava/lang/Object;-><init>()V
        return new f(new kotlin.reflect.jvm.internal.impl.load.java.lazy.a(e0, n0, l0, deserializedDescriptorResolver0, k.DO_NOTHING, u1, kotlin.reflect.jvm.internal.impl.load.java.components.h.EMPTY, e.INSTANCE, b1, b0, h0, b00, s0.INSTANCE, c.INSTANCE, u0, reflectionTypes0, d0, signatureEnhancement0, kotlin.reflect.jvm.internal.impl.load.java.o.INSTANCE, kotlin.reflect.jvm.internal.impl.load.java.lazy.c.INSTANCE, kotlin.reflect.jvm.internal.impl.types.checker.p.Companion.getDefault(), C.Companion.getDEFAULT(), u2, null, 0x800000, null));
    }

    public static f makeLazyJavaPackageFragmentProvider$default(n n0, U u0, E e0, NotFoundClasses notFoundClasses0, L l0, DeserializedDescriptorResolver deserializedDescriptorResolver0, u u1, b b0, kotlin.reflect.jvm.internal.impl.load.java.lazy.h h0, b0 b00, int v, Object object0) {
        return (v & 0x200) == 0 ? v.makeLazyJavaPackageFragmentProvider(n0, u0, e0, notFoundClasses0, l0, deserializedDescriptorResolver0, u1, b0, h0, b00) : v.makeLazyJavaPackageFragmentProvider(n0, u0, e0, notFoundClasses0, l0, deserializedDescriptorResolver0, u1, b0, h0, a0.INSTANCE);
    }
}

