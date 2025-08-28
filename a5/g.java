package A5;

import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
import t4.c;

public final class g implements c {
    public static final AtomicReference a;

    static {
        g.a = new AtomicReference();
    }

    @Override  // t4.c
    public void onBackgroundStateChanged(boolean z) {
        Object object0 = i.k;
        __monitor_enter(object0);
        try {
            for(Object object1: new ArrayList(i.l.values())) {
                i i0 = (i)object1;
                if(i0.e.get()) {
                    i0.d(z);
                }
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

