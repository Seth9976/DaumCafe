package kotlin.reflect.jvm.internal.impl.builtins;

import kotlin.reflect.jvm.internal.impl.descriptors.U;
import kotlin.reflect.jvm.internal.impl.descriptors.Z;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.name.d;

public interface c extends Z {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.Z
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.Z
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.Z
    U getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.Z
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.Z
    d getFqName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.Z
    kotlin.reflect.jvm.internal.impl.resolve.scopes.o getMemberScope();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.Z
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.Z
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.Z
    o0 getSource();
}

