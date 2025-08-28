package kotlin.reflect.jvm.internal.impl.resolve.constants;

import U7.l;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.types.L;

public class b extends g {
    public final l b;

    public b(List list0, l l0) {
        A.checkNotNullParameter(list0, "value");
        A.checkNotNullParameter(l0, "computeType");
        super(list0);
        this.b = l0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public L getType(U u0) {
        A.checkNotNullParameter(u0, "module");
        L l0 = (L)this.b.invoke(u0);
        if(!n.isArray(l0) && !n.isPrimitiveArray(l0)) {
            n.isUnsignedArrayType(l0);
        }
        return l0;
    }
}

