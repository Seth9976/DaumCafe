package kotlinx.coroutines;

public abstract class b {
    public b() {
        super();
    }

    public abstract long currentTimeMillis();

    public abstract long nanoTime();

    public abstract void parkNanos(Object arg1, long arg2);

    public abstract void registerTimeLoopThread();

    public abstract void trackTask();

    public abstract void unTrackTask();

    public abstract void unpark(Thread arg1);

    public abstract void unregisterTimeLoopThread();

    public abstract Runnable wrapTask(Runnable arg1);
}

