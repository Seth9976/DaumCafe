package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.K;
import kotlin.reflect.jvm.internal.impl.descriptors.L;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.l;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.n;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.types.O0;

public interface d0 extends l {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    c copy(m arg1, Modality arg2, G arg3, CallableMemberDescriptor.Kind arg4, boolean arg5);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    f getConstructedClass();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    kotlin.reflect.jvm.internal.impl.descriptors.i getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    List getContextReceiverParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    k0 getDispatchReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    k0 getExtensionReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    L getInitialSignatureDescriptor();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    CallableMemberDescriptor.Kind getKind();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    Modality getModality();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    L getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    b getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    c getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    Collection getOverriddenDescriptors();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    kotlin.reflect.jvm.internal.impl.types.L getReturnType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    List getTypeParameters();

    e getUnderlyingConstructorDescriptor();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    Object getUserData(a arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    List getValueParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean hasSynthesizedParameterNames();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean isActual();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean isExpect();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean isExternal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean isHiddenForResolutionEverywhereBesideSupercalls();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean isHiddenToOvercomeSignatureClash();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean isInfix();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean isInline();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean isOperator();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean isPrimary();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean isSuspend();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    boolean isTailrec();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    K newCopyBuilder();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    void setOverriddenDescriptors(Collection arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    L substitute(O0 arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    l substitute(O0 arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.l
    n substitute(O0 arg1);
}

