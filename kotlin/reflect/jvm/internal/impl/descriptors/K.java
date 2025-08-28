package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.builtins.u;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.R0;

public abstract class k {
    // 去混淆评级： 低(20)
    public static final boolean canBeUsedForConstVal(L l0) {
        A.checkNotNullParameter(l0, "<this>");
        return (n.isPrimitiveType(l0) || u.isUnsignedType(l0)) && !R0.isNullableType(l0) || n.isString(l0);
    }
}

