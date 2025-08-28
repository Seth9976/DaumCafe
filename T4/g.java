package t4;

import E4.i;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.internal.BasePendingResult;
import com.google.android.gms.common.api.v;
import com.google.android.gms.common.api.w;
import u4.s;

public final class g extends i {
    public g() {
        super(Looper.getMainLooper());
    }

    public g(Looper looper0) {
        super(looper0);
    }

    @Override  // android.os.Handler
    public final void handleMessage(Message message0) {
        int v = message0.what;
        switch(v) {
            case 1: {
                Pair pair0 = (Pair)message0.obj;
                ((w)pair0.first).onResult(((v)pair0.second));
                return;
            }
            case 2: {
                ((BasePendingResult)message0.obj).forceFailureUnlessReady(Status.RESULT_TIMEOUT);
                return;
            }
            default: {
                Log.wtf("BasePendingResult", "Don\'t know how to handle message: " + v, new Exception());
            }
        }
    }

    public final void zaa(w w0, v v0) {
        this.sendMessage(this.obtainMessage(1, new Pair(((w)s.checkNotNull(w0)), v0)));
    }
}

