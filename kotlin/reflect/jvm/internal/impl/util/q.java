package kotlin.reflect.jvm.internal.impl.util;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.ReflectionTypes;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.j0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class q implements j {
    public static final q INSTANCE;

    static {
        q.INSTANCE = new q();  // 初始化器: Ljava/lang/Object;-><init>()V
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.j
    public boolean check(L l0) {
        A.checkNotNullParameter(l0, "functionDescriptor");
        z0 z00 = (z0)l0.getValueParameters().get(1);
        A.checkNotNullExpressionValue(z00, "secondParameter");
        U u0 = DescriptorUtilsKt.getModule(z00);
        kotlin.reflect.jvm.internal.impl.types.L l1 = ReflectionTypes.Companion.createKPropertyStarType(u0);
        if(l1 != null) {
            kotlin.reflect.jvm.internal.impl.types.L l2 = ((j0)z00).getType();
            A.checkNotNullExpressionValue(l2, "secondParameter.type");
            return TypeUtilsKt.isSubtypeOf(l1, TypeUtilsKt.makeNotNullable(l2));
        }
        return false;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.j
    public String getDescription() {
        return "second parameter must be of type KProperty<*> or its supertype";
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.j
    public String invoke(L l0) {
        return i.invoke(this, l0);
    }
}

