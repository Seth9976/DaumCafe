package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.l;
import g8.b;
import java.util.Collection;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.u0;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.i;

public interface h {
    void addFunctionsAndPropertiesTo(Collection arg1, i arg2, l arg3, b arg4);

    Collection getContributedFunctions(kotlin.reflect.jvm.internal.impl.name.i arg1, b arg2);

    Collection getContributedVariables(kotlin.reflect.jvm.internal.impl.name.i arg1, b arg2);

    Set getFunctionNames();

    u0 getTypeAliasByName(kotlin.reflect.jvm.internal.impl.name.i arg1);

    Set getTypeAliasNames();

    Set getVariableNames();
}

