package androidx.compose.runtime;

import androidx.compose.runtime.tooling.d;
import kotlin.jvm.internal.A;

public final class d1 implements d {
    public final RecomposeScopeImpl a;

    public d1(RecomposeScopeImpl recomposeScopeImpl0) {
        super();
        this.a = recomposeScopeImpl0;
    }

    @Override  // androidx.compose.runtime.tooling.d
    public void dispose() {
        Object object0 = e1.access$getCallbackLock$p();
        RecomposeScopeImpl recomposeScopeImpl0 = this.a;
        __monitor_enter(object0);
        try {
            RecomposeScopeImpl.access$getObserver$p(recomposeScopeImpl0);
            if(A.areEqual(null, null)) {
                RecomposeScopeImpl.access$setObserver$p(recomposeScopeImpl0, null);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

