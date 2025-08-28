package f3;

import j3.a;

public final class z implements Runnable {
    public final Runnable b;

    public z(Runnable runnable0) {
        super();
        this.b = runnable0;
    }

    @Override
    public void run() {
        try {
            this.b.run();
        }
        catch(Exception exception0) {
            a.e("Executor", "Background execution failure.", exception0);
        }
    }
}

