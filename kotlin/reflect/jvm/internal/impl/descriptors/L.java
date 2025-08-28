package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.types.O0;

public interface l extends L {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    c copy(m arg1, Modality arg2, G arg3, CallableMemberDescriptor.Kind arg4, boolean arg5);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    i getAnnotations();

    f getConstructedClass();

    kotlin.reflect.jvm.internal.impl.descriptors.i getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    List getContextReceiverParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    k0 getDispatchReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    k0 getExtensionReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    L getInitialSignatureDescriptor();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    CallableMemberDescriptor.Kind getKind();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    Modality getModality();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    L getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    b getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    c getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    Collection getOverriddenDescriptors();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    kotlin.reflect.jvm.internal.impl.types.L getReturnType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    List getTypeParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    Object getUserData(a arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    List getValueParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    boolean hasSynthesizedParameterNames();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    boolean isActual();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    boolean isExpect();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    boolean isExternal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    boolean isHiddenForResolutionEverywhereBesideSupercalls();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    boolean isHiddenToOvercomeSignatureClash();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    boolean isInfix();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    boolean isInline();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    boolean isOperator();

    boolean isPrimary();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    boolean isSuspend();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    boolean isTailrec();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    K newCopyBuilder();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    void setOverriddenDescriptors(Collection arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    L substitute(O0 arg1);

    l substitute(O0 arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.L
    n substitute(O0 arg1);
}

