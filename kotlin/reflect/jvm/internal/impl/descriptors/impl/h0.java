package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import U7.a;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.z0;
import kotlin.reflect.jvm.internal.impl.types.L;

public final class h0 {
    public h0(s s0) {
        super();
    }

    public final i0 createWithDestructuringDeclarations(b b0, z0 z00, int v, i i0, kotlin.reflect.jvm.internal.impl.name.i i1, L l0, boolean z, boolean z1, boolean z2, L l1, o0 o00, a a0) {
        A.checkNotNullParameter(b0, "containingDeclaration");
        A.checkNotNullParameter(i0, "annotations");
        A.checkNotNullParameter(i1, "name");
        A.checkNotNullParameter(l0, "outType");
        A.checkNotNullParameter(o00, "source");
        return a0 == null ? new i0(b0, z00, v, i0, i1, l0, z, z1, z2, l1, o00) : new ValueParameterDescriptorImpl.WithDestructuringDeclaration(b0, z00, v, i0, i1, l0, z, z1, z2, l1, o00, a0);
    }
}

