package S1;

import B.e;
import W1.G;
import W1.O;
import W1.y;
import X1.a;
import X1.d;
import android.content.Context;
import android.content.Intent;
import android.os.PowerManager.WakeLock;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.constraints.WorkConstraintsTracker;
import androidx.work.impl.constraints.WorkConstraintsTrackerKt;
import androidx.work.impl.constraints.b;
import androidx.work.impl.constraints.f;
import androidx.work.impl.model.K;
import androidx.work.impl.model.p0;
import androidx.work.impl.model.w;
import androidx.work.impl.x;
import androidx.work.z;
import java.util.concurrent.Executor;
import kotlinx.coroutines.L;
import kotlinx.coroutines.N0;

public final class h implements O, f {
    public final Context b;
    public final int c;
    public final w d;
    public final m e;
    public final WorkConstraintsTracker f;
    public final Object g;
    public int h;
    public final a i;
    public final Executor j;
    public PowerManager.WakeLock k;
    public boolean l;
    public final x m;
    public final L n;
    public volatile N0 o;
    public static final String p;

    static {
        h.p = z.tagWithPrefix("DelayMetCommandHandler");
    }

    public h(Context context0, int v, m m0, x x0) {
        super();
        this.b = context0;
        this.c = v;
        this.e = m0;
        this.d = x0.getId();
        this.m = x0;
        this.i = ((d)m0.c).getSerialTaskExecutor();
        this.j = ((d)m0.c).getMainThreadExecutor();
        this.n = ((d)m0.c).getTaskCoroutineDispatcher();
        this.f = new WorkConstraintsTracker(m0.f.getTrackers());
        this.l = false;
        this.h = 0;
        this.g = new Object();
    }

    public static void a(h h0) {
        w w0 = h0.d;
        String s = w0.getWorkSpecId();
        String s1 = h.p;
        if(h0.h < 2) {
            h0.h = 2;
            z.get().debug(s1, "Stopping work for WorkSpec " + s);
            Context context0 = h0.b;
            Class class0 = SystemAlarmService.class;
            Intent intent0 = new Intent(context0, class0);
            intent0.setAction("ACTION_STOP_WORK");
            c.c(intent0, w0);
            m m0 = h0.e;
            int v = h0.c;
            j j0 = new j(v, m0, intent0);
            Executor executor0 = h0.j;
            executor0.execute(j0);
            if(m0.e.isEnqueued(w0.getWorkSpecId())) {
                z.get().debug(s1, "WorkSpec " + s + " needs to be rescheduled");
                Intent intent1 = new Intent(context0, class0);
                intent1.setAction("ACTION_SCHEDULE_WORK");
                c.c(intent1, w0);
                executor0.execute(new j(v, m0, intent1));
                return;
            }
            z.get().debug(s1, "Processor does not have WorkSpec " + s + ". No need to reschedule");
            return;
        }
        z.get().debug(s1, "Already stopped work for " + s);
    }

    public static void b(h h0) {
        String s = h.p;
        w w0 = h0.d;
        if(h0.h == 0) {
            h0.h = 1;
            z.get().debug(s, "onAllConstraintsMet for " + w0);
            m m0 = h0.e;
            if(m0.e.startWork(h0.m)) {
                m0.d.startTimer(w0, 600000L, h0);
                return;
            }
            h0.c();
            return;
        }
        z.get().debug(s, "Already started work for " + w0);
    }

    public final void c() {
        Object object0 = this.g;
        __monitor_enter(object0);
        try {
            if(this.o != null) {
                this.o.cancel(null);
            }
            this.e.d.stopTimer(this.d);
            if(this.k != null && this.k.isHeld()) {
                z.get().debug(h.p, "Releasing wakelock " + this.k + "for WorkSpec " + this.d);
                this.k.release();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }

    public final void d() {
        String s = this.d.getWorkSpecId();
        StringBuilder stringBuilder0 = e.x(s, " (");
        stringBuilder0.append(this.c);
        stringBuilder0.append(")");
        this.k = G.newWakeLock(this.b, stringBuilder0.toString());
        z z0 = z.get();
        String s1 = h.p;
        z0.debug(s1, "Acquiring wakelock " + this.k + "for WorkSpec " + s);
        this.k.acquire();
        K k0 = ((p0)this.e.f.getWorkDatabase().workSpecDao()).getWorkSpec(s);
        if(k0 == null) {
            g g0 = new g(this, 0);
            ((y)this.i).execute(g0);
            return;
        }
        boolean z1 = k0.hasConstraints();
        this.l = z1;
        if(!z1) {
            z.get().debug(s1, "No constraints for " + s);
            g g1 = new g(this, 1);
            ((y)this.i).execute(g1);
            return;
        }
        this.o = WorkConstraintsTrackerKt.listen(this.f, k0, this.n, this);
    }

    public final void e(boolean z) {
        z z1 = z.get();
        w w0 = this.d;
        z1.debug(h.p, "onExecuted " + w0 + ", " + z);
        this.c();
        Class class0 = SystemAlarmService.class;
        int v = this.c;
        m m0 = this.e;
        Executor executor0 = this.j;
        Context context0 = this.b;
        if(z) {
            Intent intent0 = new Intent(context0, class0);
            intent0.setAction("ACTION_SCHEDULE_WORK");
            c.c(intent0, w0);
            executor0.execute(new j(v, m0, intent0));
        }
        if(this.l) {
            Intent intent1 = new Intent(context0, class0);
            intent1.setAction("ACTION_CONSTRAINTS_CHANGED");
            executor0.execute(new j(v, m0, intent1));
        }
    }

    @Override  // androidx.work.impl.constraints.f
    public void onConstraintsStateChanged(K k0, androidx.work.impl.constraints.d d0) {
        a a0 = this.i;
        if(d0 instanceof b) {
            ((y)a0).execute(new g(this, 1));
            return;
        }
        ((y)a0).execute(new g(this, 0));
    }

    @Override  // W1.O
    public void onTimeLimitExceeded(w w0) {
        z.get().debug(h.p, "Exceeded time limits on execution for " + w0);
        g g0 = new g(this, 0);
        ((y)this.i).execute(g0);
    }
}

