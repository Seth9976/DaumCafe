package D0;

import android.os.Process;

public final class s extends Thread {
    public final int b;

    public s(Runnable runnable0, String s, int v) {
        super(runnable0, s);
        this.b = v;
    }

    @Override
    public void run() {
        Process.setThreadPriority(this.b);
        super.run();
    }
}

