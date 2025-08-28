package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.h;
import i8.x;
import kotlin.jvm.internal.A;

public final class o extends i implements h {
    public final Class b;

    public o(kotlin.reflect.jvm.internal.impl.name.i i0, Class class0) {
        A.checkNotNullParameter(class0, "klass");
        super(i0, null);
        this.b = class0;
    }

    @Override  // i8.h
    public x getReferencedType() {
        return C.Factory.create(this.b);
    }
}

