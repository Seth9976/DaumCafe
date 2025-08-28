package kotlinx.collections.immutable.implementations.immutableMap;

import V7.f;
import kotlin.jvm.internal.A;

public final class c extends b implements f {
    public final h d;
    public Object e;

    public c(h h0, Object object0, Object object1) {
        A.checkNotNullParameter(h0, "parentIterator");
        super(object0, object1);
        this.d = h0;
        this.e = object1;
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableMap.b
    public Object getValue() {
        return this.e;
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableMap.b
    public Object setValue(Object object0) {
        this.setValue(object0);
        this.d.setValue(this.getKey(), object0);
        return this.getValue();
    }

    public void setValue(Object object0) {
        this.e = object0;
    }
}

