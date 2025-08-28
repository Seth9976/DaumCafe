package kotlinx.coroutines.tasks;

import N4.e;
import N4.j;
import kotlin.Result;
import kotlin.r;
import kotlinx.coroutines.q;
import kotlinx.coroutines.s;

public final class d implements e {
    public final s b;

    public d(s s0) {
        super();
        this.b = s0;
    }

    @Override  // N4.e
    public final void onComplete(j j0) {
        Exception exception0 = j0.getException();
        s s0 = this.b;
        if(exception0 == null) {
            if(j0.isCanceled()) {
                q.cancel$default(s0, null, 1, null);
                return;
            }
            s0.resumeWith(Result.constructor-impl(j0.getResult()));
            return;
        }
        s0.resumeWith(Result.constructor-impl(r.createFailure(exception0)));
    }
}

