package kotlin.reflect.jvm.internal;

import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.collections.h0;
import kotlin.reflect.A;
import kotlin.reflect.full.e;
import kotlin.reflect.g;
import kotlin.t;

public abstract class c {
    public static final a a;
    public static final a b;
    public static final a c;
    public static final a d;
    public static final a e;

    static {
        c.a = b.createCache(CachesKt.K_CLASS_CACHE.1.INSTANCE);
        c.b = b.createCache(CachesKt.K_PACKAGE_CACHE.1.INSTANCE);
        c.c = b.createCache(CachesKt.CACHE_FOR_BASE_CLASSIFIERS.1.INSTANCE);
        c.d = b.createCache(CachesKt.CACHE_FOR_NULLABLE_BASE_CLASSIFIERS.1.INSTANCE);
        c.e = b.createCache(CachesKt.CACHE_FOR_GENERIC_CLASSIFIERS.1.INSTANCE);
    }

    public static final void clearCaches() {
        c.a.clear();
        c.b.clear();
        c.c.clear();
        c.d.clear();
        c.e.clear();
    }

    public static final A getOrCreateKType(Class class0, List list0, boolean z) {
        kotlin.jvm.internal.A.checkNotNullParameter(class0, "jClass");
        kotlin.jvm.internal.A.checkNotNullParameter(list0, "arguments");
        if(list0.isEmpty()) {
            return z ? ((A)c.d.get(class0)) : ((A)c.c.get(class0));
        }
        ConcurrentHashMap concurrentHashMap0 = (ConcurrentHashMap)c.e.get(class0);
        Pair pair0 = t.to(list0, Boolean.valueOf(z));
        Object object0 = concurrentHashMap0.get(pair0);
        if(object0 == null) {
            A a0 = e.createType(c.getOrCreateKotlinClass(class0), list0, z, h0.emptyList());
            Object object1 = concurrentHashMap0.putIfAbsent(pair0, a0);
            object0 = object1 == null ? a0 : object1;
        }
        kotlin.jvm.internal.A.checkNotNullExpressionValue(object0, "cache.getOrPut(arguments…lable, emptyList())\n    }");
        return (A)object0;
    }

    public static final KClassImpl getOrCreateKotlinClass(Class class0) {
        kotlin.jvm.internal.A.checkNotNullParameter(class0, "jClass");
        Object object0 = c.a.get(class0);
        kotlin.jvm.internal.A.checkNotNull(object0, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (KClassImpl)object0;
    }

    public static final g getOrCreateKotlinPackage(Class class0) {
        kotlin.jvm.internal.A.checkNotNullParameter(class0, "jClass");
        return (g)c.b.get(class0);
    }
}

