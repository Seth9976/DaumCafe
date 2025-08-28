package io.reactivex.internal.schedulers;

import java.util.concurrent.Callable;

public final class ScheduledDirectTask extends AbstractDirectTask implements Callable {
    private static final long serialVersionUID = 0x1924F211B909B42FL;

    public ScheduledDirectTask(Runnable runnable0) {
        super(runnable0);
    }

    @Override
    public Object call() {
        return this.call();
    }

    public Void call() {
        try {
            this.runner = Thread.currentThread();
            this.runnable.run();
        }
        catch(Throwable throwable0) {
            this.lazySet(AbstractDirectTask.FINISHED);
            this.runner = null;
            throw throwable0;
        }
        this.lazySet(AbstractDirectTask.FINISHED);
        this.runner = null;
        return null;
    }

    @Override  // io.reactivex.internal.schedulers.AbstractDirectTask
    public Runnable getWrappedRunnable() {
        return super.getWrappedRunnable();
    }
}

