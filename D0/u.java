package D0;

import android.os.Handler;
import androidx.core.util.l;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

public final class u implements Executor {
    public final Handler b;

    public u(Handler handler0) {
        super();
        this.b = (Handler)l.checkNotNull(handler0);
    }

    @Override
    public void execute(Runnable runnable0) {
        Runnable runnable1 = (Runnable)l.checkNotNull(runnable0);
        Handler handler0 = this.b;
        if(!handler0.post(runnable1)) {
            throw new RejectedExecutionException(handler0 + " is shutting down");
        }
    }
}

