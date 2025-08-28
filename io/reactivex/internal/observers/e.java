package io.reactivex.internal.observers;

public final class e extends c {
    public e() {
        super();
    }

    @Override  // io.reactivex.internal.observers.c
    public void onError(Throwable throwable0) {
        this.b = null;
        this.c = throwable0;
        this.countDown();
    }

    @Override  // io.reactivex.internal.observers.c
    public void onNext(Object object0) {
        this.b = object0;
    }
}

