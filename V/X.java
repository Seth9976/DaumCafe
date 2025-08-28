package v;

import java.lang.ref.WeakReference;

public final class x implements Runnable {
    public final WeakReference b;

    public x(Q q0) {
        super();
        this.b = new WeakReference(q0);
    }

    @Override
    public void run() {
        WeakReference weakReference0 = this.b;
        if(weakReference0.get() != null) {
            ((Q)weakReference0.get()).q = false;
        }
    }
}

