package t8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class c extends a implements f {
    public final b b;
    public final i c;

    public c(b b0, L l0, i i0, h h0) {
        A.checkNotNullParameter(b0, "declarationDescriptor");
        A.checkNotNullParameter(l0, "receiverType");
        super(l0, h0);
        this.b = b0;
        this.c = i0;
    }

    @Override  // t8.f
    public i getCustomLabelName() {
        return this.c;
    }

    public b getDeclarationDescriptor() {
        return this.b;
    }

    @Override
    public String toString() {
        return "Cxt { " + this.getDeclarationDescriptor() + " }";
    }
}

