package kotlinx.serialization.internal;

import U7.a;
import java.lang.ref.SoftReference;
import kotlin.jvm.internal.A;

public final class h0 {
    public volatile SoftReference reference;

    public h0() {
        super();
        this.reference = new SoftReference(null);
    }

    public final Object getOrSetWithLock(a a0) {
        Object object1;
        Object object0;
        __monitor_enter(this);
        try {
            A.checkNotNullParameter(a0, "factory");
            object0 = this.reference.get();
            if(object0 == null) {
                object1 = a0.invoke();
                this.reference = new SoftReference(object1);
                goto label_10;
            }
            goto label_12;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_10:
        __monitor_exit(this);
        return object1;
    label_12:
        __monitor_exit(this);
        return object0;
    }
}

