package android.support.v4.media.session;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import r1.j;

public final class s extends Handler {
    public final u a;

    public s(u u0, Looper looper0) {
        this.a = u0;
        super(looper0);
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        v v0;
        if(message0.what == 1) {
            Object object0 = this.a.a;
            __monitor_enter(object0);
            try {
                v0 = (v)this.a.c.get();
                s s0 = this.a.d;
            }
            catch(Throwable throwable0) {
                __monitor_exit(object0);
                throw throwable0;
            }
            __monitor_exit(object0);
            if(v0 != null && this.a == v0.getCallback() && s0 != null) {
                v0.setCurrentControllerInfo(((j)message0.obj));
                this.a.getClass();
                v0.setCurrentControllerInfo(null);
            }
        }
    }
}

