package d6;

import com.google.firebase.installations.a;
import e6.b;

public final class d implements b {
    public final a a;

    public d(a a0) {
        super();
        this.a = a0;
    }

    @Override  // e6.b
    public void unregister() {
        a a0 = this.a;
        __monitor_enter(a0);
        try {
            this.a.k.remove(null);
        }
        catch(Throwable throwable0) {
            __monitor_exit(a0);
            throw throwable0;
        }
        __monitor_exit(a0);
    }
}

