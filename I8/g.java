package i8;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.N0;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.d;

public interface g extends i, s, z {
    @Override  // i8.i
    a findAnnotation(d arg1);

    @Override  // i8.i
    Collection getAnnotations();

    Collection getConstructors();

    Collection getFields();

    d getFqName();

    Collection getInnerClassNames();

    LightClassOriginKind getLightClassOriginKind();

    Collection getMethods();

    @Override  // i8.i
    kotlin.reflect.jvm.internal.impl.name.i getName();

    g getOuterClass();

    Collection getPermittedTypes();

    Collection getRecordComponents();

    Collection getSupertypes();

    @Override  // i8.z
    List getTypeParameters();

    @Override  // i8.s
    N0 getVisibility();

    boolean hasDefaultConstructor();

    @Override  // i8.s
    boolean isAbstract();

    boolean isAnnotationType();

    @Override  // i8.i
    boolean isDeprecatedInJavaDoc();

    boolean isEnum();

    @Override  // i8.s
    boolean isFinal();

    boolean isInterface();

    boolean isRecord();

    boolean isSealed();

    @Override  // i8.s
    boolean isStatic();
}

