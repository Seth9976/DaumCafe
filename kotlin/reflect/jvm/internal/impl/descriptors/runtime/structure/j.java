package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import i8.a;
import i8.c;
import java.lang.annotation.Annotation;
import kotlin.jvm.internal.A;

public final class j extends i implements c {
    public final Annotation b;

    public j(kotlin.reflect.jvm.internal.impl.name.i i0, Annotation annotation0) {
        A.checkNotNullParameter(annotation0, "annotation");
        super(i0, null);
        this.b = annotation0;
    }

    @Override  // i8.c
    public a getAnnotation() {
        return new g(this.b);
    }
}

