package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.a;
import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.c;
import kotlin.reflect.jvm.internal.impl.name.i;

public final class g extends r implements a {
    public final Annotation a;

    public g(Annotation annotation0) {
        A.checkNotNullParameter(annotation0, "annotation");
        super();
        this.a = annotation0;
    }

    @Override
    public boolean equals(Object object0) {
        return object0 instanceof g && this.a == ((g)object0).a;
    }

    public final Annotation getAnnotation() {
        return this.a;
    }

    @Override  // i8.a
    public Collection getArguments() {
        Annotation annotation0 = this.a;
        Method[] arr_method = T7.a.getJavaClass(T7.a.getAnnotationClass(annotation0)).getDeclaredMethods();
        A.checkNotNullExpressionValue(arr_method, "annotation.annotationClass.java.declaredMethods");
        Collection collection0 = new ArrayList(arr_method.length);
        for(int v = 0; v < arr_method.length; ++v) {
            Method method0 = arr_method[v];
            Object object0 = method0.invoke(annotation0, null);
            A.checkNotNullExpressionValue(object0, "method.invoke(annotation)");
            i i0 = i.identifier(method0.getName());
            collection0.add(kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.i.Factory.create(object0, i0));
        }
        return collection0;
    }

    @Override  // i8.a
    public c getClassId() {
        return ReflectClassUtilKt.getClassId(T7.a.getJavaClass(T7.a.getAnnotationClass(this.a)));
    }

    @Override
    public int hashCode() {
        return System.identityHashCode(this.a);
    }

    @Override  // i8.a
    public boolean isFreshlySupportedTypeUseAnnotation() {
        return false;
    }

    @Override  // i8.a
    public boolean isIdeExternalAnnotation() {
        return false;
    }

    @Override  // i8.a
    public i8.g resolve() {
        return this.resolve();
    }

    public ReflectJavaClass resolve() {
        return new ReflectJavaClass(T7.a.getJavaClass(T7.a.getAnnotationClass(this.a)));
    }

    @Override
    public String toString() {
        return g.class.getName() + ": " + this.a;
    }
}

