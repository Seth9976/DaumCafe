package r3;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;

public final class u extends Handler {
    public final x a;

    public u(x x0, Looper looper0) {
        this.a = x0;
        super(looper0);
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        x x0 = this.a;
        x0.getClass();
        boolean z = true;
        switch(message0.what) {
            case 0: {
                K k0 = (K)message0.obj;
                int v = message0.arg1;
                int v1 = message0.arg2;
                if(v1 == -1) {
                    z = false;
                }
                int v2 = x0.p - v;
                x0.p = v2;
                if(v2 == 0) {
                    K k1 = k0.startPositionUs == 0x8000000000000001L ? k0.copyWithNewPosition(k0.periodId, 0L, k0.contentPositionUs, k0.totalBufferedDurationUs) : k0;
                    if(!x0.w.timeline.isEmpty() && k1.timeline.isEmpty()) {
                        x0.y = 0;
                        x0.x = 0;
                        x0.z = 0L;
                    }
                    int v3 = x0.q ? 0 : 2;
                    boolean z1 = x0.r;
                    x0.q = false;
                    x0.r = false;
                    x0.f(k1, z, v1, v3, z1);
                    return;
                }
                break;
            }
            case 1: {
                L l0 = (L)message0.obj;
                if(message0.arg1 != 0) {
                    --x0.t;
                }
                if(x0.t == 0 && !x0.u.equals(l0)) {
                    x0.u = l0;
                    x0.d(new s(l0, 0));
                    return;
                }
                break;
            }
            default: {
                throw new IllegalStateException();
            }
        }
    }
}

