package kotlinx.coroutines;

public final class y extends O0 implements x {
    public final z childJob;

    public y(z z0) {
        super();
        this.childJob = z0;
    }

    @Override  // kotlinx.coroutines.x
    public boolean childCancelled(Throwable throwable0) {
        return this.getJob().childCancelled(throwable0);
    }

    @Override  // kotlinx.coroutines.x
    public N0 getParent() {
        return this.getJob();
    }

    @Override  // kotlinx.coroutines.O0
    public void invoke(Throwable throwable0) {
        JobSupport jobSupport0 = this.getJob();
        ((JobSupport)this.childJob).parentCancelled(jobSupport0);
    }
}

