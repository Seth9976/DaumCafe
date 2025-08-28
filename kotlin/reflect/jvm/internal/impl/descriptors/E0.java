package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;

public interface e0 extends x0 {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    List getContextReceiverParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    k0 getDispatchReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    k0 getExtensionReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    b getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    Collection getOverriddenDescriptors();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    L getReturnType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    L getType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    List getTypeParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    Object getUserData(a arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    List getValueParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    boolean hasSynthesizedParameterNames();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.x0
    n substitute(O0 arg1);
}

