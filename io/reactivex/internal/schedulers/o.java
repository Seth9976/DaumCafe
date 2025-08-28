package io.reactivex.internal.schedulers;

import java.util.concurrent.ThreadFactory;

public final class o extends r {
    public long d;

    public o(ThreadFactory threadFactory0) {
        super(threadFactory0);
        this.d = 0L;
    }

    public long getExpirationTime() {
        return this.d;
    }

    public void setExpirationTime(long v) {
        this.d = v;
    }
}

