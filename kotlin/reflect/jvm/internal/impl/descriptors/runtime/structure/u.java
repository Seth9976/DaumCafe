package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.o;
import kotlin.jvm.internal.A;

public final class u extends i implements o {
    public final Object b;

    public u(kotlin.reflect.jvm.internal.impl.name.i i0, Object object0) {
        A.checkNotNullParameter(object0, "value");
        super(i0, null);
        this.b = object0;
    }

    @Override  // i8.o
    public Object getValue() {
        return this.b;
    }
}

