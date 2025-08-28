package pe;

import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import retrofit2.adapter.rxjava2.HttpException;
import retrofit2.d0;
import v7.H;

public final class a implements H {
    public final H b;
    public boolean c;

    public a(H h0) {
        super();
        this.b = h0;
    }

    @Override  // v7.H
    public void onComplete() {
        if(!this.c) {
            this.b.onComplete();
        }
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        if(!this.c) {
            this.b.onError(throwable0);
            return;
        }
        AssertionError assertionError0 = new AssertionError("This should never happen! Report as a bug with the full stacktrace.");
        assertionError0.initCause(throwable0);
        F7.a.onError(assertionError0);
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.onNext(((d0)object0));
    }

    public void onNext(d0 d00) {
        H h0 = this.b;
        if(d00.isSuccessful()) {
            h0.onNext(d00.body());
            return;
        }
        this.c = true;
        HttpException httpException0 = new HttpException(d00);
        try {
            h0.onError(httpException0);
        }
        catch(Throwable throwable0) {
            c.throwIfFatal(throwable0);
            F7.a.onError(new CompositeException(new Throwable[]{httpException0, throwable0}));
        }
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.b.onSubscribe(b0);
    }
}

