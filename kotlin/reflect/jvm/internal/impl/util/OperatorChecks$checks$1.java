package kotlin.reflect.jvm.internal.impl.util;

import U7.l;
import java.util.List;
import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.i0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

final class OperatorChecks.checks.1 extends Lambda implements l {
    public static final OperatorChecks.checks.1 INSTANCE;

    static {
        OperatorChecks.checks.1.INSTANCE = new OperatorChecks.checks.1();
    }

    public OperatorChecks.checks.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((L)object0));
    }

    public final String invoke(L l0) {
        A.checkNotNullParameter(l0, "$this$$receiver");
        List list0 = l0.getValueParameters();
        A.checkNotNullExpressionValue(list0, "valueParameters");
        z0 z00 = (z0)s0.lastOrNull(list0);
        return z00 == null || DescriptorUtilsKt.declaresOrInheritsDefaultValue(z00) || ((i0)z00).getVarargElementType() != null ? "last parameter should not have a default value or be a vararg" : null;
    }
}

