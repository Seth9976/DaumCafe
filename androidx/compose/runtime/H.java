package androidx.compose.runtime;

import U7.l;
import kotlin.Result;
import kotlin.coroutines.d;
import kotlin.r;

public final class h {
    public final l a;
    public final d b;

    public h(l l0, d d0) {
        super();
        this.a = l0;
        this.b = d0;
    }

    public final d getContinuation() {
        return this.b;
    }

    public final l getOnFrame() {
        return this.a;
    }

    public final void resume(long v) {
        Object object0;
        try {
            object0 = Result.constructor-impl(this.a.invoke(v));
        }
        catch(Throwable throwable0) {
            object0 = Result.constructor-impl(r.createFailure(throwable0));
        }
        this.b.resumeWith(object0);
    }
}

