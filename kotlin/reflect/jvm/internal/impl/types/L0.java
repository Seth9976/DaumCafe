package kotlin.reflect.jvm.internal.impl.types;

import U7.l;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.s;
import kotlin.reflect.jvm.internal.impl.util.TypeRegistry;

public final class l0 extends TypeRegistry {
    public l0(s s0) {
        super();
    }

    public static final Collection access$getIndices(l0 l00) {
        Collection collection0 = l00.a.values();
        A.checkNotNullExpressionValue(collection0, "idPerType.values");
        return collection0;
    }

    public final m0 create(List list0) {
        A.checkNotNullParameter(list0, "attributes");
        return list0.isEmpty() ? this.getEmpty() : new m0(list0, null);
    }

    @Override  // kotlin.reflect.jvm.internal.impl.util.TypeRegistry
    public int customComputeIfAbsent(ConcurrentHashMap concurrentHashMap0, String s, l l0) {
        int v;
        A.checkNotNullParameter(concurrentHashMap0, "<this>");
        A.checkNotNullParameter(s, "key");
        A.checkNotNullParameter(l0, "compute");
        Integer integer0 = (Integer)concurrentHashMap0.get(s);
        if(integer0 == null) {
            __monitor_enter(concurrentHashMap0);
            try {
                Integer integer1 = (Integer)concurrentHashMap0.get(s);
                if(integer1 == null) {
                    Object object0 = l0.invoke(s);
                    concurrentHashMap0.putIfAbsent(s, ((Number)object0).intValue());
                    integer1 = (Integer)object0;
                }
                A.checkNotNullExpressionValue(integer1, "this[key] ?: compute(key…is.putIfAbsent(key, it) }");
                v = integer1.intValue();
            }
            catch(Throwable throwable0) {
                __monitor_exit(concurrentHashMap0);
                throw throwable0;
            }
            __monitor_exit(concurrentHashMap0);
            return v;
        }
        return (int)integer0;
    }

    public final m0 getEmpty() {
        return m0.access$getEmpty$cp();
    }
}

