package kotlin.reflect.jvm.internal.impl.types;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.builtins.n;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.types.checker.k;
import x8.l;

public interface x0 extends l {
    n getBuiltIns();

    h getDeclarationDescriptor();

    List getParameters();

    Collection getSupertypes();

    boolean isDenotable();

    x0 refine(k arg1);
}

