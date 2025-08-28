package kotlinx.coroutines.rx2;

import U7.l;

public final class b implements Runnable {
    public final DispatcherScheduler b;
    public final l c;

    public b(DispatcherScheduler dispatcherScheduler0, l l0) {
        this.b = dispatcherScheduler0;
        this.c = l0;
        super();
    }

    @Override
    public final void run() {
        kotlinx.coroutines.l.launch$default(this.b.e, null, null, new kotlinx.coroutines.rx2.DispatcherScheduler.scheduleDirect.1.1.1(this.c, null), 3, null);
    }
}

