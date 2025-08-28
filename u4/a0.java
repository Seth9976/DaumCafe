package u4;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Message;

public final class a0 implements ServiceConnection {
    public final int b;
    public final h c;

    public a0(h h0, int v) {
        this.c = h0;
        super();
        this.b = v;
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceConnected(ComponentName componentName0, IBinder iBinder0) {
        int v;
        h h0 = this.c;
        if(iBinder0 == null) {
            if(h0.u == 3) {
                h0.B = true;
                v = 5;
            }
            else {
                v = 4;
            }
            int v1 = h0.D.get();
            Message message0 = h0.m.obtainMessage(v, v1, 16);
            h0.m.sendMessage(message0);
            return;
        }
        Object object0 = h0.o;
        __monitor_enter(object0);
        try {
            h h1 = this.c;
            IInterface iInterface0 = iBinder0.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
            p p0 = iInterface0 == null || !(iInterface0 instanceof p) ? new Q(iBinder0) : ((p)iInterface0);
            h1.p = p0;
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        this.c.getClass();
        c0 c00 = new c0(this.c, 0, null);
        Message message1 = this.c.m.obtainMessage(7, this.b, -1, c00);
        this.c.m.sendMessage(message1);
    }

    @Override  // android.content.ServiceConnection
    public final void onServiceDisconnected(ComponentName componentName0) {
        __monitor_enter(this.c.o);
        this.c.p = null;
        __monitor_exit(this.c.o);
        Message message0 = this.c.m.obtainMessage(6, this.b, 1);
        this.c.m.sendMessage(message0);
    }
}

