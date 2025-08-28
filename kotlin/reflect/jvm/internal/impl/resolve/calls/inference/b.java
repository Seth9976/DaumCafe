package kotlin.reflect.jvm.internal.impl.resolve.calls.inference;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.types.E0;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import kotlin.reflect.jvm.internal.impl.types.x0;
import x8.a;

public interface b extends x0, a {
    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    n getBuiltIns();

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    h getDeclarationDescriptor();

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    List getParameters();

    E0 getProjection();

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    Collection getSupertypes();

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    boolean isDenotable();

    @Override  // kotlin.reflect.jvm.internal.impl.types.x0
    x0 refine(k arg1);
}

