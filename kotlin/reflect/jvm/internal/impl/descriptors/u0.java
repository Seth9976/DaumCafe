package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.x0;

public interface u0 extends i {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    kotlin.reflect.jvm.internal.impl.descriptors.annotations.i getAnnotations();

    f getClassDescriptor();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    List getDeclaredTypeParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    T getDefaultType();

    T getExpandedType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    Modality getModality();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    h getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    x0 getTypeConstructor();

    T getUnderlyingType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    boolean isActual();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    boolean isExpect();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    boolean isExternal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    boolean isInner();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.i
    n substitute(O0 arg1);
}

