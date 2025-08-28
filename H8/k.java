package H8;

public abstract class k implements Runnable {
    public long submissionTime;
    public l taskContext;

    public k() {
        this(0L, o.NonBlockingContext);
    }

    public k(long v, l l0) {
        super();
        this.submissionTime = v;
        this.taskContext = l0;
    }

    public final int getMode$kotlinx_coroutines_core() {
        return ((m)this.taskContext).getTaskMode();
    }
}

