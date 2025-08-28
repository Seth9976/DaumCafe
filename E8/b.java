package e8;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.o0;
import kotlin.reflect.jvm.internal.impl.descriptors.q0;

public final class b implements o0 {
    public final Annotation a;

    public b(Annotation annotation0) {
        A.checkNotNullParameter(annotation0, "annotation");
        super();
        this.a = annotation0;
    }

    public final Annotation getAnnotation() {
        return this.a;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.o0
    public q0 getContainingFile() {
        A.checkNotNullExpressionValue(q0.NO_SOURCE_FILE, "NO_SOURCE_FILE");
        return q0.NO_SOURCE_FILE;
    }
}

