package kotlinx.serialization.internal;

import U7.a;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlinx.serialization.b;

public final class p0 {
    public final ConcurrentHashMap a;

    public p0() {
        super();
        this.a = new ConcurrentHashMap();
    }

    public final Object computeIfAbsent-gIAlu-s(List list0, a a0) {
        Object object2;
        A.checkNotNullParameter(list0, "types");
        A.checkNotNullParameter(a0, "producer");
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object0: list0) {
            arrayList0.add(new U(((kotlin.reflect.A)object0)));
        }
        ConcurrentHashMap concurrentHashMap0 = this.a;
        Object object1 = concurrentHashMap0.get(arrayList0);
        if(object1 == null) {
            try {
                object2 = Result.constructor-impl(((b)a0.invoke()));
            }
            catch(Throwable throwable0) {
                object2 = Result.constructor-impl(r.createFailure(throwable0));
            }
            Result result0 = Result.box-impl(object2);
            Object object3 = concurrentHashMap0.putIfAbsent(arrayList0, result0);
            object1 = object3 == null ? result0 : object3;
        }
        A.checkNotNullExpressionValue(object1, "getOrPut(...)");
        return ((Result)object1).unbox-impl();
    }
}

