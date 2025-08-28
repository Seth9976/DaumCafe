package W1;

import G0.k;
import T1.d;
import android.annotation.SuppressLint;
import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.ApplicationExitInfo;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteDiskIOException;
import android.database.sqlite.SQLiteException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build.VERSION;
import android.text.TextUtils;
import androidx.core.util.a;
import androidx.work.P;
import androidx.work.WorkInfo.State;
import androidx.work.e;
import androidx.work.impl.Q;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.model.C;
import androidx.work.impl.model.G;
import androidx.work.impl.model.K;
import androidx.work.impl.model.L;
import androidx.work.impl.model.p0;
import androidx.work.impl.utils.ForceStopRunnable.BroadcastReceiver;
import androidx.work.impl.w;
import androidx.work.z;
import java.util.List;
import java.util.concurrent.TimeUnit;

public final class i implements Runnable {
    public final Context b;
    public final Q c;
    public final t d;
    public int e;
    public static final String f;
    public static final long g;

    static {
        i.f = z.tagWithPrefix("ForceStopRunnable");
        i.g = TimeUnit.DAYS.toMillis(3650L);
    }

    public i(Context context0, Q q0) {
        super();
        this.b = context0.getApplicationContext();
        this.c = q0;
        this.d = q0.getPreferenceUtils();
        this.e = 0;
    }

    public static void a(Context context0) {
        AlarmManager alarmManager0 = (AlarmManager)context0.getSystemService("alarm");
        int v = Build.VERSION.SDK_INT < 0x1F ? 0x8000000 : 0xA000000;
        Intent intent0 = new Intent();
        intent0.setComponent(new ComponentName(context0, ForceStopRunnable.BroadcastReceiver.class));
        intent0.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        PendingIntent pendingIntent0 = PendingIntent.getBroadcast(context0, -1, intent0, v);
        long v1 = System.currentTimeMillis() + i.g;
        if(alarmManager0 != null) {
            alarmManager0.setExact(0, v1, pendingIntent0);
        }
    }

    public boolean cleanUp() {
        boolean z1;
        boolean z = d.reconcileJobs(this.b, this.c.getWorkDatabase());
        WorkDatabase workDatabase0 = this.c.getWorkDatabase();
        L l0 = workDatabase0.workSpecDao();
        C c0 = workDatabase0.workProgressDao();
        workDatabase0.beginTransaction();
        try {
            List list0 = ((p0)l0).getRunningWork();
            z1 = list0 != null && !list0.isEmpty();
            if(z1) {
                for(Object object0: list0) {
                    ((p0)l0).setState(WorkInfo.State.ENQUEUED, ((K)object0).id);
                    ((p0)l0).setStopReason(((K)object0).id, 0xFFFFFE00);
                    ((p0)l0).markWorkSpecScheduled(((K)object0).id, -1L);
                }
            }
            ((G)c0).deleteAll();
            workDatabase0.setTransactionSuccessful();
        }
        catch(Throwable throwable0) {
            workDatabase0.endTransaction();
            throw throwable0;
        }
        workDatabase0.endTransaction();
        return z1 || z;
    }

    public void forceStopRunnable() {
        boolean z = this.cleanUp();
        boolean z1 = this.shouldRescheduleWorkers();
        String s = i.f;
        Q q0 = this.c;
        if(z1) {
            z.get().debug(s, "Rescheduling Workers.");
            q0.rescheduleEligibleWork();
            q0.getPreferenceUtils().setNeedsReschedule(false);
            return;
        }
        if(this.isForceStopped()) {
            z.get().debug(s, "Application was force-stopped, rescheduling.");
            q0.rescheduleEligibleWork();
            this.d.setLastForceStopEventMillis(((P)q0.getConfiguration().getClock()).currentTimeMillis());
            return;
        }
        if(z) {
            z.get().debug(s, "Found unfinished work, scheduling it.");
            w.schedule(q0.getConfiguration(), q0.getWorkDatabase(), q0.getSchedulers());
        }
    }

    @SuppressLint({"ClassVerificationFailure"})
    public boolean isForceStopped() {
        try {
            Context context0 = this.b;
            int v = Build.VERSION.SDK_INT;
            Intent intent0 = new Intent();
            intent0.setComponent(new ComponentName(context0, ForceStopRunnable.BroadcastReceiver.class));
            intent0.setAction("ACTION_FORCE_STOP_RESCHEDULE");
            PendingIntent pendingIntent0 = PendingIntent.getBroadcast(context0, -1, intent0, (v < 0x1F ? 0x20000000 : 0x22000000));
            if(v < 30) {
                if(pendingIntent0 != null) {
                    return false;
                }
                i.a(context0);
                return true;
            }
            if(pendingIntent0 != null) {
                pendingIntent0.cancel();
            }
            List list0 = k.m(((ActivityManager)context0.getSystemService("activity")));
            if(list0 == null || list0.isEmpty()) {
                return false;
            }
            long v1 = this.d.getLastForceStopEventMillis();
            for(int v2 = 0; true; ++v2) {
                if(v2 >= list0.size()) {
                    return false;
                }
                ApplicationExitInfo applicationExitInfo0 = k.f(list0.get(v2));
                if(applicationExitInfo0.getReason() == 10 && applicationExitInfo0.getTimestamp() >= v1) {
                    return true;
                }
            }
        }
        catch(SecurityException | IllegalArgumentException securityException0) {
        }
        z.get().warning(i.f, "Ignoring exception", securityException0);
        return true;
    }

    public boolean multiProcessChecks() {
        e e0 = this.c.getConfiguration();
        boolean z = TextUtils.isEmpty(e0.getDefaultProcessName());
        String s = i.f;
        if(z) {
            z.get().debug(s, "The default process name was not specified.");
            return true;
        }
        boolean z1 = u.isDefaultProcess(this.b, e0);
        z.get().debug(s, "Is default app process = " + z1);
        return z1;
    }

    @Override
    public void run() {
        Q q0;
        String s;
        Context context0;
        try {
            context0 = this.b;
            s = i.f;
            q0 = this.c;
            if(!this.multiProcessChecks()) {
                goto label_4;
            }
            goto label_6;
        }
        catch(Throwable throwable0) {
            q0.onForceStopRunnableCompleted();
            throw throwable0;
        }
    label_4:
        q0.onForceStopRunnableCompleted();
        return;
        try {
            while(true) {
                try {
                label_6:
                    androidx.work.impl.C.migrateDatabase(context0);
                }
                catch(SQLiteException sQLiteException0) {
                    z.get().error(s, "Unexpected SQLite exception during migrations");
                    IllegalStateException illegalStateException0 = new IllegalStateException("Unexpected SQLite exception during migrations", sQLiteException0);
                    a a0 = q0.getConfiguration().getInitializationExceptionHandler();
                    if(a0 == null) {
                        throw illegalStateException0;
                    }
                    a0.accept(illegalStateException0);
                    break;
                }
                z.get().debug(s, "Performing cleanup operations.");
                try {
                    this.forceStopRunnable();
                    break;
                }
                catch(SQLiteCantOpenDatabaseException | SQLiteDiskIOException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException | SQLiteConstraintException | SQLiteAccessPermException sQLiteCantOpenDatabaseException0) {
                    int v = this.e + 1;
                    this.e = v;
                    if(v >= 3) {
                        String s1 = androidx.core.os.w.isUserUnlocked(context0) ? "The file system on the device is in a bad state. WorkManager cannot access the app\'s internal data store." : "WorkManager can\'t be accessed from direct boot, because credential encrypted storage isn\'t accessible.\nDon\'t access or initialise WorkManager from directAware components. See https://developer.android.com/training/articles/direct-boot";
                        z.get().error(s, s1, sQLiteCantOpenDatabaseException0);
                        IllegalStateException illegalStateException1 = new IllegalStateException(s1, sQLiteCantOpenDatabaseException0);
                        a a1 = q0.getConfiguration().getInitializationExceptionHandler();
                        if(a1 == null) {
                            throw illegalStateException1;
                        }
                        z.get().debug(s, "Routing exception to the specified exception handler", illegalStateException1);
                        a1.accept(illegalStateException1);
                        break;
                    }
                    z.get().debug(s, "Retrying after " + ((long)v) * 300L, sQLiteCantOpenDatabaseException0);
                    this.sleep(((long)this.e) * 300L);
                }
            }
        }
        catch(Throwable throwable0) {
            q0.onForceStopRunnableCompleted();
            throw throwable0;
        }
        q0.onForceStopRunnableCompleted();
    }

    public boolean shouldRescheduleWorkers() {
        return this.c.getPreferenceUtils().getNeedsReschedule();
    }

    public void sleep(long v) {
        try {
            Thread.sleep(v);
        }
        catch(InterruptedException unused_ex) {
        }
    }
}

