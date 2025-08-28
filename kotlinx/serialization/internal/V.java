package kotlinx.serialization.internal;

import T7.a;
import U7.p;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.reflect.d;
import kotlinx.serialization.b;

public final class v implements q0 {
    public final p a;
    public final ConcurrentHashMap b;

    public v(p p0) {
        A.checkNotNullParameter(p0, "compute");
        super();
        this.a = p0;
        this.b = new ConcurrentHashMap();
    }

    @Override  // kotlinx.serialization.internal.q0
    public Object get-gIAlu-s(d d0, List list0) {
        Object object4;
        A.checkNotNullParameter(d0, "key");
        A.checkNotNullParameter(list0, "types");
        ConcurrentHashMap concurrentHashMap0 = this.b;
        Class class0 = a.getJavaClass(d0);
        Object object0 = concurrentHashMap0.get(class0);
        if(object0 == null) {
            object0 = new p0();
            Object object1 = concurrentHashMap0.putIfAbsent(class0, object0);
            if(object1 != null) {
                object0 = object1;
            }
        }
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object2: list0) {
            arrayList0.add(new U(((kotlin.reflect.A)object2)));
        }
        ConcurrentHashMap concurrentHashMap1 = ((p0)object0).a;
        Object object3 = concurrentHashMap1.get(arrayList0);
        if(object3 == null) {
            try {
                object4 = Result.constructor-impl(((b)this.a.invoke(d0, list0)));
            }
            catch(Throwable throwable0) {
                object4 = Result.constructor-impl(r.createFailure(throwable0));
            }
            Result result0 = Result.box-impl(object4);
            Object object5 = concurrentHashMap1.putIfAbsent(arrayList0, result0);
            object3 = object5 == null ? result0 : object5;
        }
        A.checkNotNullExpressionValue(object3, "getOrPut(...)");
        return ((Result)object3).unbox-impl();
    }
}

