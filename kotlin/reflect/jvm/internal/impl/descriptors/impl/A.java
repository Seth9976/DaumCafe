package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.l;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.R0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.checker.k;

public final class a implements l {
    public final b b;

    public a(b b0) {
        super();
        this.b = b0;
    }

    @Override  // U7.l
    public Object invoke(Object object0) {
        return this.invoke(((k)object0));
    }

    public T invoke(k k0) {
        b b0 = this.b;
        h h0 = k0.refineDescriptor(b0.b);
        if(h0 == null) {
            return (T)b0.b.c.invoke();
        }
        if(h0 instanceof u0) {
            return KotlinTypeFactory.computeExpandedType(((u0)h0), R0.getDefaultTypeProjections(h0.getTypeConstructor().getParameters()));
        }
        return h0 instanceof L ? R0.makeUnsubstitutedType(h0.getTypeConstructor().refine(k0), ((L)h0).getUnsubstitutedMemberScope(k0), this) : h0.getDefaultType();
    }
}

