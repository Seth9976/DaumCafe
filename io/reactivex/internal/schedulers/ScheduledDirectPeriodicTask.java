package io.reactivex.internal.schedulers;

import F7.a;

public final class ScheduledDirectPeriodicTask extends AbstractDirectTask implements Runnable {
    private static final long serialVersionUID = 0x1924F211B909B42FL;

    public ScheduledDirectPeriodicTask(Runnable runnable0) {
        super(runnable0);
    }

    @Override  // io.reactivex.internal.schedulers.AbstractDirectTask
    public Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }

    @Override
    public void run() {
        try {
            this.runner = Thread.currentThread();
            this.runnable.run();
            this.runner = null;
        }
        catch(Throwable throwable0) {
            this.runner = null;
            this.lazySet(AbstractDirectTask.FINISHED);
            a.onError(throwable0);
        }
    }
}

