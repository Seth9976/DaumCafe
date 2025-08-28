package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.e;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.descriptors.h;
import kotlin.reflect.jvm.internal.impl.descriptors.k0;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.n;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.descriptors.w0;
import kotlin.reflect.jvm.internal.impl.types.K0;
import kotlin.reflect.jvm.internal.impl.types.O0;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.x0;

public interface c extends f {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    f getCompanionObjectDescriptor();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    Collection getConstructors();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    List getContextReceivers();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    List getDeclaredTypeParameters();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    T getDefaultType();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    ClassKind getKind();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    kotlin.reflect.jvm.internal.impl.resolve.scopes.o getMemberScope(K0 arg1);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    Modality getModality();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    f getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    h getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    Collection getSealedSubclasses();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    kotlin.reflect.jvm.internal.impl.resolve.scopes.o getStaticScope();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    k0 getThisAsReceiverParameter();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    x0 getTypeConstructor();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    kotlin.reflect.jvm.internal.impl.resolve.scopes.o getUnsubstitutedInnerClassesScope();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    kotlin.reflect.jvm.internal.impl.resolve.scopes.o getUnsubstitutedMemberScope();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    e getUnsubstitutedPrimaryConstructor();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    w0 getValueClassRepresentation();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    boolean isActual();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    boolean isCompanionObject();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    boolean isData();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    boolean isExpect();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    boolean isExternal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    boolean isFun();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    boolean isInline();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    boolean isInner();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    boolean isValue();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.f
    n substitute(O0 arg1);
}

