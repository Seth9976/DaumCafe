package S1;

import W1.G;
import W1.Q;
import X1.b;
import X1.d;
import android.content.Context;
import android.content.Intent;
import android.os.Looper;
import android.os.PowerManager.WakeLock;
import android.text.TextUtils;
import androidx.work.impl.L;
import androidx.work.impl.M;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.f;
import androidx.work.impl.model.w;
import androidx.work.impl.s;
import androidx.work.impl.y;
import androidx.work.z;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;

public final class m implements f {
    public final Context b;
    public final b c;
    public final Q d;
    public final s e;
    public final androidx.work.impl.Q f;
    public final c g;
    public final ArrayList h;
    public Intent i;
    public SystemAlarmService j;
    public final L k;
    public static final String l;

    static {
        m.l = z.tagWithPrefix("SystemAlarmDispatcher");
    }

    public m(SystemAlarmService systemAlarmService0) {
        super();
        Context context0 = systemAlarmService0.getApplicationContext();
        this.b = context0;
        y y0 = new y();
        androidx.work.impl.Q q0 = androidx.work.impl.Q.getInstance(systemAlarmService0);
        this.f = q0;
        this.g = new c(context0, q0.getConfiguration().getClock(), y0);
        this.d = new Q(q0.getConfiguration().getRunnableScheduler());
        s s0 = q0.getProcessor();
        this.e = s0;
        b b0 = q0.getWorkTaskExecutor();
        this.c = b0;
        this.k = new M(s0, b0);
        s0.addExecutionListener(this);
        this.h = new ArrayList();
        this.i = null;
    }

    public static void a() {
        if(Looper.getMainLooper().getThread() != Thread.currentThread()) {
            throw new IllegalStateException("Needs to be invoked on the main thread.");
        }
    }

    public boolean add(Intent intent0, int v) {
        z z0 = z.get();
        String s = m.l;
        z0.debug(s, "Adding command " + intent0 + " (" + v + ")");
        m.a();
        String s1 = intent0.getAction();
        if(TextUtils.isEmpty(s1)) {
            z.get().warning(s, "Unknown command. Ignoring");
            return false;
        }
        if("ACTION_CONSTRAINTS_CHANGED".equals(s1)) {
            m.a();
            ArrayList arrayList0 = this.h;
            __monitor_enter(arrayList0);
            try {
                Iterator iterator0 = this.h.iterator();
                while(true) {
                    if(!iterator0.hasNext()) {
                        goto label_23;
                    }
                    Object object0 = iterator0.next();
                    if("ACTION_CONSTRAINTS_CHANGED".equals(((Intent)object0).getAction())) {
                        break;
                    }
                }
            }
            catch(Throwable throwable0) {
                __monitor_exit(arrayList0);
                throw throwable0;
            }
            __monitor_exit(arrayList0);
            return false;
        label_23:
            __monitor_exit(arrayList0);
        }
        intent0.putExtra("KEY_START_ID", v);
        ArrayList arrayList1 = this.h;
        __monitor_enter(arrayList1);
        try {
            this.h.add(intent0);
            if(this.h.isEmpty()) {
                this.b();
            }
        }
        catch(Throwable throwable1) {
            __monitor_exit(arrayList1);
            throw throwable1;
        }
        __monitor_exit(arrayList1);
        return true;
    }

    public final void b() {
        m.a();
        PowerManager.WakeLock powerManager$WakeLock0 = G.newWakeLock(this.b, "ProcessCommand");
        try {
            powerManager$WakeLock0.acquire();
            i i0 = new i(this);
            ((d)this.f.getWorkTaskExecutor()).executeOnTaskThread(i0);
        }
        catch(Throwable throwable0) {
            powerManager$WakeLock0.release();
            throw throwable0;
        }
        powerManager$WakeLock0.release();
    }

    @Override  // androidx.work.impl.f
    public void onExecuted(w w0, boolean z) {
        Executor executor0 = ((d)this.c).getMainThreadExecutor();
        Intent intent0 = new Intent(this.b, SystemAlarmService.class);
        intent0.setAction("ACTION_EXECUTION_COMPLETED");
        intent0.putExtra("KEY_NEEDS_RESCHEDULE", z);
        c.c(intent0, w0);
        executor0.execute(new j(0, this, intent0));
    }
}

