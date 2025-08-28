package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.l;
import kotlin.n;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class ValueParameterDescriptorImpl.WithDestructuringDeclaration extends i0 {
    public final l m;

    public ValueParameterDescriptorImpl.WithDestructuringDeclaration(b b0, z0 z00, int v, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, L l0, boolean z, boolean z1, boolean z2, L l1, o0 o00, a a0) {
        A.checkNotNullParameter(b0, "containingDeclaration");
        A.checkNotNullParameter(i0, "annotations");
        A.checkNotNullParameter(i1, "name");
        A.checkNotNullParameter(l0, "outType");
        A.checkNotNullParameter(o00, "source");
        A.checkNotNullParameter(a0, "destructuringVariables");
        super(b0, z00, v, i0, i1, l0, z, z1, z2, l1, o00);
        this.m = n.lazy(a0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.impl.i0
    public z0 copy(b b0, kotlin.reflect.jvm.internal.impl.name.i i0, int v) {
        A.checkNotNullParameter(b0, "newOwner");
        A.checkNotNullParameter(i0, "newName");
        i i1 = this.getAnnotations();
        A.checkNotNullExpressionValue(i1, "annotations");
        L l0 = this.getType();
        A.checkNotNullExpressionValue(l0, "type");
        boolean z = this.declaresDefaultValue();
        A.checkNotNullExpressionValue(o0.NO_SOURCE, "NO_SOURCE");
        kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl.WithDestructuringDeclaration.copy.1 valueParameterDescriptorImpl$WithDestructuringDeclaration$copy$10 = new a() {
            {
                ValueParameterDescriptorImpl.WithDestructuringDeclaration.this = valueParameterDescriptorImpl$WithDestructuringDeclaration0;
                super(0);
            }

            @Override  // U7.a
            public Object invoke() {
                return this.invoke();
            }

            public final List invoke() {
                return ValueParameterDescriptorImpl.WithDestructuringDeclaration.this.getDestructuringVariables();
            }
        };
        return new ValueParameterDescriptorImpl.WithDestructuringDeclaration(b0, null, v, i1, i0, l0, z, this.isCrossinline(), this.isNoinline(), this.getVarargElementType(), o0.NO_SOURCE, valueParameterDescriptorImpl$WithDestructuringDeclaration$copy$10);
    }

    public final List getDestructuringVariables() {
        return (List)this.m.getValue();
    }
}

