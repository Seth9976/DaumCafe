package z5;

import com.google.common.util.concurrent.e;
import com.google.common.util.concurrent.j;
import com.google.common.util.concurrent.r;

public abstract class b {
    public static Throwable tryInternalFastPathGetFailure(a a0) {
        ((r)a0).getClass();
        if(((r)a0) instanceof j) {
            Object object0 = ((r)a0).b;
            return object0 instanceof e ? ((e)object0).a : null;
        }
        return null;
    }
}

