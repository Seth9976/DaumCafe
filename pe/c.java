package pe;

import F7.a;
import io.reactivex.disposables.b;
import io.reactivex.exceptions.CompositeException;
import retrofit2.d0;
import retrofit2.h;
import retrofit2.k;
import v7.H;

public final class c implements b, k {
    public final h b;
    public final H c;
    public volatile boolean d;
    public boolean e;

    public c(h h0, H h1) {
        super();
        this.e = false;
        this.b = h0;
        this.c = h1;
    }

    @Override  // io.reactivex.disposables.b
    public void dispose() {
        this.d = true;
        this.b.cancel();
    }

    @Override  // io.reactivex.disposables.b
    public boolean isDisposed() {
        return this.d;
    }

    @Override  // retrofit2.k
    public void onFailure(h h0, Throwable throwable0) {
        if(h0.isCanceled()) {
            return;
        }
        try {
            this.c.onError(throwable0);
        }
        catch(Throwable throwable1) {
            io.reactivex.exceptions.c.throwIfFatal(throwable1);
            a.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
        }
    }

    @Override  // retrofit2.k
    public void onResponse(h h0, d0 d00) {
        if(this.d) {
            return;
        }
        try {
            this.c.onNext(d00);
            if(!this.d) {
                this.e = true;
                this.c.onComplete();
            }
        }
        catch(Throwable throwable0) {
            io.reactivex.exceptions.c.throwIfFatal(throwable0);
            if(this.e) {
                a.onError(throwable0);
                return;
            }
            if(!this.d) {
                try {
                    this.c.onError(throwable0);
                }
                catch(Throwable throwable1) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable1);
                    a.onError(new CompositeException(new Throwable[]{throwable0, throwable1}));
                }
            }
        }
    }
}

