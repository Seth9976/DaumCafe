package k6;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.util.Log;
import java.util.concurrent.TimeUnit;

public final class M extends BroadcastReceiver {
    public N a;
    public final N b;

    public M(N n0, N n1) {
        this.b = n0;
        super();
        this.a = n1;
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        __monitor_enter(this);
        try {
            N n0 = this.a;
            if(n0 != null) {
                if(n0.d()) {
                    if(Log.isLoggable("FirebaseMessaging", 3)) {
                        Log.d("FirebaseMessaging", "Connectivity changed. Starting background sync.");
                    }
                    this.a.e.f.schedule(this.a, 0L, TimeUnit.SECONDS);
                    context0.unregisterReceiver(this);
                    this.a = null;
                    goto label_13;
                }
                goto label_15;
            }
            goto label_17;
        }
        catch(Throwable throwable0) {
            __monitor_exit(this);
            throw throwable0;
        }
    label_13:
        __monitor_exit(this);
        return;
    label_15:
        __monitor_exit(this);
        return;
    label_17:
        __monitor_exit(this);
    }

    public void registerReceiver() {
        if(Log.isLoggable("FirebaseMessaging", 3)) {
            Log.d("FirebaseMessaging", "Connectivity change received registered");
        }
        IntentFilter intentFilter0 = new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE");
        this.b.b.registerReceiver(this, intentFilter0);
    }
}

