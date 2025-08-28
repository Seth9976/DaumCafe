package pe;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import io.reactivex.exceptions.c;
import retrofit2.d0;
import v7.H;

public final class g implements H {
    public final H b;

    public g(H h0) {
        super();
        this.b = h0;
    }

    @Override  // v7.H
    public void onComplete() {
        this.b.onComplete();
    }

    @Override  // v7.H
    public void onError(Throwable throwable0) {
        H h0;
        try {
            h0 = this.b;
            h0.onNext(f.error(throwable0));
        }
        catch(Throwable throwable1) {
            try {
                h0.onError(throwable1);
            }
            catch(Throwable throwable2) {
                c.throwIfFatal(throwable2);
                a.onError(new CompositeException(new Throwable[]{throwable1, throwable2}));
            }
            return;
        }
        h0.onComplete();
    }

    @Override  // v7.H
    public void onNext(Object object0) {
        this.onNext(((d0)object0));
    }

    public void onNext(d0 d00) {
        f f0 = f.response(d00);
        this.b.onNext(f0);
    }

    @Override  // v7.H
    public void onSubscribe(b b0) {
        this.b.onSubscribe(b0);
    }
}

