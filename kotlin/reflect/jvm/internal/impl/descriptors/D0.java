package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.name.d;

public interface d0 extends m {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.m
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.m
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.m
    m getContainingDeclaration();

    d getFqName();

    List getFragments();

    kotlin.reflect.jvm.internal.impl.resolve.scopes.o getMemberScope();

    U getModule();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.m
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.m
    m getOriginal();

    boolean isEmpty();
}

