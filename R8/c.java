package r8;

import i8.g;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.java.components.h;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaPackageFragment;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.f;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.d;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.o;

public final class c {
    public final f a;
    public final h b;

    public c(f f0, h h0) {
        A.checkNotNullParameter(f0, "packageFragmentProvider");
        A.checkNotNullParameter(h0, "javaResolverCache");
        super();
        this.a = f0;
        this.b = h0;
    }

    public final f getPackageFragmentProvider() {
        return this.a;
    }

    public final kotlin.reflect.jvm.internal.impl.descriptors.f resolveClass(g g0) {
        A.checkNotNullParameter(g0, "javaClass");
        d d0 = ((ReflectJavaClass)g0).getFqName();
        if(d0 != null && ((ReflectJavaClass)g0).getLightClassOriginKind() == LightClassOriginKind.SOURCE) {
            return ((kotlin.reflect.jvm.internal.impl.load.java.components.g)this.b).getClassResolvedFromSource(d0);
        }
        g g1 = ((ReflectJavaClass)g0).getOuterClass();
        if(g1 != null) {
            kotlin.reflect.jvm.internal.impl.descriptors.f f0 = this.resolveClass(g1);
            o o0 = f0 == null ? null : f0.getUnsubstitutedInnerClassesScope();
            kotlin.reflect.jvm.internal.impl.descriptors.h h0 = o0 == null ? null : o0.getContributedClassifier(((ReflectJavaClass)g0).getName(), NoLookupLocation.FROM_JAVA_LOADER);
            return h0 instanceof kotlin.reflect.jvm.internal.impl.descriptors.f ? ((kotlin.reflect.jvm.internal.impl.descriptors.f)h0) : null;
        }
        if(d0 == null) {
            return null;
        }
        d d1 = d0.parent();
        A.checkNotNullExpressionValue(d1, "fqName.parent()");
        LazyJavaPackageFragment lazyJavaPackageFragment0 = (LazyJavaPackageFragment)s0.firstOrNull(this.a.getPackageFragments(d1));
        return lazyJavaPackageFragment0 == null ? null : lazyJavaPackageFragment0.findClassifierByJavaClass$descriptors_jvm(((ReflectJavaClass)g0));
    }
}

