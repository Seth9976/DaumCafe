package V0;

import java.util.concurrent.ThreadFactory;

public final class b implements ThreadFactory {
    public final int b;
    public final String c;

    public b(String s, int v) {
        this.b = v;
        this.c = s;
        super();
    }

    @Override
    public final Thread newThread(Runnable runnable0) {
        if(this.b != 0) {
            return new Thread(runnable0, this.c);
        }
        Thread thread0 = new Thread(runnable0, this.c);
        thread0.setPriority(10);
        return thread0;
    }
}

