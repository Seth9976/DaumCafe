package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.l;
import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.name.i;

final class LazyJavaClassMemberScope.computeNonDeclaredProperties.2 extends Lambda implements l {
    public LazyJavaClassMemberScope.computeNonDeclaredProperties.2(LazyJavaClassMemberScope lazyJavaClassMemberScope0) {
        LazyJavaClassMemberScope.this = lazyJavaClassMemberScope0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((i)object0));
    }

    public final Collection invoke(i i0) {
        A.checkNotNullParameter(i0, "it");
        return LazyJavaClassMemberScope.access$searchMethodsInSupertypesWithoutBuiltinMagic(LazyJavaClassMemberScope.this, i0);
    }
}

