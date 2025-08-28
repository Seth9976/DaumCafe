package kotlinx.serialization.internal;

import J8.f;
import J8.j;
import J8.l;
import java.util.Iterator;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;

public abstract class a implements b {
    public a(s s0) {
        super();
    }

    public abstract Object builder();

    public abstract int builderSize(Object arg1);

    public abstract void checkCapacity(Object arg1, int arg2);

    public abstract Iterator collectionIterator(Object arg1);

    public abstract int collectionSize(Object arg1);

    @Override  // kotlinx.serialization.b
    public Object deserialize(j j0) {
        A.checkNotNullParameter(j0, "decoder");
        return this.merge(j0, null);
    }

    @Override  // kotlinx.serialization.b
    public abstract r getDescriptor();

    public final Object merge(j j0, Object object0) {
        Object object1;
        A.checkNotNullParameter(j0, "decoder");
        if(object0 == null) {
            object1 = this.builder();
        }
        else {
            object1 = this.toBuilder(object0);
            if(object1 == null) {
                object1 = this.builder();
            }
        }
        int v = this.builderSize(object1);
        f f0 = j0.beginStructure(this.getDescriptor());
        if(f0.decodeSequentially()) {
            int v1 = f0.decodeCollectionSize(this.getDescriptor());
            this.checkCapacity(object1, v1);
            this.readAll(f0, object1, v, v1);
        }
        else {
            int v2;
            while((v2 = f0.decodeElementIndex(this.getDescriptor())) != -1) {
                a.readElement$default(this, f0, v + v2, object1, false, 8, null);
            }
        }
        f0.endStructure(this.getDescriptor());
        return this.toResult(object1);
    }

    public abstract void readAll(f arg1, Object arg2, int arg3, int arg4);

    public abstract void readElement(f arg1, int arg2, Object arg3, boolean arg4);

    public static void readElement$default(a a0, f f0, int v, Object object0, boolean z, int v1, Object object1) {
        if(object1 != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: readElement");
        }
        if((v1 & 8) != 0) {
            z = true;
        }
        a0.readElement(f0, v, object0, z);
    }

    @Override  // kotlinx.serialization.b
    public abstract void serialize(l arg1, Object arg2);

    public abstract Object toBuilder(Object arg1);

    public abstract Object toResult(Object arg1);
}

