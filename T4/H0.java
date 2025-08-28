package t4;

import E4.i;
import android.os.Looper;
import android.os.Message;
import android.util.Log;

public final class h0 extends i {
    public final i0 a;

    public h0(i0 i00, Looper looper0) {
        this.a = i00;
        super(looper0);
    }

    @Override  // android.os.Handler
    public final void handleMessage(Message message0) {
        int v = message0.what;
        switch(v) {
            case 1: {
                ((g0)message0.obj).zab(this.a);
                return;
            }
            case 2: {
                throw (RuntimeException)message0.obj;
            }
            default: {
                Log.w("GACStateManager", "Unknown message id: " + v);
            }
        }
    }
}

