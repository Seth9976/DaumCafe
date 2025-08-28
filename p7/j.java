package p7;

import net.daum.android.cafe.n0;
import r7.b;

public final class j implements b {
    public volatile Object b;
    public final Object c;
    public final k d;

    public j(k k0) {
        super();
        this.c = new Object();
        this.d = k0;
    }

    @Override  // r7.b
    public Object generatedComponent() {
        if(this.b == null) {
            Object object0 = this.c;
            __monitor_enter(object0);
            try {
                if(this.b == null) {
                    this.b = ((n0)this.d).get();
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
        }
        return this.b;
    }
}

