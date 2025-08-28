package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.A;

public final class j implements i {
    public final List b;

    public j(List list0) {
        A.checkNotNullParameter(list0, "annotations");
        super();
        this.b = list0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public d findAnnotation(kotlin.reflect.jvm.internal.impl.name.d d0) {
        return h.findAnnotation(this, d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean hasAnnotation(kotlin.reflect.jvm.internal.impl.name.d d0) {
        return h.hasAnnotation(this, d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean isEmpty() {
        return this.b.isEmpty();
    }

    @Override
    public Iterator iterator() {
        return this.b.iterator();
    }

    @Override
    public String toString() {
        return this.b.toString();
    }
}

