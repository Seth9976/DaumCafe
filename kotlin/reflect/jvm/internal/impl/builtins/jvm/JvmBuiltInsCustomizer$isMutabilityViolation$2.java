package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.m;

final class JvmBuiltInsCustomizer.isMutabilityViolation.2 extends Lambda implements l {
    public JvmBuiltInsCustomizer.isMutabilityViolation.2(JvmBuiltInsCustomizer jvmBuiltInsCustomizer0) {
        JvmBuiltInsCustomizer.this = jvmBuiltInsCustomizer0;
        super(1);
    }

    public final Boolean invoke(c c0) {
        if(c0.getKind() == CallableMemberDescriptor.Kind.DECLARATION) {
            m m0 = c0.getContainingDeclaration();
            A.checkNotNull(m0, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            return JvmBuiltInsCustomizer.access$getJ2kClassMapper$p(JvmBuiltInsCustomizer.this).isMutable(((f)m0));
        }
        return false;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((c)object0));
    }
}

