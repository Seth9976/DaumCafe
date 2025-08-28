package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.Iterator;
import kotlin.collections.h0;
import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.h;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.name.d;

public final class c implements i {
    public final d b;

    public c(d d0) {
        A.checkNotNullParameter(d0, "fqNameToMatch");
        super();
        this.b = d0;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public kotlin.reflect.jvm.internal.impl.descriptors.annotations.d findAnnotation(d d0) {
        return this.findAnnotation(d0);
    }

    public b findAnnotation(d d0) {
        A.checkNotNullParameter(d0, "fqName");
        return A.areEqual(d0, this.b) ? b.INSTANCE : null;
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean hasAnnotation(d d0) {
        return h.hasAnnotation(this, d0);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.descriptors.annotations.i
    public boolean isEmpty() {
        return false;
    }

    @Override
    public Iterator iterator() {
        return h0.emptyList().iterator();
    }
}

