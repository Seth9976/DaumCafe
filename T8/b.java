package t8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class b extends a implements f {
    public final kotlin.reflect.jvm.internal.impl.descriptors.f b;
    public final i c;

    public b(kotlin.reflect.jvm.internal.impl.descriptors.f f0, L l0, i i0, h h0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        A.checkNotNullParameter(l0, "receiverType");
        super(l0, h0);
        this.b = f0;
        this.c = i0;
    }

    @Override  // t8.f
    public i getCustomLabelName() {
        return this.c;
    }

    @Override
    public String toString() {
        return this.getType() + ": Ctx { " + this.b + " }";
    }
}

