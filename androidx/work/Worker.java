package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.i;
import com.google.common.util.concurrent.l1;

public abstract class Worker extends x {
    public i b;

    public Worker(Context context0, WorkerParameters workerParameters0) {
        super(context0, workerParameters0);
    }

    public abstract w doWork();

    public n getForegroundInfo() {
        throw new IllegalStateException("Expedited WorkRequests require a Worker to provide an implementation for \n `getForegroundInfo()`");
    }

    @Override  // androidx.work.x
    public l1 getForegroundInfoAsync() {
        l1 l10 = i.create();
        this.getBackgroundExecutor().execute(new c0(this, ((i)l10)));
        return l10;
    }

    @Override  // androidx.work.x
    public final l1 startWork() {
        this.b = i.create();
        this.getBackgroundExecutor().execute(new b0(this));
        return this.b;
    }
}

