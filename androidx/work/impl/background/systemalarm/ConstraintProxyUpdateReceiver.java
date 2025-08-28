package androidx.work.impl.background.systemalarm;

import S1.e;
import X1.d;
import android.content.BroadcastReceiver.PendingResult;
import android.content.BroadcastReceiver;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.Q;
import androidx.work.z;

public class ConstraintProxyUpdateReceiver extends BroadcastReceiver {
    public static final String a;

    static {
        ConstraintProxyUpdateReceiver.a = z.tagWithPrefix("ConstrntProxyUpdtRecvr");
    }

    public ConstraintProxyUpdateReceiver() {
        super();
    }

    public static Intent newConstraintProxyUpdateIntent(Context context0, boolean z, boolean z1, boolean z2, boolean z3) {
        Intent intent0 = new Intent("androidx.work.impl.background.systemalarm.UpdateProxies");
        intent0.setComponent(new ComponentName(context0, ConstraintProxyUpdateReceiver.class));
        intent0.putExtra("KEY_BATTERY_NOT_LOW_PROXY_ENABLED", z).putExtra("KEY_BATTERY_CHARGING_PROXY_ENABLED", z1).putExtra("KEY_STORAGE_NOT_LOW_PROXY_ENABLED", z2).putExtra("KEY_NETWORK_STATE_PROXY_ENABLED", z3);
        return intent0;
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        String s = intent0 == null ? null : intent0.getAction();
        if(!"androidx.work.impl.background.systemalarm.UpdateProxies".equals(s)) {
            z.get().debug(ConstraintProxyUpdateReceiver.a, "Ignoring unknown action " + s);
            return;
        }
        BroadcastReceiver.PendingResult broadcastReceiver$PendingResult0 = this.goAsync();
        ((d)Q.getInstance(context0).getWorkTaskExecutor()).executeOnTaskThread(new e(broadcastReceiver$PendingResult0, context0, intent0));
    }
}

