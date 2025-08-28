package kotlinx.serialization.internal;

import T7.a;
import U7.p;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.collections.i0;
import kotlin.jvm.internal.A;
import kotlin.jvm.internal.Lambda;
import kotlin.r;
import kotlin.reflect.d;
import kotlinx.serialization.b;

public final class ClassValueParametrizedCache implements q0 {
    public final p a;
    public final ClassValueReferences b;

    public ClassValueParametrizedCache(p p0) {
        A.checkNotNullParameter(p0, "compute");
        super();
        this.a = p0;
        this.b = new ClassValueReferences();
    }

    @Override  // kotlinx.serialization.internal.q0
    public Object get-gIAlu-s(d d0, List list0) {
        Object object4;
        A.checkNotNullParameter(d0, "key");
        A.checkNotNullParameter(list0, "types");
        Class class0 = a.getJavaClass(d0);
        Object object0 = this.b.get(class0);
        A.checkNotNullExpressionValue(object0, "get(...)");
        Object object1 = ((h0)object0).reference.get();
        if(object1 == null) {
            object1 = ((h0)object0).getOrSetWithLock(new kotlinx.serialization.internal.ClassValueParametrizedCache.get-gIAlu-s..inlined.getOrSet.1());
        }
        ArrayList arrayList0 = new ArrayList(i0.collectionSizeOrDefault(list0, 10));
        for(Object object2: list0) {
            arrayList0.add(new U(((kotlin.reflect.A)object2)));
        }
        ConcurrentHashMap concurrentHashMap0 = p0.access$getSerializers$p(((p0)object1));
        Object object3 = concurrentHashMap0.get(arrayList0);
        if(object3 == null) {
            try {
                object4 = Result.constructor-impl(((b)this.a.invoke(d0, list0)));
            }
            catch(Throwable throwable0) {
                object4 = Result.constructor-impl(r.createFailure(throwable0));
            }
            Result result0 = Result.box-impl(object4);
            Object object5 = concurrentHashMap0.putIfAbsent(arrayList0, result0);
            object3 = object5 == null ? result0 : object5;
        }
        A.checkNotNullExpressionValue(object3, "getOrPut(...)");
        return ((Result)object3).unbox-impl();

        @Metadata(d1 = {"\u0000\u0004\n\u0002\b\u0005\u0010\u0000\u001A\u0002H\u0001\"\u0004\b\u0000\u0010\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"<anonymous>", "T", "invoke", "()Ljava/lang/Object;", "kotlinx/serialization/internal/ClassValueReferences$getOrSet$2"}, k = 3, mv = {1, 9, 0}, xi = 0x30)
        public final class kotlinx.serialization.internal.ClassValueParametrizedCache.get-gIAlu-s..inlined.getOrSet.1 extends Lambda implements U7.a {
            public kotlinx.serialization.internal.ClassValueParametrizedCache.get-gIAlu-s..inlined.getOrSet.1() {
                super(0);
            }

            @Override  // U7.a
            public final Object invoke() {
                return new p0();
            }
        }

    }
}

