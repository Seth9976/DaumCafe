package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import kotlin.reflect.jvm.internal.impl.descriptors.G;
import kotlin.reflect.jvm.internal.impl.descriptors.I;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.O;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.descriptors.m;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.o;
import kotlin.reflect.jvm.internal.impl.protobuf.E;
import m8.l;

public interface g extends I, O, a {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.I, kotlin.reflect.jvm.internal.impl.descriptors.O, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.I, kotlin.reflect.jvm.internal.impl.descriptors.O, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a
    i getAnnotations();

    f getContainerSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.I, kotlin.reflect.jvm.internal.impl.descriptors.O, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a
    m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a
    Modality getModality();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.I, kotlin.reflect.jvm.internal.impl.descriptors.O, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a
    kotlin.reflect.jvm.internal.impl.name.i getName();

    m8.g getNameResolver();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.I, kotlin.reflect.jvm.internal.impl.descriptors.O, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a
    m getOriginal();

    E getProto();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a
    o0 getSource();

    l getTypeTable();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a
    G getVisibility();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a
    boolean isActual();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a
    boolean isExpect();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.O, kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.a
    boolean isExternal();
}

