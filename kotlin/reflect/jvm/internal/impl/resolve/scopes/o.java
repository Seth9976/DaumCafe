package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import g8.b;
import java.util.Collection;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.name.i;

public interface o extends s {
    public static final l Companion;

    static {
        o.Companion = l.a;
    }

    Set getClassifierNames();

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.s
    h getContributedClassifier(i arg1, b arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.s
    Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i arg1, U7.l arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.s
    Collection getContributedFunctions(i arg1, b arg2);

    Collection getContributedVariables(i arg1, b arg2);

    Set getFunctionNames();

    Set getVariableNames();

    @Override  // kotlin.reflect.jvm.internal.impl.resolve.scopes.s
    void recordLookup(i arg1, b arg2);
}

