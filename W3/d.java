package w3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.drm.DefaultDrmSession.UnexpectedDrmSessionException;
import com.google.android.exoplayer2.drm.a;
import h4.s;
import java.io.IOException;

public final class d extends Handler {
    public final a a;

    public d(a a0, Looper looper0) {
        this.a = a0;
        super(looper0);
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        byte[] arr_b;
        a a0 = this.a;
        e e0 = (e)message0.obj;
        boolean z = true;
        try {
            switch(message0.what) {
                case 0: {
                    arr_b = a0.j.executeProvisionRequest(a0.k, ((y)e0.request));
                    goto label_32;
                }
                case 1: {
                    arr_b = a0.j.executeKeyRequest(a0.k, ((t)e0.request));
                    goto label_32;
                }
                default: {
                    throw new RuntimeException();
                }
            }
        }
        catch(Exception exception0) {
        }
        e e1 = (e)message0.obj;
        if(e1.allowRetry) {
            int v = e1.errorCount + 1;
            e1.errorCount = v;
            if(v <= ((s)a0.i).getMinimumLoadableRetryCount(3)) {
                IOException iOException0 = exception0 instanceof IOException ? ((IOException)exception0) : new DefaultDrmSession.UnexpectedDrmSessionException(exception0);
                long v1 = SystemClock.elapsedRealtime();
                long v2 = ((s)a0.i).getRetryDelayMsFor(3, v1 - e1.startTimeMs, iOException0, e1.errorCount);
                if(v2 == 0x8000000000000001L) {
                    z = false;
                }
                else {
                    this.sendMessageDelayed(Message.obtain(message0), v2);
                }
            }
            else {
                z = false;
            }
        }
        else {
            z = false;
        }
        if(z) {
            return;
        }
        arr_b = exception0;
    label_32:
        int v3 = message0.what;
        Pair pair0 = Pair.create(e0.request, arr_b);
        a0.l.obtainMessage(v3, pair0).sendToTarget();
    }
}

