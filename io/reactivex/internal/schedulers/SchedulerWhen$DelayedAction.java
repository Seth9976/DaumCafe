package io.reactivex.internal.schedulers;

import io.reactivex.disposables.b;
import java.util.concurrent.TimeUnit;
import v7.L;
import v7.d;

class SchedulerWhen.DelayedAction extends SchedulerWhen.ScheduledAction {
    private final Runnable action;
    private final long delayTime;
    private final TimeUnit unit;

    public SchedulerWhen.DelayedAction(Runnable runnable0, long v, TimeUnit timeUnit0) {
        super();
        this.action = runnable0;
        this.delayTime = v;
        this.unit = timeUnit0;
    }

    @Override  // io.reactivex.internal.schedulers.SchedulerWhen$ScheduledAction
    public b callActual(L l0, d d0) {
        return l0.schedule(new B(this.action, d0), this.delayTime, this.unit);
    }
}

