package io.reactivex.internal.operators.flowable;

import F7.a;
import io.reactivex.subscribers.b;
import java.util.concurrent.atomic.AtomicBoolean;

public final class f0 extends b {
    public final FlowableDebounce.DebounceSubscriber c;
    public final long d;
    public final Object e;
    public boolean f;
    public final AtomicBoolean g;

    public f0(FlowableDebounce.DebounceSubscriber flowableDebounce$DebounceSubscriber0, long v, Object object0) {
        super();
        this.g = new AtomicBoolean();
        this.c = flowableDebounce$DebounceSubscriber0;
        this.d = v;
        this.e = object0;
    }

    public final void a() {
        if(this.g.compareAndSet(false, true)) {
            this.c.emit(this.d, this.e);
        }
    }

    @Override  // io.reactivex.subscribers.b
    public void onComplete() {
        if(this.f) {
            return;
        }
        this.f = true;
        this.a();
    }

    @Override  // io.reactivex.subscribers.b
    public void onError(Throwable throwable0) {
        if(this.f) {
            a.onError(throwable0);
            return;
        }
        this.f = true;
        this.c.onError(throwable0);
    }

    @Override  // io.reactivex.subscribers.b
    public void onNext(Object object0) {
        if(this.f) {
            return;
        }
        this.f = true;
        this.dispose();
        this.a();
    }
}

