package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.a;
import i8.d;
import java.lang.reflect.AnnotatedElement;
import java.util.Collection;
import java.util.List;

public interface k extends d {
    @Override  // i8.d
    a findAnnotation(kotlin.reflect.jvm.internal.impl.name.d arg1);

    g findAnnotation(kotlin.reflect.jvm.internal.impl.name.d arg1);

    @Override  // i8.d
    Collection getAnnotations();

    List getAnnotations();

    AnnotatedElement getElement();

    @Override  // i8.d
    boolean isDeprecatedInJavaDoc();
}

