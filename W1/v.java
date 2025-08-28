package W1;

import androidx.work.E;
import androidx.work.I;
import androidx.work.impl.Q;
import androidx.work.impl.model.p0;
import androidx.work.impl.q;

public final class v implements Runnable {
    public final Q b;
    public final q c;

    public v(Q q0) {
        super();
        this.b = q0;
        this.c = new q();
    }

    public I getOperation() {
        return this.c;
    }

    @Override
    public void run() {
        q q0;
        try {
            q0 = this.c;
            ((p0)this.b.getWorkDatabase().workSpecDao()).pruneFinishedWorkWithZeroDependentsIgnoringKeepForAtLeast();
            q0.markState(I.SUCCESS);
        }
        catch(Throwable throwable0) {
            q0.markState(new E(throwable0));
        }
    }
}

