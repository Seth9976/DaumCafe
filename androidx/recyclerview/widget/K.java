package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;

public final class k implements Executor {
    public final Handler b;

    public k() {
        super();
        this.b = new Handler(Looper.getMainLooper());
    }

    @Override
    public void execute(Runnable runnable0) {
        this.b.post(runnable0);
    }
}

