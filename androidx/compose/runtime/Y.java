package androidx.compose.runtime;

import androidx.compose.runtime.tooling.d;
import kotlin.jvm.internal.A;

public final class y implements d {
    public final z a;

    public y(z z0) {
        super();
        this.a = z0;
    }

    @Override  // androidx.compose.runtime.tooling.d
    public void dispose() {
        Object object0 = z.access$getLock$p(this.a);
        z z0 = this.a;
        __monitor_enter(object0);
        try {
            z0.getObserverHolder$runtime_release().getObserver();
            if(A.areEqual(null, null)) {
                z0.getObserverHolder$runtime_release().setObserver(null);
                z0.getObserverHolder$runtime_release().setRoot(false);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

