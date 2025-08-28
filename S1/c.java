package S1;

import B.e;
import X1.d;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.work.NetworkType;
import androidx.work.P;
import androidx.work.a;
import androidx.work.impl.M;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.ConstraintProxyUpdateReceiver;
import androidx.work.impl.background.systemalarm.SystemAlarmService;
import androidx.work.impl.f;
import androidx.work.impl.model.K;
import androidx.work.impl.model.p0;
import androidx.work.impl.model.q0;
import androidx.work.impl.model.w;
import androidx.work.impl.x;
import androidx.work.impl.y;
import androidx.work.k;
import androidx.work.z;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public final class c implements f {
    public final Context b;
    public final HashMap c;
    public final Object d;
    public final a e;
    public final y f;
    public static final String g;

    static {
        c.g = z.tagWithPrefix("CommandHandler");
    }

    public c(Context context0, a a0, y y0) {
        super();
        this.b = context0;
        this.e = a0;
        this.f = y0;
        this.c = new HashMap();
        this.d = new Object();
    }

    public final void a(int v, m m0, Intent intent0) {
        List list1;
        String s = intent0.getAction();
        if("ACTION_CONSTRAINTS_CHANGED".equals(s)) {
            z.get().debug(c.g, "Handling constraints changed " + intent0);
            S1.f f0 = new S1.f(this.b, this.e, v, m0);
            List list0 = ((p0)m0.f.getWorkDatabase().workSpecDao()).getScheduledWork();
            boolean z = false;
            boolean z1 = false;
            boolean z2 = false;
            boolean z3 = false;
            for(Object object0: list0) {
                k k0 = ((K)object0).constraints;
                z |= k0.requiresBatteryNotLow();
                z1 |= k0.requiresCharging();
                z2 |= k0.requiresStorageNotLow();
                z3 |= k0.getRequiredNetworkType() != NetworkType.NOT_REQUIRED;
                if(z && z1 && z2 && z3) {
                    break;
                }
            }
            Context context0 = f0.a;
            context0.sendBroadcast(ConstraintProxyUpdateReceiver.newConstraintProxyUpdateIntent(context0, z, z1, z2, z3));
            ArrayList arrayList0 = new ArrayList(list0.size());
            long v1 = ((P)f0.b).currentTimeMillis();
            for(Object object1: list0) {
                K k1 = (K)object1;
                if(v1 >= k1.calculateNextRunTime() && (!k1.hasConstraints() || f0.d.areAllConstraintsMet(k1))) {
                    arrayList0.add(k1);
                }
            }
            for(Object object2: arrayList0) {
                w w0 = q0.generationalId(((K)object2));
                Intent intent1 = new Intent(context0, SystemAlarmService.class);
                intent1.setAction("ACTION_DELAY_MET");
                c.c(intent1, w0);
                z.get().debug(S1.f.e, e.o("Creating a delay_met command for workSpec with id (", ((K)object2).id, ")"));
                ((d)m0.c).getMainThreadExecutor().execute(new j(f0.c, m0, intent1));
            }
            return;
        }
        if("ACTION_RESCHEDULE".equals(s)) {
            z.get().debug(c.g, "Handling reschedule " + intent0 + ", " + v);
            m0.f.rescheduleEligibleWork();
            return;
        }
        Bundle bundle0 = intent0.getExtras();
        if(bundle0 != null && !bundle0.isEmpty() && bundle0.get("KEY_WORKSPEC_ID") != null) {
            if("ACTION_SCHEDULE_WORK".equals(s)) {
                w w1 = c.b(intent0);
                z z4 = z.get();
                String s1 = c.g;
                z4.debug(s1, "Handling schedule work for " + w1);
                WorkDatabase workDatabase0 = m0.f.getWorkDatabase();
                workDatabase0.beginTransaction();
                try {
                    K k2 = ((p0)workDatabase0.workSpecDao()).getWorkSpec(w1.getWorkSpecId());
                    if(k2 == null) {
                        z.get().warning(s1, "Skipping scheduling " + w1 + " because it\'s no longer in the DB");
                    }
                    else if(!k2.state.isFinished()) {
                        long v2 = k2.calculateNextRunTime();
                        boolean z5 = k2.hasConstraints();
                        Context context1 = this.b;
                        if(z5) {
                            z.get().debug(s1, "Opportunistically setting an alarm for " + w1 + "at " + v2);
                            b.setAlarm(context1, workDatabase0, w1, v2);
                            Intent intent2 = new Intent(context1, SystemAlarmService.class);
                            intent2.setAction("ACTION_CONSTRAINTS_CHANGED");
                            ((d)m0.c).getMainThreadExecutor().execute(new j(v, m0, intent2));
                        }
                        else {
                            z.get().debug(s1, "Setting up Alarms for " + w1 + "at " + v2);
                            b.setAlarm(context1, workDatabase0, w1, v2);
                        }
                        workDatabase0.setTransactionSuccessful();
                    }
                    else {
                        z.get().warning(s1, "Skipping scheduling " + w1 + "because it is finished.");
                    }
                }
                catch(Throwable throwable0) {
                    workDatabase0.endTransaction();
                    throw throwable0;
                }
                workDatabase0.endTransaction();
                return;
            }
            if("ACTION_DELAY_MET".equals(s)) {
                Object object3 = this.d;
                __monitor_enter(object3);
                try {
                    w w2 = c.b(intent0);
                    z z6 = z.get();
                    String s2 = c.g;
                    z6.debug(s2, "Handing delay met for " + w2);
                    if(this.c.containsKey(w2)) {
                        z.get().debug(s2, "WorkSpec " + w2 + " is is already being handled for ACTION_DELAY_MET");
                    }
                    else {
                        x x0 = this.f.tokenFor(w2);
                        h h0 = new h(this.b, v, m0, x0);
                        this.c.put(w2, h0);
                        h0.d();
                    }
                }
                catch(Throwable throwable1) {
                    __monitor_exit(object3);
                    throw throwable1;
                }
                __monitor_exit(object3);
                return;
            }
            if("ACTION_STOP_WORK".equals(s)) {
                Bundle bundle1 = intent0.getExtras();
                String s3 = bundle1.getString("KEY_WORKSPEC_ID");
                boolean z7 = bundle1.containsKey("KEY_WORKSPEC_GENERATION");
                y y0 = this.f;
                if(z7) {
                    int v3 = bundle1.getInt("KEY_WORKSPEC_GENERATION");
                    list1 = new ArrayList(1);
                    x x1 = y0.remove(new w(s3, v3));
                    if(x1 != null) {
                        ((ArrayList)list1).add(x1);
                    }
                }
                else {
                    list1 = y0.remove(s3);
                }
                for(Object object4: list1) {
                    z.get().debug(c.g, "Handing stopWork work for " + s3);
                    ((M)m0.k).stopWork(((x)object4));
                    w w3 = ((x)object4).getId();
                    b.cancelAlarm(this.b, m0.f.getWorkDatabase(), w3);
                    m0.onExecuted(((x)object4).getId(), false);
                }
                return;
            }
            if("ACTION_EXECUTION_COMPLETED".equals(s)) {
                w w4 = c.b(intent0);
                boolean z8 = intent0.getExtras().getBoolean("KEY_NEEDS_RESCHEDULE");
                z.get().debug(c.g, "Handling onExecutionCompleted " + intent0 + ", " + v);
                this.onExecuted(w4, z8);
                return;
            }
            z.get().warning(c.g, "Ignoring intent " + intent0);
            return;
        }
        z.get().error(c.g, "Invalid request for " + s + " , requires KEY_WORKSPEC_ID .");
    }

    public static w b(Intent intent0) {
        return new w(intent0.getStringExtra("KEY_WORKSPEC_ID"), intent0.getIntExtra("KEY_WORKSPEC_GENERATION", 0));
    }

    public static void c(Intent intent0, w w0) {
        intent0.putExtra("KEY_WORKSPEC_ID", w0.getWorkSpecId());
        intent0.putExtra("KEY_WORKSPEC_GENERATION", w0.getGeneration());
    }

    @Override  // androidx.work.impl.f
    public void onExecuted(w w0, boolean z) {
        Object object0 = this.d;
        __monitor_enter(object0);
        try {
            h h0 = (h)this.c.remove(w0);
            this.f.remove(w0);
            if(h0 != null) {
                h0.e(z);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

