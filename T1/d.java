package T1;

import W1.k;
import android.app.job.JobInfo.Builder;
import android.app.job.JobInfo.TriggerContentUri;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.net.NetworkRequest.Builder;
import android.os.Build.VERSION;
import android.os.PersistableBundle;
import androidx.work.BackoffPolicy;
import androidx.work.NetworkType;
import androidx.work.OutOfQuotaPolicy;
import androidx.work.P;
import androidx.work.WorkInfo.State;
import androidx.work.e;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import androidx.work.impl.model.K;
import androidx.work.impl.model.L;
import androidx.work.impl.model.o;
import androidx.work.impl.model.p0;
import androidx.work.impl.model.q0;
import androidx.work.impl.model.v;
import androidx.work.impl.model.w;
import androidx.work.impl.u;
import androidx.work.j;
import androidx.work.z;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;

public final class d implements u {
    public final Context b;
    public final JobScheduler c;
    public final c d;
    public final WorkDatabase e;
    public final e f;
    public static final String g;

    static {
        d.g = z.tagWithPrefix("SystemJobScheduler");
    }

    public d(Context context0, WorkDatabase workDatabase0, e e0) {
        this(context0, workDatabase0, e0, ((JobScheduler)context0.getSystemService("jobscheduler")), new c(context0, e0.getClock()));
    }

    public d(Context context0, WorkDatabase workDatabase0, e e0, JobScheduler jobScheduler0, c c0) {
        super();
        this.b = context0;
        this.c = jobScheduler0;
        this.d = c0;
        this.e = workDatabase0;
        this.f = e0;
    }

    public static void a(JobScheduler jobScheduler0, int v) {
        try {
            jobScheduler0.cancel(v);
        }
        catch(Throwable throwable0) {
            z z0 = z.get();
            Locale locale0 = Locale.getDefault();
            z0.error(d.g, String.format(locale0, "Exception while trying to cancel job (%d)", v), throwable0);
        }
    }

    public static ArrayList b(Context context0, JobScheduler jobScheduler0) {
        List list0;
        try {
            list0 = jobScheduler0.getAllPendingJobs();
        }
        catch(Throwable throwable0) {
            z.get().error(d.g, "getAllPendingJobs() is not reliable on this device.", throwable0);
            list0 = null;
        }
        if(list0 == null) {
            return null;
        }
        ArrayList arrayList0 = new ArrayList(list0.size());
        ComponentName componentName0 = new ComponentName(context0, SystemJobService.class);
        for(Object object0: list0) {
            JobInfo jobInfo0 = (JobInfo)object0;
            if(componentName0.equals(jobInfo0.getService())) {
                arrayList0.add(jobInfo0);
            }
        }
        return arrayList0;
    }

    public static w c(JobInfo jobInfo0) {
        PersistableBundle persistableBundle0 = jobInfo0.getExtras();
        if(persistableBundle0 != null) {
            try {
                if(persistableBundle0.containsKey("EXTRA_WORK_SPEC_ID")) {
                    int v = persistableBundle0.getInt("EXTRA_WORK_SPEC_GENERATION", 0);
                    return new w(persistableBundle0.getString("EXTRA_WORK_SPEC_ID"), v);
                }
                return null;
            }
            catch(NullPointerException unused_ex) {
            }
        }
        return null;
    }

    @Override  // androidx.work.impl.u
    public void cancel(String s) {
        ArrayList arrayList1;
        JobScheduler jobScheduler0 = this.c;
        ArrayList arrayList0 = d.b(this.b, jobScheduler0);
        if(arrayList0 == null) {
            arrayList1 = null;
        }
        else {
            ArrayList arrayList2 = new ArrayList(2);
            for(Object object0: arrayList0) {
                JobInfo jobInfo0 = (JobInfo)object0;
                w w0 = d.c(jobInfo0);
                if(w0 != null && s.equals(w0.getWorkSpecId())) {
                    arrayList2.add(jobInfo0.getId());
                }
            }
            arrayList1 = arrayList2;
        }
        if(arrayList1 != null && !arrayList1.isEmpty()) {
            for(Object object1: arrayList1) {
                d.a(jobScheduler0, ((int)(((Integer)object1))));
            }
            ((androidx.work.impl.model.u)this.e.systemIdInfoDao()).removeSystemIdInfo(s);
        }
    }

    public static void cancelAll(Context context0) {
        JobScheduler jobScheduler0 = (JobScheduler)context0.getSystemService("jobscheduler");
        if(jobScheduler0 != null) {
            ArrayList arrayList0 = d.b(context0, jobScheduler0);
            if(arrayList0 != null && !arrayList0.isEmpty()) {
                for(Object object0: arrayList0) {
                    d.a(jobScheduler0, ((JobInfo)object0).getId());
                }
            }
        }
    }

    @Override  // androidx.work.impl.u
    public boolean hasLimitedSchedulingSlots() {
        return true;
    }

    public static boolean reconcileJobs(Context context0, WorkDatabase workDatabase0) {
        JobScheduler jobScheduler0 = (JobScheduler)context0.getSystemService("jobscheduler");
        ArrayList arrayList0 = d.b(context0, jobScheduler0);
        List list0 = ((androidx.work.impl.model.u)workDatabase0.systemIdInfoDao()).getWorkSpecIds();
        boolean z = false;
        HashSet hashSet0 = new HashSet((arrayList0 == null ? 0 : arrayList0.size()));
        if(arrayList0 != null && !arrayList0.isEmpty()) {
            for(Object object0: arrayList0) {
                JobInfo jobInfo0 = (JobInfo)object0;
                w w0 = d.c(jobInfo0);
                if(w0 == null) {
                    d.a(jobScheduler0, jobInfo0.getId());
                }
                else {
                    hashSet0.add(w0.getWorkSpecId());
                }
            }
        }
        for(Object object1: list0) {
            if(!hashSet0.contains(((String)object1))) {
                z.get().debug(d.g, "Reconciling jobs");
                z = true;
                break;
            }
            if(false) {
                break;
            }
        }
        if(z) {
            workDatabase0.beginTransaction();
            try {
                L l0 = workDatabase0.workSpecDao();
                for(Object object2: list0) {
                    ((p0)l0).markWorkSpecScheduled(((String)object2), -1L);
                }
                workDatabase0.setTransactionSuccessful();
            }
            catch(Throwable throwable0) {
                workDatabase0.endTransaction();
                throw throwable0;
            }
            workDatabase0.endTransaction();
            return true;
        }
        return false;
    }

    @Override  // androidx.work.impl.u
    public void schedule(K[] arr_k) {
        e e0 = this.f;
        WorkDatabase workDatabase0 = this.e;
        k k0 = new k(workDatabase0);
        for(int v = 0; v < arr_k.length; ++v) {
            K k1 = arr_k[v];
            workDatabase0.beginTransaction();
            try {
                K k2 = ((p0)workDatabase0.workSpecDao()).getWorkSpec(k1.id);
                String s = d.g;
                if(k2 == null) {
                    z.get().warning(s, "Skipping scheduling " + k1.id + " because it\'s no longer in the DB");
                }
                else if(k2.state == WorkInfo.State.ENQUEUED) {
                    w w0 = q0.generationalId(k1);
                    o o0 = ((androidx.work.impl.model.u)workDatabase0.systemIdInfoDao()).getSystemIdInfo(w0);
                    int v1 = o0 == null ? k0.nextJobSchedulerIdWithRange(e0.getMinJobSchedulerId(), e0.getMaxJobSchedulerId()) : o0.systemId;
                    if(o0 == null) {
                        o o1 = v.systemIdInfo(w0, v1);
                        ((androidx.work.impl.model.u)workDatabase0.systemIdInfoDao()).insertSystemIdInfo(o1);
                    }
                    this.scheduleInternal(k1, v1);
                }
                else {
                    z.get().warning(s, "Skipping scheduling " + k1.id + " because it is no longer enqueued");
                }
                workDatabase0.setTransactionSuccessful();
            }
            catch(Throwable throwable0) {
                workDatabase0.endTransaction();
                throw throwable0;
            }
            workDatabase0.endTransaction();
        }
    }

    public void scheduleInternal(K k0, int v) {
        JobScheduler jobScheduler0 = this.c;
        c c0 = this.d;
        c0.getClass();
        androidx.work.k k1 = k0.constraints;
        PersistableBundle persistableBundle0 = new PersistableBundle();
        persistableBundle0.putString("EXTRA_WORK_SPEC_ID", k0.id);
        persistableBundle0.putInt("EXTRA_WORK_SPEC_GENERATION", k0.getGeneration());
        persistableBundle0.putBoolean("EXTRA_IS_PERIODIC", k0.isPeriodic());
        JobInfo.Builder jobInfo$Builder0 = new JobInfo.Builder(v, c0.a).setRequiresCharging(k1.requiresCharging()).setRequiresDeviceIdle(k1.requiresDeviceIdle()).setExtras(persistableBundle0);
        NetworkType networkType0 = k1.getRequiredNetworkType();
        int v1 = Build.VERSION.SDK_INT;
        int v2 = 0;
        boolean z = true;
        if(v1 < 30 || networkType0 != NetworkType.TEMPORARILY_UNMETERED) {
            int v3 = 2;
            int v4 = b.a[networkType0.ordinal()];
            switch(v4) {
                case 1: {
                    v3 = 0;
                    break;
                }
                case 2: {
                    v3 = 1;
                    break;
                }
                case 3: {
                    break;
                }
                default: {
                    if(v4 == 4) {
                        v3 = 3;
                    }
                    else if(v4 != 5) {
                        z.get().debug(c.c, "API version too low. Cannot convert network type value " + networkType0);
                        v3 = 1;
                    }
                }
            }
            jobInfo$Builder0.setRequiredNetworkType(v3);
        }
        else {
            jobInfo$Builder0.setRequiredNetwork(new NetworkRequest.Builder().addCapability(25).build());
        }
        if(!k1.requiresDeviceIdle()) {
            jobInfo$Builder0.setBackoffCriteria(k0.backoffDelayDuration, (k0.backoffPolicy == BackoffPolicy.LINEAR ? 0 : 1));
        }
        long v5 = Math.max(k0.calculateNextRunTime() - ((P)c0.b).currentTimeMillis(), 0L);
        if(v1 <= 28) {
            jobInfo$Builder0.setMinimumLatency(v5);
        }
        else if(v5 > 0L) {
            jobInfo$Builder0.setMinimumLatency(v5);
        }
        else if(!k0.expedited) {
            jobInfo$Builder0.setImportantWhileForeground(true);
        }
        if(k1.hasContentUriTriggers()) {
            for(Object object0: k1.getContentUriTriggers()) {
                jobInfo$Builder0.addTriggerContentUri(new JobInfo.TriggerContentUri(((j)object0).getUri(), ((int)((j)object0).isTriggeredForDescendants())));
            }
            jobInfo$Builder0.setTriggerContentUpdateDelay(k1.getContentTriggerUpdateDelayMillis());
            jobInfo$Builder0.setTriggerContentMaxDelay(k1.getContentTriggerMaxDelayMillis());
        }
        jobInfo$Builder0.setPersisted(false);
        int v6 = Build.VERSION.SDK_INT;
        jobInfo$Builder0.setRequiresBatteryNotLow(k1.requiresBatteryNotLow());
        jobInfo$Builder0.setRequiresStorageNotLow(k1.requiresStorageNotLow());
        boolean z1 = k0.runAttemptCount > 0;
        if(v5 <= 0L) {
            z = false;
        }
        if(v6 >= 0x1F && k0.expedited && !z1 && !z) {
            a.u(jobInfo$Builder0);
        }
        JobInfo jobInfo0 = jobInfo$Builder0.build();
        z z2 = z.get();
        String s = d.g;
        z2.debug(s, "Scheduling work ID " + k0.id + "Job ID " + v);
        try {
            if(jobScheduler0.schedule(jobInfo0) == 0) {
                z.get().warning(s, "Unable to schedule work ID " + k0.id);
                if(k0.expedited && k0.outOfQuotaPolicy == OutOfQuotaPolicy.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    k0.expedited = false;
                    z.get().debug(s, "Scheduling a non-expedited job (work ID " + k0.id + ")");
                    this.scheduleInternal(k0, v);
                }
            }
        }
        catch(IllegalStateException illegalStateException0) {
            ArrayList arrayList0 = d.b(this.b, jobScheduler0);
            if(arrayList0 != null) {
                v2 = arrayList0.size();
            }
            String s1 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", v2, ((p0)this.e.workSpecDao()).getScheduledWork().size(), this.f.getMaxSchedulerLimit());
            z.get().error(s, s1);
            IllegalStateException illegalStateException1 = new IllegalStateException(s1, illegalStateException0);
            androidx.core.util.a a0 = this.f.getSchedulingExceptionHandler();
            if(a0 == null) {
                throw illegalStateException1;
            }
            a0.accept(illegalStateException1);
        }
        catch(Throwable throwable0) {
            z.get().error(s, "Unable to schedule " + k0, throwable0);
        }
    }
}

