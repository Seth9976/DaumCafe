package S1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.z;

public abstract class d extends BroadcastReceiver {
    public static final String a;

    static {
        d.a = z.tagWithPrefix("ConstraintProxy");
    }

    @Override  // android.content.BroadcastReceiver
    public void onReceive(Context context0, Intent intent0) {
        z.get().debug(d.a, "onReceive : " + intent0);
        Intent intent1 = new Intent(context0, SystemAlarmService.class);
        intent1.setAction("ACTION_CONSTRAINTS_CHANGED");
        context0.startService(intent1);
    }
}

