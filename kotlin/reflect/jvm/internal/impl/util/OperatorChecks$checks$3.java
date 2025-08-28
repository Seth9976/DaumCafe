package kotlin.reflect.jvm.internal.impl.util;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.g;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

final class OperatorChecks.checks.3 extends Lambda implements l {
    public static final OperatorChecks.checks.3 INSTANCE;

    static {
        OperatorChecks.checks.3.INSTANCE = new OperatorChecks.checks.3();
    }

    public OperatorChecks.checks.3() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((L)object0));
    }

    public final String invoke(L l0) {
        boolean z1;
        A.checkNotNullParameter(l0, "$this$$receiver");
        k0 k00 = l0.getDispatchReceiverParameter();
        if(k00 == null) {
            k00 = l0.getExtensionReceiverParameter();
        }
        kotlin.reflect.jvm.internal.impl.util.A a0 = kotlin.reflect.jvm.internal.impl.util.A.INSTANCE;
        boolean z = false;
        if(k00 != null) {
            kotlin.reflect.jvm.internal.impl.types.L l1 = l0.getReturnType();
            if(l1 == null) {
                z1 = false;
            }
            else {
                kotlin.reflect.jvm.internal.impl.types.L l2 = ((g)k00).getType();
                A.checkNotNullExpressionValue(l2, "receiver.type");
                z1 = TypeUtilsKt.isSubtypeOf(l1, l2);
            }
            if(z1 || kotlin.reflect.jvm.internal.impl.util.A.access$incDecCheckForExpectClass(a0, l0, k00)) {
                z = true;
            }
        }
        return z ? null : "receiver must be a supertype of the return type";
    }
}

