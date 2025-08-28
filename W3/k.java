package w3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.exoplayer2.drm.a;
import com.google.android.exoplayer2.drm.b;

public final class k extends Handler {
    public final b a;

    public k(b b0, Looper looper0) {
        this.a = b0;
        super(looper0);
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        byte[] arr_b = (byte[])message0.obj;
        if(arr_b == null) {
            return;
        }
        for(Object object0: this.a.k) {
            a a0 = (a)object0;
            if(a0.hasSessionId(arr_b)) {
                a0.onMediaDrmEvent(message0.what);
                return;
            }
            if(false) {
                break;
            }
        }
    }
}

