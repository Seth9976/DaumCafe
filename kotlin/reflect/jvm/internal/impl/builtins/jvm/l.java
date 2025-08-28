package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.utils.e;

public final class l implements e {
    public final JvmBuiltInsCustomizer a;

    public l(JvmBuiltInsCustomizer jvmBuiltInsCustomizer0) {
        super();
        this.a = jvmBuiltInsCustomizer0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.utils.e
    public Iterable getNeighbors(Object object0) {
        JvmBuiltInsCustomizer jvmBuiltInsCustomizer0 = this.a;
        A.checkNotNullParameter(jvmBuiltInsCustomizer0, "this$0");
        Collection collection0 = ((f)object0).getTypeConstructor().getSupertypes();
        A.checkNotNullExpressionValue(collection0, "it.typeConstructor.supertypes");
        Iterable iterable0 = new ArrayList();
        for(Object object1: collection0) {
            h h0 = ((L)object1).getConstructor().getDeclarationDescriptor();
            LazyJavaClassDescriptor lazyJavaClassDescriptor0 = null;
            h h1 = h0 == null ? null : h0.getOriginal();
            f f0 = h1 instanceof f ? ((f)h1) : null;
            if(f0 != null) {
                lazyJavaClassDescriptor0 = jvmBuiltInsCustomizer0.a(f0);
            }
            if(lazyJavaClassDescriptor0 != null) {
                ((ArrayList)iterable0).add(lazyJavaClassDescriptor0);
            }
        }
        return iterable0;
    }
}

