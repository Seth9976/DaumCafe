package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;

public interface x0 extends b {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    List getContextReceiverParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    k0 getDispatchReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    k0 getExtensionReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    b getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    Collection getOverriddenDescriptors();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    L getReturnType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    o0 getSource();

    L getType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    List getTypeParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    Object getUserData(a arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    List getValueParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    boolean hasSynthesizedParameterNames();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.b
    n substitute(O0 arg1);
}

