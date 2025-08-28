package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;
import t8.h;

public interface k0 extends e0 {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    List getContextReceiverParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    k0 getDispatchReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    k0 getExtensionReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    b getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    Collection getOverriddenDescriptors();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    L getReturnType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    L getType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    List getTypeParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    Object getUserData(a arg1);

    h getValue();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    List getValueParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    boolean hasSynthesizedParameterNames();

    k0 substitute(O0 arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0
    n substitute(O0 arg1);
}

