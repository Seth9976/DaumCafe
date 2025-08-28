package A5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.util.concurrent.atomic.AtomicReference;

public final class h extends BroadcastReceiver {
    public final Context a;
    public static final AtomicReference b;

    static {
        h.b = new AtomicReference();
    }

    public h(Context context0) {
        super();
        this.a = context0;
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        Object object0 = i.k;
        __monitor_enter(object0);
        try {
            for(Object object1: i.l.values()) {
                ((i)object1).c();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
        this.unregister();
    }

    public void unregister() {
        this.a.unregisterReceiver(this);
    }
}

