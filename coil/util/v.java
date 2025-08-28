package coil.util;

import coil.size.j;

public final class v implements t {
    public final boolean a;

    public v(boolean z) {
        super();
        this.a = z;
    }

    @Override  // coil.util.t
    public boolean allowHardwareMainThread(j j0) {
        return this.a;
    }

    @Override  // coil.util.t
    public boolean allowHardwareWorkerThread() {
        return this.a;
    }
}

