package kotlinx.serialization.json.internal;

import kotlin.Result;
import kotlin.jvm.internal.A;
import kotlin.r;
import kotlin.text.M;

public abstract class g {
    public static final int a;

    static {
        Object object0;
        try {
            String s = System.getProperty("kotlinx.serialization.json.pool.size");
            A.checkNotNullExpressionValue(s, "getProperty(...)");
            object0 = Result.constructor-impl(M.toIntOrNull(s));
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        if(Result.isFailure-impl(object0)) {
            object0 = null;
        }
        g.a = ((Integer)object0) == null ? 0x200000 : ((int)(((Integer)object0)));
    }
}

