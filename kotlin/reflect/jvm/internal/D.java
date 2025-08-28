package kotlin.reflect.jvm.internal;

import U7.l;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.A;

public final class d extends a {
    public final l a;
    public final ConcurrentHashMap b;

    public d(l l0) {
        A.checkNotNullParameter(l0, "compute");
        super();
        this.a = l0;
        this.b = new ConcurrentHashMap();
    }

    @Override  // kotlin.reflect.jvm.internal.a
    public void clear() {
        this.b.clear();
    }

    @Override  // kotlin.reflect.jvm.internal.a
    public Object get(Class class0) {
        A.checkNotNullParameter(class0, "key");
        ConcurrentHashMap concurrentHashMap0 = this.b;
        Object object0 = concurrentHashMap0.get(class0);
        if(object0 == null) {
            object0 = this.a.invoke(class0);
            Object object1 = concurrentHashMap0.putIfAbsent(class0, object0);
            return object1 == null ? object0 : object1;
        }
        return object0;
    }
}

