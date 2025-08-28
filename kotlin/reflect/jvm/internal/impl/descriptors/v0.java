package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.types.T;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.x0;
import x8.m;

public interface v0 extends h, m {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h
    Object accept(o arg1, Object arg2);

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h
    i getAnnotations();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h
    kotlin.reflect.jvm.internal.impl.descriptors.m getContainingDeclaration();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h
    T getDefaultType();

    int getIndex();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h
    kotlin.reflect.jvm.internal.impl.name.i getName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h
    h getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h
    kotlin.reflect.jvm.internal.impl.descriptors.m getOriginal();

    v0 getOriginal();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h
    o0 getSource();

    E getStorageManager();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.h
    x0 getTypeConstructor();

    List getUpperBounds();

    Variance getVariance();

    boolean isCapturedFromOuterDeclaration();

    boolean isReified();
}

