package com.google.firebase.concurrent;

import androidx.concurrent.futures.a;
import androidx.concurrent.futures.h;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class i extends h implements ScheduledFuture {
    public final ScheduledFuture i;

    public i(com.google.firebase.concurrent.h h0) {
        super();
        this.i = h0.addCompleter(new f(this));
    }

    @Override  // androidx.concurrent.futures.h
    public final void b() {
        this.i.cancel(this.b instanceof a && ((a)this.b).a);
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((Delayed)object0));
    }

    public int compareTo(Delayed delayed0) {
        return this.i.compareTo(delayed0);
    }

    @Override
    public long getDelay(TimeUnit timeUnit0) {
        return this.i.getDelay(timeUnit0);
    }
}

