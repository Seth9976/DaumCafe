package S1;

import W1.s;
import android.content.BroadcastReceiver.PendingResult;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.ConstraintProxy.BatteryChargingProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy.BatteryNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy.NetworkStateProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxy.StorageNotLowProxy;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.z;

public final class e implements Runnable {
    public final Intent b;
    public final Context c;
    public final BroadcastReceiver.PendingResult d;

    public e(BroadcastReceiver.PendingResult broadcastReceiver$PendingResult0, Context context0, Intent intent0) {
        super();
        this.b = intent0;
        this.c = context0;
        this.d = broadcastReceiver$PendingResult0;
    }

    @Override
    public void run() {
        BroadcastReceiver.PendingResult broadcastReceiver$PendingResult0;
        try {
            broadcastReceiver$PendingResult0 = this.d;
            boolean z = this.b.getBooleanExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", false);
            boolean z1 = this.b.getBooleanExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", false);
            boolean z2 = this.b.getBooleanExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", false);
            boolean z3 = this.b.getBooleanExtra("KEY_NETWORK_STATE_PROXY_ENABLED", false);
            z.get().debug(ConstraintProxyUpdateReceiver.a, "Updating proxies: (BatteryNotLowProxy (" + z + "), BatteryChargingProxy (" + z1 + "), StorageNotLowProxy (" + z2 + "), NetworkStateProxy (" + z3 + "), ");
            s.setComponentEnabled(this.c, ConstraintProxy.BatteryNotLowProxy.class, z);
            s.setComponentEnabled(this.c, ConstraintProxy.BatteryChargingProxy.class, z1);
            s.setComponentEnabled(this.c, ConstraintProxy.StorageNotLowProxy.class, z2);
            s.setComponentEnabled(this.c, ConstraintProxy.NetworkStateProxy.class, z3);
        }
        catch(Throwable throwable0) {
            broadcastReceiver$PendingResult0.finish();
            throw throwable0;
        }
        broadcastReceiver$PendingResult0.finish();
    }
}

