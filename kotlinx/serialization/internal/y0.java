package kotlinx.serialization.internal;

import J8.h;
import J8.j;
import J8.l;
import java.util.Iterator;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;

public abstract class y0 extends s {
    public final x0 b;

    public y0(b b0) {
        A.checkNotNullParameter(b0, "primitiveSerializer");
        super(b0, null);
        this.b = new x0(b0.getDescriptor());
    }

    @Override  // kotlinx.serialization.internal.a
    public Object builder() {
        return (w0)this.toBuilder(this.empty());
    }

    @Override  // kotlinx.serialization.internal.a
    public int builderSize(Object object0) {
        A.checkNotNullParameter(((w0)object0), "<this>");
        return ((w0)object0).getPosition$kotlinx_serialization_core();
    }

    @Override  // kotlinx.serialization.internal.a
    public void checkCapacity(Object object0, int v) {
        A.checkNotNullParameter(((w0)object0), "<this>");
        ((w0)object0).ensureCapacity$kotlinx_serialization_core(v);
    }

    @Override  // kotlinx.serialization.internal.a
    public final Iterator collectionIterator(Object object0) {
        throw new IllegalStateException("This method lead to boxing and must not be used, use writeContents instead");
    }

    @Override  // kotlinx.serialization.internal.a
    public final Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return this.merge(j0, null);
    }

    public abstract Object empty();

    @Override  // kotlinx.serialization.internal.s
    public final r getDescriptor() {
        return this.b;
    }

    @Override  // kotlinx.serialization.internal.s
    public void insert(Object object0, int v, Object object1) {
        A.checkNotNullParameter(((w0)object0), "<this>");
        throw new IllegalStateException("This method lead to boxing and must not be used, use Builder.append instead");
    }

    @Override  // kotlinx.serialization.internal.s
    public final void serialize(l l0, Object object0) {
        A.checkNotNullParameter(l0, "encoder");
        int v = this.collectionSize(object0);
        h h0 = l0.beginCollection(this.b, v);
        this.writeContent(h0, object0, v);
        h0.endStructure(this.b);
    }

    @Override  // kotlinx.serialization.internal.a
    public Object toResult(Object object0) {
        A.checkNotNullParameter(((w0)object0), "<this>");
        return ((w0)object0).build$kotlinx_serialization_core();
    }

    public abstract void writeContent(h arg1, Object arg2, int arg3);
}

