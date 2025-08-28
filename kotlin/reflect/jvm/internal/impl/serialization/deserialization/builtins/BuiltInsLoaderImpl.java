package kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins;

import U7.l;
import c8.f;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Set;
import kotlin.collections.h0;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.reflect.g;
import kotlin.reflect.jvm.internal.impl.builtins.b;
import kotlin.reflect.jvm.internal.impl.builtins.s;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentProviderImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.a0;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.m;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.n;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.o;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.r;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.v;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.z;
import kotlin.reflect.jvm.internal.impl.storage.E;

public final class BuiltInsLoaderImpl implements b {
    public final d a;

    public BuiltInsLoaderImpl() {
        super();
        this.a = new d();
    }

    public final a0 createBuiltInPackageFragmentProvider(E e0, U u0, Set set0, Iterable iterable0, f f0, c8.b b0, boolean z, l l0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(u0, "module");
        A.checkNotNullParameter(set0, "packageFqNames");
        A.checkNotNullParameter(iterable0, "classDescriptorFactories");
        A.checkNotNullParameter(f0, "platformDependentDeclarationFilter");
        A.checkNotNullParameter(b0, "additionalClassPartsProvider");
        A.checkNotNullParameter(l0, "loadResource");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(set0, 10));
        for(Object object0: set0) {
            String s = a.INSTANCE.getBuiltInsFilePath(((kotlin.reflect.jvm.internal.impl.name.d)object0));
            Object object1 = l0.invoke(s);
            if(((InputStream)object1) == null) {
                throw new IllegalStateException("Resource not found in classpath: " + s);
            }
            arrayList0.add(c.Companion.create(((kotlin.reflect.jvm.internal.impl.name.d)object0), e0, u0, ((InputStream)object1), z));
        }
        PackageFragmentProviderImpl packageFragmentProviderImpl0 = new PackageFragmentProviderImpl(arrayList0);
        NotFoundClasses notFoundClasses0 = new NotFoundClasses(e0, u0);
        r r0 = new r(packageFragmentProviderImpl0);
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.c c0 = new kotlin.reflect.jvm.internal.impl.serialization.deserialization.c(u0, notFoundClasses0, a.INSTANCE);
        A.checkNotNullExpressionValue(u.DO_NOTHING, "DO_NOTHING");
        s8.b b1 = new s8.b(e0, h0.emptyList());
        n n0 = new n(e0, u0, o.INSTANCE, r0, c0, packageFragmentProviderImpl0, z.INSTANCE, u.DO_NOTHING, g8.c.INSTANCE, v.INSTANCE, iterable0, notFoundClasses0, m.Companion.getDEFAULT(), b0, f0, a.INSTANCE.getExtensionRegistry(), null, b1, null, null, 0xD0000, null);
        for(Object object2: arrayList0) {
            ((c)object2).initialize(n0);
        }
        return packageFragmentProviderImpl0;
    }

    public static a0 createBuiltInPackageFragmentProvider$default(BuiltInsLoaderImpl builtInsLoaderImpl0, E e0, U u0, Set set0, Iterable iterable0, f f0, c8.b b0, boolean z, l l0, int v, Object object0) {
        return (v & 0x20) == 0 ? builtInsLoaderImpl0.createBuiltInPackageFragmentProvider(e0, u0, set0, iterable0, f0, b0, z, l0) : builtInsLoaderImpl0.createBuiltInPackageFragmentProvider(e0, u0, set0, iterable0, f0, c8.a.INSTANCE, z, l0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.builtins.b
    public a0 createPackageFragmentProvider(E e0, U u0, Iterable iterable0, f f0, c8.b b0, boolean z) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(u0, "builtInsModule");
        A.checkNotNullParameter(iterable0, "classDescriptorFactories");
        A.checkNotNullParameter(f0, "platformDependentDeclarationFilter");
        A.checkNotNullParameter(b0, "additionalClassPartsProvider");
        kotlin.reflect.jvm.internal.impl.serialization.deserialization.builtins.BuiltInsLoaderImpl.createPackageFragmentProvider.1 builtInsLoaderImpl$createPackageFragmentProvider$10 = new l() {
            {
                super(1, object0);
            }

            @Override  // kotlin.jvm.internal.CallableReference, kotlin.reflect.h
            public final String getName() {
                return "loadResource";
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final g getOwner() {
                return G.getOrCreateKotlinClass(d.class);
            }

            @Override  // kotlin.jvm.internal.CallableReference
            public final String getSignature() {
                return "loadResource(Ljava/lang/String;)Ljava/io/InputStream;";
            }

            public final InputStream invoke(String s) {
                A.checkNotNullParameter(s, "p0");
                return ((d)this.receiver).loadResource(s);
            }

            @Override  // U7.l
            public Object invoke(Object object0) {
                return this.invoke(((String)object0));
            }
        };
        return this.createBuiltInPackageFragmentProvider(e0, u0, s.BUILT_INS_PACKAGE_FQ_NAMES, iterable0, f0, b0, z, builtInsLoaderImpl$createPackageFragmentProvider$10);
    }
}

