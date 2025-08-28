package kotlin.reflect.jvm.internal.impl.descriptors.annotations;

import java.util.Iterator;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.name.d;

public final class f implements i {
    public Void findAnnotation(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.d findAnnotation(d d0) {
        return (kotlin.reflect.jvm.internal.impl.descriptors.annotations.d)this.findAnnotation(d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean hasAnnotation(d d0) {
        return h.hasAnnotation(this, d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean isEmpty() {
        return true;
    }

    @Override
    public Iterator iterator() {
        return h0.emptyList().iterator();
    }

    @Override
    public String toString() {
        return "EMPTY";
    }
}

