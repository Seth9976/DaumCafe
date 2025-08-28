package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.resolve.constants.g;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;

public interface h0 extends C0, c {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    c copy(m arg1, Modality arg2, G arg3, CallableMemberDescriptor.Kind arg4, boolean arg5);

    List getAccessors();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    i getAnnotations();

    J getBackingField();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.C0
    g getCompileTimeInitializer();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    List getContextReceiverParameters();

    J getDelegateField();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    k0 getDispatchReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    k0 getExtensionReceiverParameter();

    i0 getGetter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    CallableMemberDescriptor.Kind getKind();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    Modality getModality();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    b getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    c getOriginal();

    h0 getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    Collection getOverriddenDescriptors();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    L getReturnType();

    j0 getSetter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.C0
    L getType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    List getTypeParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    Object getUserData(a arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    List getValueParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    boolean hasSynthesizedParameterNames();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    boolean isActual();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.C0
    boolean isConst();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.C0
    boolean isDelegated();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    boolean isExpect();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    boolean isExternal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.C0
    boolean isLateInit();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.C0
    boolean isVar();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    void setOverriddenDescriptors(Collection arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.C0
    B0 substitute(O0 arg1);

    h0 substitute(O0 arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.descriptors.C0
    n substitute(O0 arg1);
}

