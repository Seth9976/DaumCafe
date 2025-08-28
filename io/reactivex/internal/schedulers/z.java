package io.reactivex.internal.schedulers;

import v7.a;
import v7.d;

public final class z extends a {
    public final SchedulerWhen.ScheduledAction b;
    public final A c;

    public z(A a0, SchedulerWhen.ScheduledAction schedulerWhen$ScheduledAction0) {
        this.c = a0;
        super();
        this.b = schedulerWhen$ScheduledAction0;
    }

    @Override  // v7.a
    public final void subscribeActual(d d0) {
        d0.onSubscribe(this.b);
        this.b.call(this.c.b, d0);
    }
}

