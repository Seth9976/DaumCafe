package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.types.L;

public interface h extends d {
    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    Map getAllValueArguments();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    kotlin.reflect.jvm.internal.impl.name.d getFqName();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    o0 getSource();

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.d
    L getType();

    boolean isIdeExternalAnnotation();
}

