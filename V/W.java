package v;

import java.lang.ref.WeakReference;

public final class w implements Runnable {
    public final WeakReference b;

    public w(z z0) {
        super();
        this.b = new WeakReference(z0);
    }

    @Override
    public void run() {
        WeakReference weakReference0 = this.b;
        if(weakReference0.get() != null) {
            ((z)weakReference0.get()).o();
        }
    }
}

