package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.types.O0;

public interface i0 extends g0 {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    c copy(m arg1, Modality arg2, G arg3, CallableMemberDescriptor.Kind arg4, boolean arg5);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    List getContextReceiverParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    h0 getCorrespondingProperty();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    k0 getDispatchReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    k0 getExtensionReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    L getInitialSignatureDescriptor();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    CallableMemberDescriptor.Kind getKind();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    Modality getModality();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    L getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    b getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    c getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    Collection getOverriddenDescriptors();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    kotlin.reflect.jvm.internal.impl.types.L getReturnType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    List getTypeParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    Object getUserData(a arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    List getValueParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean hasSynthesizedParameterNames();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean isActual();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean isDefault();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean isExpect();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean isExternal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean isHiddenForResolutionEverywhereBesideSupercalls();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean isHiddenToOvercomeSignatureClash();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean isInfix();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean isInline();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean isOperator();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean isSuspend();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    boolean isTailrec();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    K newCopyBuilder();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    void setOverriddenDescriptors(Collection arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    L substitute(O0 arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.g0
    n substitute(O0 arg1);
}

