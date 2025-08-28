package t4;

import E4.i;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import java.util.concurrent.locks.Lock;

public final class c0 extends i {
    public final e0 a;

    public c0(e0 e00, Looper looper0) {
        this.a = e00;
        super(looper0);
    }

    @Override  // android.os.Handler
    public final void handleMessage(Message message0) {
        int v = message0.what;
        e0 e00 = this.a;
        switch(v) {
            case 1: {
                Lock lock0 = e00.b;
                lock0.lock();
                try {
                    if(e00.c()) {
                        e00.e();
                    }
                }
                catch(Throwable throwable0) {
                    lock0.unlock();
                    throw throwable0;
                }
                lock0.unlock();
                return;
            }
            case 2: {
                e0.b(e00);
                return;
            }
            default: {
                Log.w("GoogleApiClientImpl", "Unknown message id: " + v);
            }
        }
    }
}

