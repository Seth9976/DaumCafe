package kotlin.reflect.jvm.internal.impl.resolve.constants;

import U7.l;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.L;

final class IntegerLiteralTypeConstructor.valueToString.1 extends Lambda implements l {
    public static final IntegerLiteralTypeConstructor.valueToString.1 INSTANCE;

    static {
        IntegerLiteralTypeConstructor.valueToString.1.INSTANCE = new IntegerLiteralTypeConstructor.valueToString.1();
    }

    public IntegerLiteralTypeConstructor.valueToString.1() {
        super(1);
    }

    public final CharSequence invoke(L l0) {
        A.checkNotNullParameter(l0, "it");
        return l0.toString();
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((L)object0));
    }
}

