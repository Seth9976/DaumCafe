package r8;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.g;
import kotlin.reflect.jvm.internal.impl.name.i;

public interface f {
    public static final e Companion;

    static {
        f.Companion = e.a;
    }

    void generateConstructors(g arg1, kotlin.reflect.jvm.internal.impl.descriptors.f arg2, List arg3);

    void generateMethods(g arg1, kotlin.reflect.jvm.internal.impl.descriptors.f arg2, i arg3, Collection arg4);

    void generateNestedClass(g arg1, kotlin.reflect.jvm.internal.impl.descriptors.f arg2, i arg3, List arg4);

    void generateStaticFunctions(g arg1, kotlin.reflect.jvm.internal.impl.descriptors.f arg2, i arg3, Collection arg4);

    List getMethodNames(g arg1, kotlin.reflect.jvm.internal.impl.descriptors.f arg2);

    List getNestedClassNames(g arg1, kotlin.reflect.jvm.internal.impl.descriptors.f arg2);

    List getStaticFunctionNames(g arg1, kotlin.reflect.jvm.internal.impl.descriptors.f arg2);
}

