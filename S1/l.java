package S1;

import W1.y;
import X1.a;
import X1.d;
import android.content.Intent;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.z;
import java.util.ArrayList;

public final class l implements Runnable {
    public final m b;

    public l(m m0) {
        super();
        this.b = m0;
    }

    @Override
    public void run() {
        m m0 = this.b;
        m0.getClass();
        z z0 = z.get();
        String s = m.l;
        z0.debug(s, "Checking if commands are complete.");
        m.a();
        ArrayList arrayList0 = m0.h;
        __monitor_enter(arrayList0);
        try {
            if(m0.i != null) {
                z.get().debug(s, "Removing command " + m0.i);
                if(!((Intent)m0.h.remove(0)).equals(m0.i)) {
                    throw new IllegalStateException("Dequeue-d command is not the first.");
                }
                m0.i = null;
            }
            a a0 = ((d)m0.c).getSerialTaskExecutor();
            Object object0 = m0.g.d;
            __monitor_enter(object0);
            try {
                boolean z1 = m0.g.c.isEmpty();
            }
            catch(Throwable throwable1) {
                __monitor_exit(object0);
                throw throwable1;
            }
            __monitor_exit(object0);
            if(z1 && (m0.h.isEmpty() && !((y)a0).hasPendingTasks())) {
                z.get().debug(s, "No more commands & intents.");
                SystemAlarmService systemAlarmService0 = m0.j;
                if(systemAlarmService0 != null) {
                    systemAlarmService0.onAllCommandsCompleted();
                }
            }
            else if(!m0.h.isEmpty()) {
                m0.b();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(arrayList0);
            throw throwable0;
        }
        __monitor_exit(arrayList0);
    }
}

