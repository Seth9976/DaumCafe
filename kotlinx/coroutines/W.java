package kotlinx.coroutines;

public final class w extends O0 {
    public final s child;

    public w(s s0) {
        super();
        this.child = s0;
    }

    @Override  // kotlinx.coroutines.O0
    public void invoke(Throwable throwable0) {
        JobSupport jobSupport0 = this.getJob();
        Throwable throwable1 = this.child.getContinuationCancellationCause(jobSupport0);
        this.child.parentCancelled$kotlinx_coroutines_core(throwable1);
    }
}

