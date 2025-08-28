package com.google.android.gms.common.api;

import java.util.concurrent.TimeUnit;

public abstract class u {
    public u() {
        super();
    }

    public void addStatusListener(t t0) {
        throw new UnsupportedOperationException();
    }

    public abstract v await();

    public abstract v await(long arg1, TimeUnit arg2);

    public abstract void cancel();

    public abstract boolean isCanceled();

    public abstract void setResultCallback(w arg1);

    public abstract void setResultCallback(w arg1, long arg2, TimeUnit arg3);

    public z then(y y0) {
        throw new UnsupportedOperationException();
    }
}

