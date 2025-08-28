package kotlin.reflect.jvm.internal.impl.serialization.deserialization;

import c8.b;
import c8.f;
import c8.i;
import g8.d;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.a0;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.protobuf.k;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.q;
import m8.g;
import m8.l;

public final class n {
    public final E a;
    public final U b;
    public final p c;
    public final h d;
    public final a e;
    public final a0 f;
    public final A g;
    public final u h;
    public final d i;
    public final w j;
    public final Iterable k;
    public final NotFoundClasses l;
    public final m m;
    public final b n;
    public final f o;
    public final k p;
    public final kotlin.reflect.jvm.internal.impl.types.checker.p q;
    public final i r;
    public final List s;
    public final ClassDeserializer t;

    public n(E e0, U u0, p p0, h h0, a a0, a0 a00, A a1, u u1, d d0, w w0, Iterable iterable0, NotFoundClasses notFoundClasses0, m m0, b b0, f f0, k k0, kotlin.reflect.jvm.internal.impl.types.checker.p p1, s8.a a2, i i0, List list0) {
        kotlin.jvm.internal.A.checkNotNullParameter(e0, "storageManager");
        kotlin.jvm.internal.A.checkNotNullParameter(u0, "moduleDescriptor");
        kotlin.jvm.internal.A.checkNotNullParameter(p0, "configuration");
        kotlin.jvm.internal.A.checkNotNullParameter(h0, "classDataFinder");
        kotlin.jvm.internal.A.checkNotNullParameter(a0, "annotationAndConstantLoader");
        kotlin.jvm.internal.A.checkNotNullParameter(a00, "packageFragmentProvider");
        kotlin.jvm.internal.A.checkNotNullParameter(a1, "localClassifierTypeSettings");
        kotlin.jvm.internal.A.checkNotNullParameter(u1, "errorReporter");
        kotlin.jvm.internal.A.checkNotNullParameter(d0, "lookupTracker");
        kotlin.jvm.internal.A.checkNotNullParameter(w0, "flexibleTypeDeserializer");
        kotlin.jvm.internal.A.checkNotNullParameter(iterable0, "fictitiousClassDescriptorFactories");
        kotlin.jvm.internal.A.checkNotNullParameter(notFoundClasses0, "notFoundClasses");
        kotlin.jvm.internal.A.checkNotNullParameter(m0, "contractDeserializer");
        kotlin.jvm.internal.A.checkNotNullParameter(b0, "additionalClassPartsProvider");
        kotlin.jvm.internal.A.checkNotNullParameter(f0, "platformDependentDeclarationFilter");
        kotlin.jvm.internal.A.checkNotNullParameter(k0, "extensionRegistryLite");
        kotlin.jvm.internal.A.checkNotNullParameter(p1, "kotlinTypeChecker");
        kotlin.jvm.internal.A.checkNotNullParameter(a2, "samConversionResolver");
        kotlin.jvm.internal.A.checkNotNullParameter(i0, "platformDependentTypeTransformer");
        kotlin.jvm.internal.A.checkNotNullParameter(list0, "typeAttributeTranslators");
        super();
        this.a = e0;
        this.b = u0;
        this.c = p0;
        this.d = h0;
        this.e = a0;
        this.f = a00;
        this.g = a1;
        this.h = u1;
        this.i = d0;
        this.j = w0;
        this.k = iterable0;
        this.l = notFoundClasses0;
        this.m = m0;
        this.n = b0;
        this.o = f0;
        this.p = k0;
        this.q = p1;
        this.r = i0;
        this.s = list0;
        this.t = new ClassDeserializer(this);
    }

    public n(E e0, U u0, p p0, h h0, a a0, a0 a00, A a1, u u1, d d0, w w0, Iterable iterable0, NotFoundClasses notFoundClasses0, m m0, b b0, f f0, k k0, kotlin.reflect.jvm.internal.impl.types.checker.p p1, s8.a a2, i i0, List list0, int v, s s0) {
        b b1 = (v & 0x2000) == 0 ? b0 : c8.a.INSTANCE;
        f f1 = (v & 0x4000) == 0 ? f0 : c8.d.INSTANCE;
        kotlin.reflect.jvm.internal.impl.types.checker.p p2 = (0x10000 & v) == 0 ? p1 : kotlin.reflect.jvm.internal.impl.types.checker.p.Companion.getDefault();
        i i1 = (0x40000 & v) == 0 ? i0 : c8.h.INSTANCE;
        this(e0, u0, p0, h0, a0, a00, a1, u1, d0, w0, iterable0, notFoundClasses0, m0, b1, f1, k0, p2, a2, i1, ((v & 0x80000) == 0 ? list0 : f0.listOf(q.INSTANCE)));
    }

    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.q createContext(Z z0, g g0, l l0, m8.n n0, m8.b b0, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.f f0) {
        kotlin.jvm.internal.A.checkNotNullParameter(z0, "descriptor");
        kotlin.jvm.internal.A.checkNotNullParameter(g0, "nameResolver");
        kotlin.jvm.internal.A.checkNotNullParameter(l0, "typeTable");
        kotlin.jvm.internal.A.checkNotNullParameter(n0, "versionRequirementTable");
        kotlin.jvm.internal.A.checkNotNullParameter(b0, "metadataVersion");
        return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.q(this, g0, z0, l0, n0, b0, f0, null, h0.emptyList());
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.f deserializeClass(c c0) {
        kotlin.jvm.internal.A.checkNotNullParameter(c0, "classId");
        return ClassDeserializer.deserializeClass$default(this.t, c0, null, 2, null);
    }

    public final b getAdditionalClassPartsProvider() {
        return this.n;
    }

    public final a getAnnotationAndConstantLoader() {
        return this.e;
    }

    public final h getClassDataFinder() {
        return this.d;
    }

    public final ClassDeserializer getClassDeserializer() {
        return this.t;
    }

    public final p getConfiguration() {
        return this.c;
    }

    public final m getContractDeserializer() {
        return this.m;
    }

    public final u getErrorReporter() {
        return this.h;
    }

    public final k getExtensionRegistryLite() {
        return this.p;
    }

    public final Iterable getFictitiousClassDescriptorFactories() {
        return this.k;
    }

    public final w getFlexibleTypeDeserializer() {
        return this.j;
    }

    public final kotlin.reflect.jvm.internal.impl.types.checker.p getKotlinTypeChecker() {
        return this.q;
    }

    public final A getLocalClassifierTypeSettings() {
        return this.g;
    }

    public final d getLookupTracker() {
        return this.i;
    }

    public final U getModuleDescriptor() {
        return this.b;
    }

    public final NotFoundClasses getNotFoundClasses() {
        return this.l;
    }

    public final a0 getPackageFragmentProvider() {
        return this.f;
    }

    public final f getPlatformDependentDeclarationFilter() {
        return this.o;
    }

    public final i getPlatformDependentTypeTransformer() {
        return this.r;
    }

    public final E getStorageManager() {
        return this.a;
    }

    public final List getTypeAttributeTranslators() {
        return this.s;
    }
}

