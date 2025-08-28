package com.google.common.util.concurrent;

import com.google.common.base.j0;
import java.util.concurrent.Delayed;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

public final class u1 extends Q0 implements n1 {
    public final l1 b;
    public final ScheduledFuture c;

    public u1(l1 l10, ScheduledFuture scheduledFuture0) {
        super();
        this.b = (l1)j0.checkNotNull(l10);
        this.c = scheduledFuture0;
    }

    @Override  // com.google.common.util.concurrent.P0
    public boolean cancel(boolean z) {
        boolean z1 = super.cancel(z);
        if(z1) {
            this.c.cancel(z);
        }
        return z1;
    }

    @Override
    public int compareTo(Object object0) {
        return this.compareTo(((Delayed)object0));
    }

    public int compareTo(Delayed delayed0) {
        return this.c.compareTo(delayed0);
    }

    @Override  // com.google.common.collect.w1
    public final Object delegate() {
        return this.b;
    }

    @Override
    public long getDelay(TimeUnit timeUnit0) {
        return this.c.getDelay(timeUnit0);
    }
}

