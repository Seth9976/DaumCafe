package kotlin.reflect.jvm.internal.impl.load.kotlin;

import h8.b;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns.Kind;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.q;
import kotlin.reflect.jvm.internal.impl.descriptors.NotFoundClasses;
import kotlin.reflect.jvm.internal.impl.descriptors.c0;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.f;
import kotlin.reflect.jvm.internal.impl.load.java.n;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.o;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.u;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.types.checker.p;
import o8.h;
import r8.c;

public final class s {
    public s(kotlin.jvm.internal.s s0) {
        super();
    }

    public final r createModuleData(L l0, L l1, n n0, String s, u u0, b b0) {
        A.checkNotNullParameter(l0, "kotlinClassFinder");
        A.checkNotNullParameter(l1, "jvmBuiltInsKotlinClassFinder");
        A.checkNotNullParameter(n0, "javaClassFinder");
        A.checkNotNullParameter(s, "moduleName");
        A.checkNotNullParameter(u0, "errorReporter");
        A.checkNotNullParameter(b0, "javaSourceElementFactory");
        v v0 = new v("DeserializationComponentsForJava.ModuleData");
        JvmBuiltIns jvmBuiltIns0 = new JvmBuiltIns(v0, JvmBuiltIns.Kind.FROM_DEPENDENCIES);
        i i0 = i.special(("<" + s + '>'));
        A.checkNotNullExpressionValue(i0, "special(\"<$moduleName>\")");
        ModuleDescriptorImpl moduleDescriptorImpl0 = new ModuleDescriptorImpl(i0, v0, jvmBuiltIns0, null, null, null, 56, null);
        jvmBuiltIns0.setBuiltInsModule(moduleDescriptorImpl0);
        jvmBuiltIns0.initialize(moduleDescriptorImpl0, true);
        DeserializedDescriptorResolver deserializedDescriptorResolver0 = new DeserializedDescriptorResolver();
        kotlin.reflect.jvm.internal.impl.load.java.lazy.i i1 = new kotlin.reflect.jvm.internal.impl.load.java.lazy.i();
        NotFoundClasses notFoundClasses0 = new NotFoundClasses(v0, moduleDescriptorImpl0);
        f f0 = kotlin.reflect.jvm.internal.impl.load.kotlin.v.makeLazyJavaPackageFragmentProvider$default(n0, moduleDescriptorImpl0, v0, notFoundClasses0, l0, deserializedDescriptorResolver0, u0, b0, i1, null, 0x200, null);
        t t0 = kotlin.reflect.jvm.internal.impl.load.kotlin.v.makeDeserializationComponentsForJava(moduleDescriptorImpl0, v0, notFoundClasses0, f0, l0, deserializedDescriptorResolver0, u0, h.INSTANCE);
        deserializedDescriptorResolver0.setComponents(t0);
        A.checkNotNullExpressionValue(kotlin.reflect.jvm.internal.impl.load.java.components.h.EMPTY, "EMPTY");
        c c0 = new c(f0, kotlin.reflect.jvm.internal.impl.load.java.components.h.EMPTY);
        i1.setResolver(c0);
        JvmBuiltInsCustomizer jvmBuiltInsCustomizer0 = jvmBuiltIns0.getCustomizer();
        JvmBuiltInsCustomizer jvmBuiltInsCustomizer1 = jvmBuiltIns0.getCustomizer();
        s8.b b1 = new s8.b(v0, h0.emptyList());
        q q0 = new q(v0, l1, moduleDescriptorImpl0, notFoundClasses0, jvmBuiltInsCustomizer0, jvmBuiltInsCustomizer1, o.INSTANCE, p.Companion.getDefault(), b1);
        moduleDescriptorImpl0.setDependencies(new ModuleDescriptorImpl[]{moduleDescriptorImpl0});
        moduleDescriptorImpl0.initialize(new kotlin.reflect.jvm.internal.impl.descriptors.impl.q(h0.listOf(new c0[]{c0.getPackageFragmentProvider(), q0}), "CompositeProvider@RuntimeModuleData for " + moduleDescriptorImpl0));
        return new r(t0, deserializedDescriptorResolver0);
    }
}

