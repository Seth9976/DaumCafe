package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.c;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.n;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;

public interface a extends c {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    c copy(m arg1, Modality arg2, G arg3, CallableMemberDescriptor.Kind arg4, boolean arg5);

    a enhance(L arg1, List arg2, L arg3, Pair arg4);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    List getContextReceiverParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    k0 getDispatchReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    k0 getExtensionReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    CallableMemberDescriptor.Kind getKind();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    Modality getModality();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    b getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    c getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    Collection getOverriddenDescriptors();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    L getReturnType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    List getTypeParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    Object getUserData(kotlin.reflect.jvm.internal.impl.descriptors.a arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    List getValueParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    boolean hasSynthesizedParameterNames();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    boolean isActual();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    boolean isExpect();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    boolean isExternal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    void setOverriddenDescriptors(Collection arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    n substitute(O0 arg1);
}

