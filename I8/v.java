package i8;

import java.util.Collection;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.name.d;

public interface v extends x {
    @Override  // i8.x
    a findAnnotation(d arg1);

    @Override  // i8.x
    Collection getAnnotations();

    PrimitiveType getType();

    @Override  // i8.x
    boolean isDeprecatedInJavaDoc();
}

