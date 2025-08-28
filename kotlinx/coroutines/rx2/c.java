package kotlinx.coroutines.rx2;

import io.reactivex.disposables.b;
import kotlin.L;
import kotlin.Result;
import kotlin.r;
import kotlinx.coroutines.s;
import v7.d;

public final class c implements d {
    public final s b;

    public c(s s0) {
        super();
        this.b = s0;
    }

    @Override  // v7.d
    public void onComplete() {
        this.b.resumeWith(L.INSTANCE);
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        Object object0 = Result.constructor-impl(r.createFailure(throwable0));
        this.b.resumeWith(object0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        RxAwaitKt.disposeOnCancellation(this.b, b0);
    }
}

