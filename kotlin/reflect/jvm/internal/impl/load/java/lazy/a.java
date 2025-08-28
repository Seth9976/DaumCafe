package kotlin.reflect.jvm.internal.impl.load.java.lazy;

import g8.d;
import h8.b;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.t0;
import kotlin.reflect.jvm.internal.impl.load.java.C;
import kotlin.reflect.jvm.internal.impl.load.java.components.f;
import kotlin.reflect.jvm.internal.impl.load.java.components.h;
import kotlin.reflect.jvm.internal.impl.load.java.components.k;
import kotlin.reflect.jvm.internal.impl.load.java.n;
import kotlin.reflect.jvm.internal.impl.load.java.p;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.SignatureEnhancement;
import kotlin.reflect.jvm.internal.impl.load.java.x;
import kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver;
import kotlin.reflect.jvm.internal.impl.load.kotlin.L;
import kotlin.reflect.jvm.internal.impl.load.kotlin.b0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import kotlin.reflect.jvm.internal.impl.storage.E;

public final class a {
    public final E a;
    public final n b;
    public final L c;
    public final DeserializedDescriptorResolver d;
    public final k e;
    public final u f;
    public final h g;
    public final f h;
    public final s8.a i;
    public final b j;
    public final kotlin.reflect.jvm.internal.impl.load.java.lazy.h k;
    public final b0 l;
    public final t0 m;
    public final d n;
    public final U o;
    public final ReflectionTypes p;
    public final kotlin.reflect.jvm.internal.impl.load.java.d q;
    public final SignatureEnhancement r;
    public final p s;
    public final kotlin.reflect.jvm.internal.impl.load.java.lazy.d t;
    public final kotlin.reflect.jvm.internal.impl.types.checker.p u;
    public final C v;
    public final x w;
    public final r8.f x;

    public a(E e0, n n0, L l0, DeserializedDescriptorResolver deserializedDescriptorResolver0, k k0, u u0, h h0, f f0, s8.a a0, b b0, kotlin.reflect.jvm.internal.impl.load.java.lazy.h h1, b0 b00, t0 t00, d d0, U u1, ReflectionTypes reflectionTypes0, kotlin.reflect.jvm.internal.impl.load.java.d d1, SignatureEnhancement signatureEnhancement0, p p0, kotlin.reflect.jvm.internal.impl.load.java.lazy.d d2, kotlin.reflect.jvm.internal.impl.types.checker.p p1, C c0, x x0, r8.f f1) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(n0, "finder");
        A.checkNotNullParameter(l0, "kotlinClassFinder");
        A.checkNotNullParameter(deserializedDescriptorResolver0, "deserializedDescriptorResolver");
        A.checkNotNullParameter(k0, "signaturePropagator");
        A.checkNotNullParameter(u0, "errorReporter");
        A.checkNotNullParameter(h0, "javaResolverCache");
        A.checkNotNullParameter(f0, "javaPropertyInitializerEvaluator");
        A.checkNotNullParameter(a0, "samConversionResolver");
        A.checkNotNullParameter(b0, "sourceElementFactory");
        A.checkNotNullParameter(h1, "moduleClassResolver");
        A.checkNotNullParameter(b00, "packagePartProvider");
        A.checkNotNullParameter(t00, "supertypeLoopChecker");
        A.checkNotNullParameter(d0, "lookupTracker");
        A.checkNotNullParameter(u1, "module");
        A.checkNotNullParameter(reflectionTypes0, "reflectionTypes");
        A.checkNotNullParameter(d1, "annotationTypeQualifierResolver");
        A.checkNotNullParameter(signatureEnhancement0, "signatureEnhancement");
        A.checkNotNullParameter(p0, "javaClassesTracker");
        A.checkNotNullParameter(d2, "settings");
        A.checkNotNullParameter(p1, "kotlinTypeChecker");
        A.checkNotNullParameter(c0, "javaTypeEnhancementState");
        A.checkNotNullParameter(x0, "javaModuleResolver");
        A.checkNotNullParameter(f1, "syntheticPartsProvider");
        super();
        this.a = e0;
        this.b = n0;
        this.c = l0;
        this.d = deserializedDescriptorResolver0;
        this.e = k0;
        this.f = u0;
        this.g = h0;
        this.h = f0;
        this.i = a0;
        this.j = b0;
        this.k = h1;
        this.l = b00;
        this.m = t00;
        this.n = d0;
        this.o = u1;
        this.p = reflectionTypes0;
        this.q = d1;
        this.r = signatureEnhancement0;
        this.s = p0;
        this.t = d2;
        this.u = p1;
        this.v = c0;
        this.w = x0;
        this.x = f1;
    }

    public a(E e0, n n0, L l0, DeserializedDescriptorResolver deserializedDescriptorResolver0, k k0, u u0, h h0, f f0, s8.a a0, b b0, kotlin.reflect.jvm.internal.impl.load.java.lazy.h h1, b0 b00, t0 t00, d d0, U u1, ReflectionTypes reflectionTypes0, kotlin.reflect.jvm.internal.impl.load.java.d d1, SignatureEnhancement signatureEnhancement0, p p0, kotlin.reflect.jvm.internal.impl.load.java.lazy.d d2, kotlin.reflect.jvm.internal.impl.types.checker.p p1, C c0, x x0, r8.f f1, int v, s s0) {
        r8.f f2 = (v & 0x800000) == 0 ? f1 : r8.f.Companion.getEMPTY();
        this(e0, n0, l0, deserializedDescriptorResolver0, k0, u0, h0, f0, a0, b0, h1, b00, t00, d0, u1, reflectionTypes0, d1, signatureEnhancement0, p0, d2, p1, c0, x0, f2);
    }

    public final kotlin.reflect.jvm.internal.impl.load.java.d getAnnotationTypeQualifierResolver() {
        return this.q;
    }

    public final DeserializedDescriptorResolver getDeserializedDescriptorResolver() {
        return this.d;
    }

    public final u getErrorReporter() {
        return this.f;
    }

    public final n getFinder() {
        return this.b;
    }

    public final p getJavaClassesTracker() {
        return this.s;
    }

    public final x getJavaModuleResolver() {
        return this.w;
    }

    public final f getJavaPropertyInitializerEvaluator() {
        return this.h;
    }

    public final h getJavaResolverCache() {
        return this.g;
    }

    public final C getJavaTypeEnhancementState() {
        return this.v;
    }

    public final L getKotlinClassFinder() {
        return this.c;
    }

    public final kotlin.reflect.jvm.internal.impl.types.checker.p getKotlinTypeChecker() {
        return this.u;
    }

    public final d getLookupTracker() {
        return this.n;
    }

    public final U getModule() {
        return this.o;
    }

    public final kotlin.reflect.jvm.internal.impl.load.java.lazy.h getModuleClassResolver() {
        return this.k;
    }

    public final b0 getPackagePartProvider() {
        return this.l;
    }

    public final ReflectionTypes getReflectionTypes() {
        return this.p;
    }

    public final kotlin.reflect.jvm.internal.impl.load.java.lazy.d getSettings() {
        return this.t;
    }

    public final SignatureEnhancement getSignatureEnhancement() {
        return this.r;
    }

    public final k getSignaturePropagator() {
        return this.e;
    }

    public final b getSourceElementFactory() {
        return this.j;
    }

    public final E getStorageManager() {
        return this.a;
    }

    public final t0 getSupertypeLoopChecker() {
        return this.m;
    }

    public final r8.f getSyntheticPartsProvider() {
        return this.x;
    }

    public final a replace(h h0) {
        A.checkNotNullParameter(h0, "javaResolverCache");
        return new a(this.a, this.b, this.c, this.d, this.e, this.f, h0, this.h, this.i, this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q, this.r, this.s, this.t, this.u, this.v, this.w, null, 0x800000, null);
    }
}

