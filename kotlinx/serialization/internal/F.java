package kotlinx.serialization.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.A;
import kotlinx.serialization.b;
import kotlinx.serialization.descriptors.r;

public final class f extends t {
    public final e b;

    public f(b b0) {
        A.checkNotNullParameter(b0, "element");
        super(b0);
        this.b = new e(b0.getDescriptor());
    }

    @Override  // kotlinx.serialization.internal.a
    public Object builder() {
        return new ArrayList();
    }

    @Override  // kotlinx.serialization.internal.a
    public int builderSize(Object object0) {
        A.checkNotNullParameter(((ArrayList)object0), "<this>");
        return ((ArrayList)object0).size();
    }

    @Override  // kotlinx.serialization.internal.a
    public void checkCapacity(Object object0, int v) {
        A.checkNotNullParameter(((ArrayList)object0), "<this>");
        ((ArrayList)object0).ensureCapacity(v);
    }

    @Override  // kotlinx.serialization.internal.s
    public r getDescriptor() {
        return this.b;
    }

    @Override  // kotlinx.serialization.internal.s
    public void insert(Object object0, int v, Object object1) {
        A.checkNotNullParameter(((ArrayList)object0), "<this>");
        ((ArrayList)object0).add(v, object1);
    }

    @Override  // kotlinx.serialization.internal.a
    public Object toBuilder(Object object0) {
        A.checkNotNullParameter(((List)object0), "<this>");
        Object object1 = ((List)object0) instanceof ArrayList ? ((ArrayList)(((List)object0))) : null;
        return object1 == null ? new ArrayList(((List)object0)) : object1;
    }

    @Override  // kotlinx.serialization.internal.a
    public Object toResult(Object object0) {
        A.checkNotNullParameter(((ArrayList)object0), "<this>");
        return (ArrayList)object0;
    }
}

