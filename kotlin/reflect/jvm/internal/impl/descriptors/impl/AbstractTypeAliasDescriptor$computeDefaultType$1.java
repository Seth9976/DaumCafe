package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.l;
import kotlin.jvm.internal.Lambda;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.checker.k;

final class AbstractTypeAliasDescriptor.computeDefaultType.1 extends Lambda implements l {
    public AbstractTypeAliasDescriptor.computeDefaultType.1(AbstractTypeAliasDescriptor abstractTypeAliasDescriptor0) {
        AbstractTypeAliasDescriptor.this = abstractTypeAliasDescriptor0;
        super(1);
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((k)object0));
    }

    public final T invoke(k k0) {
        h h0 = k0.refineDescriptor(AbstractTypeAliasDescriptor.this);
        return h0 == null ? null : h0.getDefaultType();
    }
}

