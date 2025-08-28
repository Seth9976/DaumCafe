package A;

import U7.a;
import kotlin.jvm.internal.A;

public final class b {
    public b() {
        super();
    }

    public final Object synchronizedImpl(a a0) {
        Object object0;
        A.checkNotNullParameter(a0, "block");
        __monitor_enter(this);
        try {
            object0 = a0.invoke();
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
        __monitor_exit(this);
        return object0;
    }
}

