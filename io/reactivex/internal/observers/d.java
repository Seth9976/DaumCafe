package io.reactivex.internal.observers;

public final class d extends c {
    public d() {
        super();
    }

    @Override  // io.reactivex.internal.observers.c
    public void onError(Throwable throwable0) {
        if(this.b == null) {
            this.c = throwable0;
        }
        this.countDown();
    }

    @Override  // io.reactivex.internal.observers.c
    public void onNext(Object object0) {
        if(this.b == null) {
            this.b = object0;
            this.d.dispose();
            this.countDown();
        }
    }
}

