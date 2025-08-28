package kotlinx.coroutines;

import kotlin.Result;
import kotlin.r;

public final class i1 extends S0 {
    public final s e;

    public i1(s s0) {
        super();
        this.e = s0;
    }

    @Override  // kotlinx.coroutines.S0
    public void invoke(Throwable throwable0) {
        Object object0 = this.getJob().getState$kotlinx_coroutines_core();
        s s0 = this.e;
        if(object0 instanceof F) {
            s0.resumeWith(Result.constructor-impl(r.createFailure(((F)object0).cause)));
            return;
        }
        s0.resumeWith(Result.constructor-impl(Z0.unboxState(object0)));
    }
}

