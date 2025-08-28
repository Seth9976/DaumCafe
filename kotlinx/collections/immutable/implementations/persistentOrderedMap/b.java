package kotlinx.collections.immutable.implementations.persistentOrderedMap;

import V7.f;
import java.util.Map;
import kotlin.jvm.internal.A;

public final class b extends kotlinx.collections.immutable.implementations.immutableMap.b implements f {
    public final Map d;
    public a e;

    public b(Map map0, Object object0, a a0) {
        A.checkNotNullParameter(map0, "mutableMap");
        A.checkNotNullParameter(a0, "links");
        super(object0, a0.getValue());
        this.d = map0;
        this.e = a0;
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableMap.b
    public Object getValue() {
        return this.e.getValue();
    }

    @Override  // kotlinx.collections.immutable.implementations.immutableMap.b
    public Object setValue(Object object0) {
        Object object1 = this.e.getValue();
        this.e = this.e.withValue(object0);
        this.d.put(this.getKey(), this.e);
        return object1;
    }
}

