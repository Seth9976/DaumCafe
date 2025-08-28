package kotlin.reflect.jvm.internal.impl.load.kotlin;

import U7.a;
import e8.g;
import j8.b;
import java.util.Collection;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.S0;
import kotlin.collections.T0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader.Kind;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Class;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf.Package;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedContainerAbiStability;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.n;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.o;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.x;
import kotlin.reflect.jvm.internal.impl.utils.j;
import o8.h;
import o8.i;

public final class DeserializedDescriptorResolver {
    public static final w Companion;
    public static final Set a;
    public static final Set b;
    public static final h c;
    public n components;
    public static final h d;
    public static final h e;

    static {
        DeserializedDescriptorResolver.Companion = new w(null);
        DeserializedDescriptorResolver.a = S0.setOf(KotlinClassHeader.Kind.CLASS);
        DeserializedDescriptorResolver.b = T0.setOf(new KotlinClassHeader.Kind[]{KotlinClassHeader.Kind.FILE_FACADE, KotlinClassHeader.Kind.MULTIFILE_CLASS_PART});
        DeserializedDescriptorResolver.c = new h(new int[]{1, 1, 2});
        DeserializedDescriptorResolver.d = new h(new int[]{1, 1, 11});
        DeserializedDescriptorResolver.e = new h(new int[]{1, 1, 13});
    }

    public DeserializedDescriptorResolver() {
        super();
    }

    public final DeserializedContainerAbiStability a(T t0) {
        if(((o)this.getComponents().getConfiguration()).getAllowUnstableDependencies()) {
            return DeserializedContainerAbiStability.STABLE;
        }
        if(((g)t0).getClassHeader().isUnstableFirBinary()) {
            return DeserializedContainerAbiStability.FIR_UNSTABLE;
        }
        return ((g)t0).getClassHeader().isUnstableJvmIrBinary() ? DeserializedContainerAbiStability.IR_UNSTABLE : DeserializedContainerAbiStability.STABLE;
    }

    public final x b(T t0) {
        if(!((o)this.getComponents().getConfiguration()).getSkipMetadataVersionCheck() && !((g)t0).getClassHeader().getMetadataVersion().isCompatible(j.jvmMetadataVersionOrDefault(this.getComponents().getConfiguration()))) {
            h h0 = j.jvmMetadataVersionOrDefault(this.getComponents().getConfiguration());
            h h1 = j.jvmMetadataVersionOrDefault(this.getComponents().getConfiguration()).lastSupportedVersionWithThisLanguageVersion(((g)t0).getClassHeader().getMetadataVersion().isStrictSemantics());
            String s = ((g)t0).getLocation();
            c c0 = ((g)t0).getClassId();
            return new x(((g)t0).getClassHeader().getMetadataVersion(), h.INSTANCE, h0, h1, s, c0);
        }
        return null;
    }

    // 去混淆评级： 中等(60)
    public final boolean c(T t0) {
        return ((o)this.getComponents().getConfiguration()).getReportErrorsOnPreReleaseDependencies() && (((g)t0).getClassHeader().isPreRelease() || A.areEqual(((g)t0).getClassHeader().getMetadataVersion(), DeserializedDescriptorResolver.c)) || !((o)this.getComponents().getConfiguration()).getSkipPrereleaseCheck() && ((g)t0).getClassHeader().isPreRelease() && A.areEqual(((g)t0).getClassHeader().getMetadataVersion(), DeserializedDescriptorResolver.d);
    }

    public final kotlin.reflect.jvm.internal.impl.resolve.scopes.o createKotlinPackagePartScope(Z z0, T t0) {
        Pair pair0;
        A.checkNotNullParameter(z0, "descriptor");
        A.checkNotNullParameter(t0, "kotlinClass");
        g g0 = (g)t0;
        b b0 = g0.getClassHeader();
        String[] arr_s = b0.getData();
        if(arr_s == null) {
            arr_s = b0.getIncompatibleData();
        }
        if(arr_s == null || !DeserializedDescriptorResolver.b.contains(b0.getKind())) {
            arr_s = null;
        }
        if(arr_s == null) {
            return null;
        }
        String[] arr_s1 = g0.getClassHeader().getStrings();
        if(arr_s1 == null) {
            return null;
        }
        try {
            try {
                pair0 = o8.n.readPackageDataFrom(arr_s, arr_s1);
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                throw new IllegalStateException("Could not read data from " + g0.getLocation(), invalidProtocolBufferException0);
            }
        }
        catch(Throwable throwable0) {
            if(((o)this.getComponents().getConfiguration()).getSkipMetadataVersionCheck() || g0.getClassHeader().getMetadataVersion().isCompatible(j.jvmMetadataVersionOrDefault(this.getComponents().getConfiguration()))) {
                throw throwable0;
            }
            pair0 = null;
        }
        if(pair0 == null) {
            return null;
        }
        x x0 = this.b(g0);
        boolean z1 = this.c(g0);
        DeserializedContainerAbiStability deserializedContainerAbiStability0 = this.a(g0);
        ProtoBuf.Package protoBuf$Package0 = (ProtoBuf.Package)pair0.component2();
        i i0 = (i)pair0.component1();
        kotlin.reflect.jvm.internal.impl.load.kotlin.A a0 = new kotlin.reflect.jvm.internal.impl.load.kotlin.A(g0, protoBuf$Package0, i0, x0, z1, deserializedContainerAbiStability0);
        return new kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.j(z0, protoBuf$Package0, i0, g0.getClassHeader().getMetadataVersion(), a0, this.getComponents(), "scope for " + a0 + " in " + z0, kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver.createKotlinPackagePartScope.2.INSTANCE);

        final class kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver.createKotlinPackagePartScope.2 extends Lambda implements a {
            public static final kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver.createKotlinPackagePartScope.2 INSTANCE;

            static {
                kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver.createKotlinPackagePartScope.2.INSTANCE = new kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver.createKotlinPackagePartScope.2();
            }

            public kotlin.reflect.jvm.internal.impl.load.kotlin.DeserializedDescriptorResolver.createKotlinPackagePartScope.2() {
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final Collection invoke() {
                return h0.emptyList();
            }
        }

    }

    public final n getComponents() {
        n n0 = this.components;
        if(n0 != null) {
            return n0;
        }
        A.throwUninitializedPropertyAccessException("components");
        return null;
    }

    public final kotlin.reflect.jvm.internal.impl.serialization.deserialization.g readClassData$descriptors_jvm(T t0) {
        A.checkNotNullParameter(t0, "kotlinClass");
        g g0 = (g)t0;
        b b0 = g0.getClassHeader();
        String[] arr_s = b0.getData();
        if(arr_s == null) {
            arr_s = b0.getIncompatibleData();
        }
        if(arr_s == null || !DeserializedDescriptorResolver.a.contains(b0.getKind())) {
            arr_s = null;
        }
        if(arr_s == null) {
            return null;
        }
        String[] arr_s1 = g0.getClassHeader().getStrings();
        if(arr_s1 == null) {
            return null;
        }
        try {
            try {
                Pair pair0 = o8.n.readClassDataFrom(arr_s, arr_s1);
                return pair0 == null ? null : new kotlin.reflect.jvm.internal.impl.serialization.deserialization.g(((i)pair0.component1()), ((ProtoBuf.Class)pair0.component2()), g0.getClassHeader().getMetadataVersion(), new V(g0, this.b(g0), this.c(g0), this.a(g0)));
            }
            catch(InvalidProtocolBufferException invalidProtocolBufferException0) {
                throw new IllegalStateException("Could not read data from " + g0.getLocation(), invalidProtocolBufferException0);
            }
        }
        catch(Throwable throwable0) {
            if(!(!((o)this.getComponents().getConfiguration()).getSkipMetadataVersionCheck() && !g0.getClassHeader().getMetadataVersion().isCompatible(j.jvmMetadataVersionOrDefault(this.getComponents().getConfiguration())))) {
                throw throwable0;
            }
            throw new NullPointerException();
        }
    }

    public final f resolveClass(T t0) {
        A.checkNotNullParameter(t0, "kotlinClass");
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.g g0 = this.readClassData$descriptors_jvm(t0);
        return g0 == null ? null : this.getComponents().getClassDeserializer().deserializeClass(((g)t0).getClassId(), g0);
    }

    public final void setComponents(t t0) {
        A.checkNotNullParameter(t0, "components");
        this.setComponents(t0.getComponents());
    }

    public final void setComponents(n n0) {
        A.checkNotNullParameter(n0, "<set-?>");
        this.components = n0;
    }
}

