package kotlinx.serialization.json.internal;

import U7.a;
import java.util.Map;
import kotlin.jvm.internal.A;
import kotlinx.serialization.descriptors.r;

public final class s {
    public final Map a;

    public s() {
        super();
        this.a = q.createMapForCache(16);
    }

    public final Object get(r r0, kotlinx.serialization.json.internal.r r1) {
        A.checkNotNullParameter(r0, "descriptor");
        A.checkNotNullParameter(r1, "key");
        Map map0 = (Map)this.a.get(r0);
        Object object0 = map0 == null ? null : map0.get(r1);
        return object0 == null ? null : object0;
    }

    public final Object getOrPut(r r0, kotlinx.serialization.json.internal.r r1, a a0) {
        A.checkNotNullParameter(r0, "descriptor");
        A.checkNotNullParameter(r1, "key");
        A.checkNotNullParameter(a0, "defaultValue");
        Object object0 = this.get(r0, r1);
        if(object0 != null) {
            return object0;
        }
        Object object1 = a0.invoke();
        this.set(r0, r1, object1);
        return object1;
    }

    public final void set(r r0, kotlinx.serialization.json.internal.r r1, Object object0) {
        A.checkNotNullParameter(r0, "descriptor");
        A.checkNotNullParameter(r1, "key");
        A.checkNotNullParameter(object0, "value");
        Map map0 = this.a;
        Object object1 = map0.get(r0);
        if(object1 == null) {
            object1 = q.createMapForCache(2);
            map0.put(r0, object1);
        }
        ((Map)object1).put(r1, object0);
    }
}

