package kotlinx.collections.immutable.implementations.immutableMap;

import V7.a;
import java.util.Map.Entry;
import kotlin.jvm.internal.A;

public class b implements a, Map.Entry {
    public final Object b;
    public final Object c;

    public b(Object object0, Object object1) {
        super();
        this.b = object0;
        this.c = object1;
    }

    // 去混淆评级： 低(20)
    @Override
    public boolean equals(Object object0) {
        Map.Entry map$Entry0 = object0 instanceof Map.Entry ? ((Map.Entry)object0) : null;
        return map$Entry0 != null && A.areEqual(map$Entry0.getKey(), this.getKey()) && A.areEqual(map$Entry0.getValue(), this.getValue());
    }

    @Override
    public Object getKey() {
        return this.b;
    }

    @Override
    public Object getValue() {
        return this.c;
    }

    @Override
    public int hashCode() {
        Object object0 = this.getKey();
        int v = 0;
        int v1 = object0 == null ? 0 : object0.hashCode();
        Object object1 = this.getValue();
        if(object1 != null) {
            v = object1.hashCode();
        }
        return v1 ^ v;
    }

    @Override
    public Object setValue(Object object0) {
        throw new UnsupportedOperationException("Operation is not supported for read-only collection");
    }

    @Override
    public String toString() {
        return this.getKey() + '=' + this.getValue();
    }
}

