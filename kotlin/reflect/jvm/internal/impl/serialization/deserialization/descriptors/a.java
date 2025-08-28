package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.O;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;

public interface a extends O {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O
    Modality getModality();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O
    m getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O
    boolean isActual();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O
    boolean isExpect();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O
    boolean isExternal();
}

