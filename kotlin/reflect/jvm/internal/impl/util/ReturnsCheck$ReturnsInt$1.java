package kotlin.reflect.jvm.internal.impl.util;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.types.L;

final class ReturnsCheck.ReturnsInt.1 extends Lambda implements l {
    public static final ReturnsCheck.ReturnsInt.1 INSTANCE;

    static {
        ReturnsCheck.ReturnsInt.1.INSTANCE = new ReturnsCheck.ReturnsInt.1();
    }

    public ReturnsCheck.ReturnsInt.1() {
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((n)object0));
    }

    public final L invoke(n n0) {
        A.checkNotNullParameter(n0, "$this$null");
        L l0 = n0.getIntType();
        A.checkNotNullExpressionValue(l0, "intType");
        return l0;
    }
}

