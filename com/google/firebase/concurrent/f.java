package com.google.firebase.concurrent;

public final class f implements g {
    public final i a;

    public f(i i0) {
        super();
        this.a = i0;
    }

    @Override  // com.google.firebase.concurrent.g
    public void set(Object object0) {
        this.a.set(object0);
    }

    @Override  // com.google.firebase.concurrent.g
    public void setException(Throwable throwable0) {
        this.a.setException(throwable0);
    }
}

