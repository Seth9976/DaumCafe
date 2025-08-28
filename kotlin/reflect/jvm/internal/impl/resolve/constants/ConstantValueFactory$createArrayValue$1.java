package kotlin.reflect.jvm.internal.impl.resolve.constants;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.types.L;

final class ConstantValueFactory.createArrayValue.1 extends Lambda implements l {
    final PrimitiveType $componentType;

    public ConstantValueFactory.createArrayValue.1(PrimitiveType primitiveType0) {
        this.$componentType = primitiveType0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((U)object0));
    }

    public final L invoke(U u0) {
        A.checkNotNullParameter(u0, "it");
        L l0 = u0.getBuiltIns().getPrimitiveArrayKotlinType(this.$componentType);
        A.checkNotNullExpressionValue(l0, "it.builtIns.getPrimitive…KotlinType(componentType)");
        return l0;
    }
}

