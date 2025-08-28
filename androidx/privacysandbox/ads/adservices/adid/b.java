package androidx.privacysandbox.ads.adservices.adid;

import java.util.concurrent.Executor;
import s.a;

public final class b implements Executor {
    public final int b;

    public b(int v) {
        this.b = v;
        super();
    }

    @Override
    public final void execute(Runnable runnable0) {
        switch(this.b) {
            case 0: {
                runnable0.run();
                return;
            }
            case 1: {
                a.getInstance().postToMainThread(runnable0);
                return;
            }
            default: {
                a.getInstance().executeOnDiskIO(runnable0);
            }
        }
    }
}

