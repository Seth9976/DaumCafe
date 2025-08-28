package io.reactivex.internal.schedulers;

import io.reactivex.disposables.b;
import v7.L;
import v7.d;

class SchedulerWhen.ImmediateAction extends SchedulerWhen.ScheduledAction {
    private final Runnable action;

    public SchedulerWhen.ImmediateAction(Runnable runnable0) {
        super();
        this.action = runnable0;
    }

    @Override  // io.reactivex.internal.schedulers.SchedulerWhen$ScheduledAction
    public b callActual(L l0, d d0) {
        return l0.schedule(new B(this.action, d0));
    }
}

