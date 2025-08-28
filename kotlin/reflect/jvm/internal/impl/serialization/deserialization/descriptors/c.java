package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor.Kind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.a;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.b;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.n;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.O0;
import m8.l;

public interface c extends kotlin.reflect.jvm.internal.impl.descriptors.c, g {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    kotlin.reflect.jvm.internal.impl.descriptors.c copy(m arg1, Modality arg2, G arg3, CallableMemberDescriptor.Kind arg4, boolean arg5);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    f getContainerSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    List getContextReceiverParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    k0 getDispatchReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    k0 getExtensionReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    CallableMemberDescriptor.Kind getKind();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    Modality getModality();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    m8.g getNameResolver();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    b getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    kotlin.reflect.jvm.internal.impl.descriptors.c getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    Collection getOverriddenDescriptors();

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    E getProto();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    L getReturnType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    List getTypeParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    l getTypeTable();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    Object getUserData(a arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    List getValueParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    boolean hasSynthesizedParameterNames();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    boolean isActual();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    boolean isExpect();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.g
    boolean isExternal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    void setOverriddenDescriptors(Collection arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.c
    n substitute(O0 arg1);
}

