package kotlin.reflect.jvm.internal;

import U7.l;
import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;

public abstract class b {
    static {
        Object object0;
        try {
            object0 = Result.constructor-impl(Class.forName("java.lang.ClassValue"));
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isSuccess-impl(object0)) {
            Class class0 = (Class)object0;
            object0 = Boolean.TRUE;
        }
        Object object1 = object0;
        if(Result.isFailure-impl(object1)) {
            object1 = Boolean.FALSE;
        }
        ((Boolean)object1).getClass();
    }

    public static final a createCache(l l0) {
        A.checkNotNullParameter(l0, "compute");
        return new d(l0);
    }
}

