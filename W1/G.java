package W1;

import android.text.TextUtils;
import androidx.work.E;
import androidx.work.ExistingWorkPolicy;
import androidx.work.P;
import androidx.work.WorkInfo.State;
import androidx.work.a0;
import androidx.work.impl.Q;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.model.A;
import androidx.work.impl.model.I;
import androidx.work.impl.model.K;
import androidx.work.impl.model.L;
import androidx.work.impl.model.a;
import androidx.work.impl.model.b;
import androidx.work.impl.model.d;
import androidx.work.impl.model.p0;
import androidx.work.impl.model.w0;
import androidx.work.impl.model.x;
import androidx.work.impl.q;
import androidx.work.impl.w;
import androidx.work.impl.z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class g implements Runnable {
    public final z b;
    public final q c;
    public static final String d;

    static {
        g.d = androidx.work.z.tagWithPrefix("EnqueueRunnable");
    }

    public g(z z0) {
        this(z0, new q());
    }

    public g(z z0, q q0) {
        super();
        this.b = z0;
        this.c = q0;
    }

    public static boolean a(z z0) {
        boolean z6;
        int v3;
        boolean z5;
        boolean z4;
        boolean z1;
        List list0 = z0.getParents();
        String s = g.d;
        if(list0 == null) {
            z1 = false;
        }
        else {
            z1 = false;
            for(Object object0: list0) {
                z z2 = (z)object0;
                if(z2.isEnqueued()) {
                    androidx.work.z.get().warning(s, "Already enqueued work ids (" + TextUtils.join(", ", z2.getIds()) + ")");
                }
                else {
                    z1 |= g.a(z2);
                }
            }
        }
        Q q0 = z0.getWorkManagerImpl();
        List list1 = z0.getWork();
        String[] arr_s = (String[])z.prerequisitesFor(z0).toArray(new String[0]);
        String s1 = z0.getName();
        ExistingWorkPolicy existingWorkPolicy0 = z0.getExistingWorkPolicy();
        long v = ((P)q0.getConfiguration().getClock()).currentTimeMillis();
        WorkDatabase workDatabase0 = q0.getWorkDatabase();
        boolean z3 = arr_s != null && arr_s.length > 0;
        if(z3) {
            int v1 = arr_s.length;
            z4 = false;
            z5 = false;
            v3 = 1;
            for(int v2 = 0; v2 < v1; ++v2) {
                String s2 = arr_s[v2];
                K k0 = ((p0)workDatabase0.workSpecDao()).getWorkSpec(s2);
                if(k0 == null) {
                    androidx.work.z.get().error(s, "Prerequisite " + s2 + " doesn\'t exist; not enqueuing");
                    z6 = false;
                    z0.markEnqueued();
                    return z1 | z6;
                }
                WorkInfo.State workInfo$State0 = k0.state;
                v3 &= (workInfo$State0 == WorkInfo.State.SUCCEEDED ? 1 : 0);
                if(workInfo$State0 == WorkInfo.State.FAILED) {
                    z5 = true;
                }
                else if(workInfo$State0 == WorkInfo.State.CANCELLED) {
                    z4 = true;
                }
            }
        }
        else {
            v3 = 1;
            z4 = false;
            z5 = false;
        }
        boolean z7 = TextUtils.isEmpty(s1);
        if(z7 || z3) {
            z6 = false;
        }
        else {
            List list2 = ((p0)workDatabase0.workSpecDao()).getWorkSpecIdAndStatesForName(s1);
            if(list2.isEmpty()) {
                z6 = false;
            }
            else if(existingWorkPolicy0 != ExistingWorkPolicy.APPEND && existingWorkPolicy0 != ExistingWorkPolicy.APPEND_OR_REPLACE) {
                if(existingWorkPolicy0 == ExistingWorkPolicy.KEEP) {
                    for(Object object1: list2) {
                        WorkInfo.State workInfo$State1 = ((I)object1).state;
                        if(workInfo$State1 != WorkInfo.State.ENQUEUED && workInfo$State1 != WorkInfo.State.RUNNING) {
                            continue;
                        }
                        z6 = false;
                        z0.markEnqueued();
                        return z1 | z6;
                    }
                }
                e.forName(s1, q0, false).run();
                L l0 = workDatabase0.workSpecDao();
                for(Object object2: list2) {
                    ((p0)l0).delete(((I)object2).id);
                }
                z6 = true;
            }
            else {
                b b0 = workDatabase0.dependencyDao();
                List list3 = new ArrayList();
                for(Object object3: list2) {
                    I i0 = (I)object3;
                    if(!((d)b0).hasDependents(i0.id)) {
                        WorkInfo.State workInfo$State2 = i0.state;
                        int v4 = workInfo$State2 == WorkInfo.State.SUCCEEDED ? 1 : 0;
                        if(workInfo$State2 == WorkInfo.State.FAILED) {
                            z5 = true;
                        }
                        else if(workInfo$State2 == WorkInfo.State.CANCELLED) {
                            z4 = true;
                        }
                        ((ArrayList)list3).add(i0.id);
                        v3 &= v4;
                    }
                }
                if(existingWorkPolicy0 == ExistingWorkPolicy.APPEND_OR_REPLACE && (z4 || z5)) {
                    p0 p00 = (p0)workDatabase0.workSpecDao();
                    for(Object object4: p00.getWorkSpecIdAndStatesForName(s1)) {
                        p00.delete(((I)object4).id);
                    }
                    list3 = Collections.emptyList();
                    z4 = false;
                    z5 = false;
                }
                arr_s = (String[])list3.toArray(arr_s);
                z3 = arr_s.length > 0;
                z6 = false;
            }
        }
        for(Object object5: list1) {
            a0 a00 = (a0)object5;
            K k1 = a00.getWorkSpec();
            if(!z3 || v3 != 0) {
                k1.lastEnqueueTime = v;
            }
            else if(z5) {
                k1.state = WorkInfo.State.FAILED;
            }
            else if(z4) {
                k1.state = WorkInfo.State.CANCELLED;
            }
            else {
                k1.state = WorkInfo.State.BLOCKED;
            }
            if(k1.state == WorkInfo.State.ENQUEUED) {
                z6 = true;
            }
            ((p0)workDatabase0.workSpecDao()).insertWorkSpec(h.wrapInConstraintTrackingWorkerIfNeeded(q0.getSchedulers(), k1));
            if(z3) {
                for(int v5 = 0; v5 < arr_s.length; ++v5) {
                    String s3 = arr_s[v5];
                    a a0 = new a(a00.getStringId(), s3);
                    ((d)workDatabase0.dependencyDao()).insertDependency(a0);
                }
            }
            ((w0)workDatabase0.workTagDao()).insertTags(a00.getStringId(), a00.getTags());
            if(!z7) {
                ((A)workDatabase0.workNameDao()).insert(new x(s1, a00.getStringId()));
            }
        }
        z0.markEnqueued();
        return z1 | z6;
    }

    public boolean addToDatabase() {
        boolean z;
        Q q0 = this.b.getWorkManagerImpl();
        WorkDatabase workDatabase0 = q0.getWorkDatabase();
        workDatabase0.beginTransaction();
        try {
            h.checkContentUriTriggerWorkerLimits(workDatabase0, q0.getConfiguration(), this.b);
            z = g.a(this.b);
            workDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            workDatabase0.endTransaction();
            throw throwable0;
        }
        workDatabase0.endTransaction();
        return z;
    }

    public androidx.work.I getOperation() {
        return this.c;
    }

    @Override
    public void run() {
        q q0;
        try {
            q0 = this.c;
            z z0 = this.b;
            if(z0.hasCycles()) {
                throw new IllegalStateException("WorkContinuation has cycles (" + z0 + ")");
            }
            if(this.addToDatabase()) {
                s.setComponentEnabled(z0.getWorkManagerImpl().getApplicationContext(), RescheduleReceiver.class, true);
                this.scheduleWorkInBackground();
            }
            q0.markState(androidx.work.I.SUCCESS);
            return;
        }
        catch(Throwable throwable0) {
        }
        q0.markState(new E(throwable0));
    }

    public void scheduleWorkInBackground() {
        Q q0 = this.b.getWorkManagerImpl();
        w.schedule(q0.getConfiguration(), q0.getWorkDatabase(), q0.getSchedulers());
    }
}

