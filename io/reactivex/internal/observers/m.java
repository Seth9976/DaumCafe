package io.reactivex.internal.observers;

import io.reactivex.disposables.b;
import io.reactivex.internal.disposables.DisposableHelper;
import oe.c;
import oe.d;

public final class m implements d, v7.d {
    public final c b;
    public b c;

    public m(c c0) {
        super();
        this.b = c0;
    }

    @Override  // oe.d
    public void cancel() {
        this.c.dispose();
    }

    @Override  // v7.d
    public void onComplete() {
        this.b.onComplete();
    }

    @Override  // v7.d
    public void onError(Throwable throwable0) {
        this.b.onError(throwable0);
    }

    @Override  // v7.d
    public void onSubscribe(b b0) {
        if(DisposableHelper.validate(this.c, b0)) {
            this.c = b0;
            this.b.onSubscribe(this);
        }
    }

    @Override  // oe.d
    public void request(long v) {
    }
}

