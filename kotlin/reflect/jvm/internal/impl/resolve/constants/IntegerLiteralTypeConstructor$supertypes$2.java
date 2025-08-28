package kotlin.reflect.jvm.internal.impl.resolve.constants;

import U7.a;
import java.util.List;
import kotlin.collections.f0;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.types.G0;
import kotlin.reflect.jvm.internal.impl.types.L0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;

final class IntegerLiteralTypeConstructor.supertypes.2 extends Lambda implements a {
    public IntegerLiteralTypeConstructor.supertypes.2(r r0) {
        r.this = r0;
        super(0);
    }

    @Override  // U7.a
    public Object invoke() {
        return this.invoke();
    }

    public final List invoke() {
        T t0 = r.this.getBuiltIns().getComparable().getDefaultType();
        A.checkNotNullExpressionValue(t0, "builtIns.comparable.defaultType");
        List list0 = h0.mutableListOf(new T[]{L0.replace$default(t0, f0.listOf(new G0(Variance.IN_VARIANCE, r.access$getType$p(r.this))), null, 2, null)});
        if(!r.access$isContainsOnlyUnsignedTypes(r.this)) {
            list0.add(r.this.getBuiltIns().getNumberType());
        }
        return list0;
    }
}

