package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class a extends g {
    public a(d d0) {
        A.checkNotNullParameter(d0, "value");
        super(d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.constants.g
    public L getType(U u0) {
        A.checkNotNullParameter(u0, "module");
        return ((d)this.getValue()).getType();
    }
}

