package kotlin.reflect.jvm.internal.impl.resolve.scopes;

import U7.l;
import g8.b;
import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.name.i;

public interface s {
    h getContributedClassifier(i arg1, b arg2);

    Collection getContributedDescriptors(kotlin.reflect.jvm.internal.impl.resolve.scopes.i arg1, l arg2);

    Collection getContributedFunctions(i arg1, b arg2);

    void recordLookup(i arg1, b arg2);
}

