package kotlinx.coroutines.rx2;

import U7.l;

public final class a implements Runnable {
    public final DispatcherScheduler.DispatcherWorker b;
    public final l c;

    public a(DispatcherScheduler.DispatcherWorker dispatcherScheduler$DispatcherWorker0, l l0) {
        this.b = dispatcherScheduler$DispatcherWorker0;
        this.c = l0;
        super();
    }

    @Override
    public final void run() {
        this.b.f.trySend-JP2dKIU(this.c);
    }
}

