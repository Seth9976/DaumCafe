package V0;

import android.os.Handler;
import java.util.concurrent.Executor;

public final class a implements Executor {
    public final Handler b;

    public a(Handler handler0) {
        super();
        this.b = handler0;
    }

    @Override
    public final void execute(Runnable runnable0) {
        this.b.post(runnable0);
    }
}

