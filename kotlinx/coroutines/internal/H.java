package kotlinx.coroutines.internal;

import U7.p;
import java.util.concurrent.atomic.AtomicReference;

public abstract class h {
    public static final Object getValue(AtomicReference atomicReference0) {
        return atomicReference0.get();
    }

    public static void getValue$annotations(AtomicReference atomicReference0) {
    }

    public static final void loop(AtomicReference atomicReference0, p p0) {
        while(true) {
            p0.invoke(atomicReference0, h.getValue(atomicReference0));
        }
    }

    public static final void setValue(AtomicReference atomicReference0, Object object0) {
        atomicReference0.set(object0);
    }
}

