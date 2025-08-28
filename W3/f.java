package w3;

import android.media.NotProvisionedException;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Pair;
import androidx.glance.session.m;
import com.google.android.exoplayer2.drm.a;
import com.google.android.exoplayer2.drm.e;
import j4.n;

public final class f extends Handler {
    public final a a;

    public f(a a0, Looper looper0) {
        this.a = a0;
        super(looper0);
    }

    @Override  // android.os.Handler
    public void handleMessage(Message message0) {
        Object object0 = ((Pair)message0.obj).first;
        Object object1 = ((Pair)message0.obj).second;
        a a0 = this.a;
        switch(message0.what) {
            case 0: {
                if(object0 == a0.v && (a0.m == 2 || a0.m == 3 || a0.m == 4)) {
                    a0.v = null;
                    b b0 = a0.b;
                    if(object1 instanceof Exception) {
                        ((l)b0).onProvisionError(((Exception)object1));
                        return;
                    }
                    try {
                        a0.a.provideProvisionResponse(((byte[])object1));
                    }
                    catch(Exception exception0) {
                        ((l)b0).onProvisionError(exception0);
                        return;
                    }
                    ((l)b0).onProvisionCompleted();
                    return;
                }
                break;
            }
            case 1: {
                if(object0 == a0.u && (a0.m == 3 || a0.m == 4)) {
                    a0.u = null;
                    b b1 = a0.b;
                    if(object1 instanceof Exception) {
                        if(((Exception)object1) instanceof NotProvisionedException) {
                            ((l)b1).provisionRequired(a0);
                            return;
                        }
                        a0.b(((Exception)object1));
                        return;
                    }
                    try {
                        n n0 = a0.h;
                        e e0 = a0.a;
                        int v = a0.d;
                        if(v == 3) {
                            e0.provideKeyResponse(a0.t, ((byte[])object1));
                            n0.dispatch(new m(28));
                            return;
                        }
                        byte[] arr_b = e0.provideKeyResponse(a0.s, ((byte[])object1));
                        if((v == 2 || v == 0 && a0.t != null) && arr_b != null && arr_b.length != 0) {
                            a0.t = arr_b;
                        }
                        a0.m = 4;
                        n0.dispatch(new m(29));
                        return;
                    label_41:
                        if(exception1 instanceof NotProvisionedException) {
                            goto label_42;
                        }
                        goto label_44;
                    }
                    catch(Exception exception1) {
                        goto label_41;
                    }
                label_42:
                    ((l)b1).provisionRequired(a0);
                    return;
                label_44:
                    a0.b(exception1);
                    return;
                }
                break;
            }
        }
    }
}

