package kotlinx.serialization.internal;

import T7.a;
import U7.l;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import kotlinx.serialization.b;

public final class u implements E0 {
    public final l a;
    public final ConcurrentHashMap b;

    public u(l l0) {
        A.checkNotNullParameter(l0, "compute");
        super();
        this.a = l0;
        this.b = new ConcurrentHashMap();
    }

    @Override  // kotlinx.serialization.internal.E0
    public b get(d d0) {
        A.checkNotNullParameter(d0, "key");
        ConcurrentHashMap concurrentHashMap0 = this.b;
        Class class0 = a.getJavaClass(d0);
        Object object0 = concurrentHashMap0.get(class0);
        if(object0 == null) {
            object0 = new m(((b)this.a.invoke(d0)));
            Object object1 = concurrentHashMap0.putIfAbsent(class0, object0);
            if(object1 != null) {
                object0 = object1;
            }
        }
        return ((m)object0).serializer;
    }
}

