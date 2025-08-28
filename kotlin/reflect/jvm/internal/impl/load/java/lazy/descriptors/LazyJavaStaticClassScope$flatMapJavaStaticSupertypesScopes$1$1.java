package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.l;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.types.L;

final class LazyJavaStaticClassScope.flatMapJavaStaticSupertypesScopes.1.1 extends Lambda implements l {
    public static final LazyJavaStaticClassScope.flatMapJavaStaticSupertypesScopes.1.1 INSTANCE;

    static {
        LazyJavaStaticClassScope.flatMapJavaStaticSupertypesScopes.1.1.INSTANCE = new LazyJavaStaticClassScope.flatMapJavaStaticSupertypesScopes.1.1();
    }

    public LazyJavaStaticClassScope.flatMapJavaStaticSupertypesScopes.1.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((L)object0));
    }

    public final f invoke(L l0) {
        h h0 = l0.getConstructor().getDeclarationDescriptor();
        return h0 instanceof f ? ((f)h0) : null;
    }
}

