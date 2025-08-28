package D0;

import java.util.concurrent.ThreadFactory;

public final class t implements ThreadFactory {
    public String b;
    public int c;

    @Override
    public Thread newThread(Runnable runnable0) {
        return new s(runnable0, this.b, this.c);
    }
}

