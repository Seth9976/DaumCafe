package y6;

import A7.o;
import D7.a;
import android.view.View;
import io.reactivex.internal.disposables.EmptyDisposable;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.operators.observable.ObserverResourceWrapper;
import io.reactivex.internal.operators.observable.y2;
import java.util.concurrent.Callable;
import v7.A;
import v7.F;
import v7.H;
import x6.c;

public final class y extends A {
    public final int b;
    public final Object c;
    public final Callable d;

    public y(View view0, Callable callable0, int v) {
        this.b = v;
        super();
        this.c = view0;
        this.d = callable0;
    }

    public y(Callable callable0, o o0) {
        this.b = 2;
        super();
        this.d = callable0;
        this.c = o0;
    }

    @Override  // v7.A
    public final void subscribeActual(H h0) {
        F f0;
        a a0;
        switch(this.b) {
            case 0: {
                if(c.checkMainThread(h0)) {
                    x x0 = new x(((View)this.c), this.d, h0);
                    h0.onSubscribe(x0);
                    ((View)this.c).setOnLongClickListener(x0);
                }
                return;
            }
            case 1: {
                if(c.checkMainThread(h0)) {
                    y6.F f1 = new y6.F(((View)this.c), this.d, h0);
                    h0.onSubscribe(f1);
                    ((View)this.c).getViewTreeObserver().addOnPreDrawListener(f1);
                }
                return;
            }
            default: {
                try {
                    a0 = (a)N.requireNonNull(this.d.call(), "The connectableFactory returned a null ConnectableObservable");
                    f0 = (F)N.requireNonNull(((o)this.c).apply(a0), "The selector returned a null ObservableSource");
                }
                catch(Throwable throwable0) {
                    io.reactivex.exceptions.c.throwIfFatal(throwable0);
                    EmptyDisposable.error(throwable0, h0);
                    return;
                }
                ObserverResourceWrapper observerResourceWrapper0 = new ObserverResourceWrapper(h0);
                f0.subscribe(observerResourceWrapper0);
                a0.connect(new y2(observerResourceWrapper0));
            }
        }
    }
}

