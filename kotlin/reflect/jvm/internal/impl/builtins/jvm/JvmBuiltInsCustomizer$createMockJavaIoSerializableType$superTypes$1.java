package kotlin.reflect.jvm.internal.impl.builtins.jvm;

import U7.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.L;

final class JvmBuiltInsCustomizer.createMockJavaIoSerializableType.superTypes.1 extends Lambda implements a {
    public JvmBuiltInsCustomizer.createMockJavaIoSerializableType.superTypes.1(JvmBuiltInsCustomizer jvmBuiltInsCustomizer0) {
        JvmBuiltInsCustomizer.this = jvmBuiltInsCustomizer0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final L invoke() {
        L l0 = JvmBuiltInsCustomizer.access$getModuleDescriptor$p(JvmBuiltInsCustomizer.this).getBuiltIns().getAnyType();
        A.checkNotNullExpressionValue(l0, "moduleDescriptor.builtIns.anyType");
        return l0;
    }
}

