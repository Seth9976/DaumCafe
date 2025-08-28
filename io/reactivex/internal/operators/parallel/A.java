package io.reactivex.internal.operators.parallel;

import A7.b;
import io.reactivex.internal.functions.N;
import io.reactivex.internal.subscriptions.EmptySubscription;
import java.util.concurrent.Callable;
import oe.c;

public final class a extends E7.a {
    public final E7.a a;
    public final Callable b;
    public final b c;

    public a(E7.a a0, Callable callable0, b b0) {
        super();
        this.a = a0;
        this.b = callable0;
        this.c = b0;
    }

    @Override  // E7.a
    public int parallelism() {
        return this.a.parallelism();
    }

    @Override  // E7.a
    public void subscribe(c[] arr_c) {
        Object object0;
        if(!this.a(arr_c)) {
            return;
        }
        c[] arr_c1 = new c[arr_c.length];
        for(int v1 = 0; v1 < arr_c.length; ++v1) {
            try {
                object0 = N.requireNonNull(this.b.call(), "The initialSupplier returned a null value");
            }
            catch(Throwable throwable0) {
                io.reactivex.exceptions.c.throwIfFatal(throwable0);
                for(int v = 0; v < arr_c.length; ++v) {
                    EmptySubscription.error(throwable0, arr_c[v]);
                }
                return;
            }
            arr_c1[v1] = new ParallelCollect.ParallelCollectSubscriber(arr_c[v1], object0, this.c);
        }
        this.a.subscribe(arr_c1);
    }
}

