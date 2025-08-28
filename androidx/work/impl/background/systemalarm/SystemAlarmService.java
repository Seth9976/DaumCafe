package androidx.work.impl.background.systemalarm;

import S1.k;
import S1.m;
import W1.G;
import android.content.Intent;
import androidx.lifecycle.L;
import androidx.work.z;

public class SystemAlarmService extends L implements k {
    public m c;
    public boolean d;
    public static final String e;

    static {
        SystemAlarmService.e = z.tagWithPrefix("SystemAlarmService");
    }

    public SystemAlarmService() {
        super();
    }

    @Override  // S1.k
    public void onAllCommandsCompleted() {
        this.d = true;
        z.get().debug(SystemAlarmService.e, "All commands completed in dispatcher");
        G.checkWakeLocks();
        this.stopSelf();
    }

    @Override  // androidx.lifecycle.L
    public void onCreate() {
        super.onCreate();
        m m0 = new m(this);
        this.c = m0;
        if(m0.j == null) {
            m0.j = this;
        }
        else {
            z.get().error(m.l, "A completion listener for SystemAlarmDispatcher already exists.");
        }
        this.d = false;
    }

    @Override  // androidx.lifecycle.L
    public void onDestroy() {
        super.onDestroy();
        this.d = true;
        m m0 = this.c;
        m0.getClass();
        z.get().debug(m.l, "Destroying SystemAlarmDispatcher");
        m0.e.removeExecutionListener(m0);
        m0.j = null;
    }

    @Override  // androidx.lifecycle.L
    public int onStartCommand(Intent intent0, int v, int v1) {
        super.onStartCommand(intent0, v, v1);
        if(this.d) {
            z.get().info(SystemAlarmService.e, "Re-initializing SystemAlarmDispatcher after a request to shut-down.");
            m m0 = this.c;
            m0.getClass();
            z z0 = z.get();
            String s = m.l;
            z0.debug(s, "Destroying SystemAlarmDispatcher");
            m0.e.removeExecutionListener(m0);
            m0.j = null;
            m m1 = new m(this);
            this.c = m1;
            if(m1.j == null) {
                m1.j = this;
            }
            else {
                z.get().error(s, "A completion listener for SystemAlarmDispatcher already exists.");
            }
            this.d = false;
        }
        if(intent0 != null) {
            this.c.add(intent0, v1);
        }
        return 3;
    }
}

