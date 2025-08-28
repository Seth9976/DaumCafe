package G5;

import c6.c;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

public final class s implements c {
    public volatile Set a;
    public volatile Set b;

    @Override  // c6.c
    public Object get() {
        return this.get();
    }

    public Set get() {
        if(this.b == null) {
            __monitor_enter(this);
            try {
                if(this.b == null) {
                    this.b = Collections.newSetFromMap(new ConcurrentHashMap());
                    __monitor_enter(this);
                    try {
                        for(Object object0: this.a) {
                            this.b.add(((c)object0).get());
                        }
                        this.a = null;
                        goto label_18;
                    }
                    catch(Throwable throwable1) {
                        __monitor_exit(this);
                        throw throwable1;
                    }
                }
                goto label_19;
            }
            catch(Throwable throwable0) {
                __monitor_exit(this);
                throw throwable0;
            }
        label_18:
            __monitor_exit(this);
        label_19:
            __monitor_exit(this);
        }
        return Collections.unmodifiableSet(this.b);
    }
}

