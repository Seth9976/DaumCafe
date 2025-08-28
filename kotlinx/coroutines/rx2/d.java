package kotlinx.coroutines.rx2;

import io.reactivex.disposables.b;
import kotlin.Result;
import kotlin.r;
import kotlinx.coroutines.s;
import v7.Q;

public final class d implements Q {
    public final s b;

    public d(s s0) {
        super();
        this.b = s0;
    }

    @Override  // v7.Q
    public void onError(Throwable throwable0) {
        Object object0 = Result.constructor-impl(r.createFailure(throwable0));
        this.b.resumeWith(object0);
    }

    @Override  // v7.Q
    public void onSubscribe(b b0) {
        RxAwaitKt.disposeOnCancellation(this.b, b0);
    }

    @Override  // v7.Q
    public void onSuccess(Object object0) {
        this.b.resumeWith(object0);
    }
}

