package gb;

import io.reactivex.subscribers.b;
import net.daum.android.cafe.exception.ExceptionCode;
import net.daum.android.cafe.model.RequestResult;

public final class i extends b {
    public final k c;

    public i(k k0) {
        this.c = k0;
        super();
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
        this.c.a.dismissProgress();
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        this.c.a.dismissProgress();
        ExceptionCode exceptionCode0 = ExceptionCode.getExceptionCode(((Exception)throwable0));
        this.c.a.showError(exceptionCode0);
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        this.onNext(((RequestResult)object0));
    }

    public void onNext(RequestResult requestResult0) {
        this.c.loadData();
    }
}

