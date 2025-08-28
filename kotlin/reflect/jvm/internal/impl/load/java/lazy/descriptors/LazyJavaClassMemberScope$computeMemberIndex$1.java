package kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors;

import U7.l;
import i8.q;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.v;

final class LazyJavaClassMemberScope.computeMemberIndex.1 extends Lambda implements l {
    public static final LazyJavaClassMemberScope.computeMemberIndex.1 INSTANCE;

    static {
        LazyJavaClassMemberScope.computeMemberIndex.1.INSTANCE = new LazyJavaClassMemberScope.computeMemberIndex.1();
    }

    public LazyJavaClassMemberScope.computeMemberIndex.1() {
        super(1);
    }

    public final Boolean invoke(q q0) {
        A.checkNotNullParameter(q0, "it");
        return Boolean.valueOf(!((v)q0).isStatic());
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((q)object0));
    }
}

