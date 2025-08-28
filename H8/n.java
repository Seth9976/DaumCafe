package H8;

import kotlinx.coroutines.Y;

public final class n extends k {
    public final Runnable block;

    public n(Runnable runnable0, long v, l l0) {
        super(v, l0);
        this.block = runnable0;
    }

    @Override
    public void run() {
        try {
            this.block.run();
        }
        catch(Throwable throwable0) {
            ((m)this.taskContext).afterTask();
            throw throwable0;
        }
        ((m)this.taskContext).afterTask();
    }

    @Override
    public String toString() {
        return "Task[" + Y.getClassSimpleName(this.block) + '@' + Y.getHexAddress(this.block) + ", " + this.submissionTime + ", " + this.taskContext + ']';
    }
}

