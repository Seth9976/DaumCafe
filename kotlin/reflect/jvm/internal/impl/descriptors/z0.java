package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.name.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;

public interface z0 extends B0, e0 {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    Object accept(o arg1, Object arg2);

    z0 copy(b arg1, i arg2, int arg3);

    boolean declaresDefaultValue();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    kotlin.reflect.jvm.internal.impl.descriptors.annotations.i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    g getCompileTimeInitializer();

    b getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    List getContextReceiverParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    k0 getDispatchReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    k0 getExtensionReceiverParameter();

    int getIndex();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    b getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    m getOriginal();

    z0 getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    Collection getOverriddenDescriptors();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    L getReturnType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    L getType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    List getTypeParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    Object getUserData(a arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    List getValueParameters();

    L getVarargElementType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    boolean hasSynthesizedParameterNames();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    boolean isConst();

    boolean isCrossinline();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    boolean isLateInit();

    boolean isNoinline();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    boolean isVar();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.B0
    B0 substitute(O0 arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.e0, kotlin.reflect.jvm.internal.impl.descriptors.B0
    n substitute(O0 arg1);
}

