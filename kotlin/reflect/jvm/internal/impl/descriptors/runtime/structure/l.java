package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import T7.a;
import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.d;

public abstract class l {
    public static final g findAnnotation(Annotation[] arr_annotation, d d0) {
        A.checkNotNullParameter(arr_annotation, "<this>");
        A.checkNotNullParameter(d0, "fqName");
        for(int v = 0; v < arr_annotation.length; ++v) {
            Annotation annotation0 = arr_annotation[v];
            if(A.areEqual(ReflectClassUtilKt.getClassId(a.getJavaClass(a.getAnnotationClass(annotation0))).asSingleFqName(), d0)) {
                return annotation0 == null ? null : new g(annotation0);
            }
        }
        return null;
    }

    public static final List getAnnotations(Annotation[] arr_annotation) {
        A.checkNotNullParameter(arr_annotation, "<this>");
        List list0 = new ArrayList(arr_annotation.length);
        for(int v = 0; v < arr_annotation.length; ++v) {
            list0.add(new g(arr_annotation[v]));
        }
        return list0;
    }
}

