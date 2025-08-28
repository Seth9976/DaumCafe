package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.l;
import java.util.Collection;
import kotlin.collections.f0;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.r;
import kotlin.reflect.jvm.internal.impl.descriptors.m0;
import kotlin.reflect.jvm.internal.impl.name.i;

final class LazyJavaClassMemberScope.isVisibleAsFunctionInCurrentClass.1.1.1 extends Lambda implements l {
    final m0 $function;

    public LazyJavaClassMemberScope.isVisibleAsFunctionInCurrentClass.1.1.1(m0 m00, LazyJavaClassMemberScope lazyJavaClassMemberScope0) {
        this.$function = m00;
        LazyJavaClassMemberScope.this = lazyJavaClassMemberScope0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((i)object0));
    }

    public final Collection invoke(i i0) {
        A.checkNotNullParameter(i0, "accessorName");
        return A.areEqual(((r)this.$function).getName(), i0) ? f0.listOf(this.$function) : s0.plus(LazyJavaClassMemberScope.access$searchMethodsByNameWithoutBuiltinMagic(LazyJavaClassMemberScope.this, i0), LazyJavaClassMemberScope.access$searchMethodsInSupertypesWithoutBuiltinMagic(LazyJavaClassMemberScope.this, i0));
    }
}

