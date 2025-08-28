package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.collections.s0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.builtins.r;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.v0;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.N;

public final class t {
    public t(s s0) {
        super();
    }

    public final g create(L l0) {
        A.checkNotNullParameter(l0, "argumentType");
        if(N.isError(l0)) {
            return null;
        }
        L l1 = l0;
        int v;
        for(v = 0; n.isArray(l1); ++v) {
            l1 = ((E0)s0.single(l1.getArguments())).getType();
            A.checkNotNullExpressionValue(l1, "type.arguments.single().type");
        }
        h h0 = l1.getConstructor().getDeclarationDescriptor();
        if(h0 instanceof f) {
            c c0 = DescriptorUtilsKt.getClassId(h0);
            return c0 == null ? new x(new u(l0)) : new x(c0, v);
        }
        if(h0 instanceof v0) {
            c c1 = c.topLevel(r.any.toSafe());
            A.checkNotNullExpressionValue(c1, "topLevel(StandardNames.FqNames.any.toSafe())");
            return new x(c1, 0);
        }
        return null;
    }
}

