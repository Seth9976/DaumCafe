package kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors;

import U7.a;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.d;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.h;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.i;
import kotlin.reflect.jvm.internal.impl.storage.D;
import kotlin.reflect.jvm.internal.impl.storage.E;
import kotlin.reflect.jvm.internal.impl.storage.v;
import kotlin.reflect.jvm.internal.impl.storage.y;
import kotlin.reflect.z;

public class b implements i {
    public final y b;
    public static final z[] c;

    static {
        b.c = new z[]{G.property1(new PropertyReference1Impl(G.getOrCreateKotlinClass(b.class), "annotations", "getAnnotations()Ljava/util/List;"))};
    }

    public b(E e0, a a0) {
        A.checkNotNullParameter(e0, "storageManager");
        A.checkNotNullParameter(a0, "compute");
        super();
        this.b = ((v)e0).createLazyValue(a0);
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
        return ((List)D.getValue(this.b, this, b.c[0])).isEmpty();
    }

    @Override
    public Iterator iterator() {
        return ((List)D.getValue(this.b, this, b.c[0])).iterator();
    }
}

