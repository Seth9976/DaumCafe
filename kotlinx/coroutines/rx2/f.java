package kotlinx.coroutines.rx2;

import io.reactivex.disposables.b;
import kotlin.Result;
import kotlin.r;
import kotlinx.coroutines.s;
import v7.t;

public final class f implements t {
    public final s b;

    public f(s s0) {
        super();
        this.b = s0;
    }

    @Override  // v7.t
    public void onComplete() {
        this.b.resumeWith(null);
    }

    @Override  // v7.t
    public void onError(Throwable throwable0) {
        Object object0 = Result.constructor-impl(r.createFailure(throwable0));
        this.b.resumeWith(object0);
    }

    @Override  // v7.t
    public void onSubscribe(b b0) {
        RxAwaitKt.disposeOnCancellation(this.b, b0);
    }

    @Override  // v7.t
    public void onSuccess(Object object0) {
        this.b.resumeWith(object0);
    }
}

