package z4;

import android.os.Process;

public final class d implements Runnable {
    public final Runnable b;

    public d(Runnable runnable0, int v) {
        super();
        this.b = runnable0;
    }

    @Override
    public final void run() {
        Process.setThreadPriority(0);
        this.b.run();
    }
}

