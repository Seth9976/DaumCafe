package t8;

import kotlin.jvm.internal.A;
import kotlin.reflect.jvm.internal.impl.descriptors.f;
import kotlin.reflect.jvm.internal.impl.types.L;
import kotlin.reflect.jvm.internal.impl.types.T;

public final class e implements g, i {
    public final f a;

    public e(f f0, e e0) {
        A.checkNotNullParameter(f0, "classDescriptor");
        super();
        this.a = f0;
    }

    @Override
    public boolean equals(Object object0) {
        f f0 = null;
        e e0 = object0 instanceof e ? ((e)object0) : null;
        if(e0 != null) {
            f0 = e0.a;
        }
        return A.areEqual(this.a, f0);
    }

    @Override  // t8.i
    public final f getClassDescriptor() {
        return this.a;
    }

    @Override  // t8.g, t8.i
    public L getType() {
        return this.getType();
    }

    public T getType() {
        T t0 = this.a.getDefaultType();
        A.checkNotNullExpressionValue(t0, "classDescriptor.defaultType");
        return t0;
    }

    @Override
    public int hashCode() {
        return this.a.hashCode();
    }

    @Override
    public String toString() {
        return "Class{" + this.getType() + '}';
    }
}

