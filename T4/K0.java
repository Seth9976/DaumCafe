package t4;

import android.os.Handler;
import java.util.concurrent.Executor;

public final class k0 implements Executor {
    public final Handler zaa;

    public k0(Handler handler0) {
        super();
        this.zaa = handler0;
    }

    @Override
    public final void execute(Runnable runnable0) {
        this.zaa.post(runnable0);
    }
}

