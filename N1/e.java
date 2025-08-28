package n1;

import U7.l;
import androidx.lifecycle.J0;
import java.util.Collection;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.A;
import kotlin.reflect.d;
import o1.i;

public final class e {
    public final LinkedHashMap a;

    public e() {
        super();
        this.a = new LinkedHashMap();
    }

    public final void addInitializer(d d0, l l0) {
        A.checkNotNullParameter(d0, "clazz");
        A.checkNotNullParameter(l0, "initializer");
        LinkedHashMap linkedHashMap0 = this.a;
        if(linkedHashMap0.containsKey(d0)) {
            throw new IllegalArgumentException(("A `initializer` with the same `clazz` has already been added: " + i.getCanonicalName(d0) + '.').toString());
        }
        linkedHashMap0.put(d0, new h(d0, l0));
    }

    public final J0 build() {
        Collection collection0 = this.a.values();
        return o1.h.INSTANCE.createInitializerFactory$lifecycle_viewmodel_release(collection0);
    }
}

