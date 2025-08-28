package com.google.android.gms.internal.measurement;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.Context;
import android.os.UserHandle;
import android.util.Log;
import com.google.common.base.j0;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public final class f0 {
    public final JobScheduler a;
    public static final Method b;
    public static final Method c;

    static {
        Method method1;
        Method method0 = null;
        try {
            method1 = JobScheduler.class.getDeclaredMethod("scheduleAsPackage", JobInfo.class, String.class, Integer.TYPE, String.class);
        }
        catch(NoSuchMethodException unused_ex) {
            if(Log.isLoggable("JobSchedulerCompat", 6)) {
                Log.e("JobSchedulerCompat", "No scheduleAsPackage method available, falling back to schedule");
            }
            method1 = null;
        }
        try {
            f0.b = method1;
            method0 = UserHandle.class.getDeclaredMethod("myUserId", null);
        }
        catch(NoSuchMethodException unused_ex) {
            if(Log.isLoggable("JobSchedulerCompat", 6)) {
                Log.e("JobSchedulerCompat", "No myUserId method available");
            }
        }
        f0.c = method0;
    }

    public f0(JobScheduler jobScheduler0) {
        super();
        this.a = jobScheduler0;
    }

    public static int zza(Context context0, JobInfo jobInfo0, String s, String s1) {
        int v;
        JobScheduler jobScheduler0 = (JobScheduler)j0.checkNotNull(((JobScheduler)context0.getSystemService("jobscheduler")));
        Method method0 = f0.b;
        if(method0 != null && context0.checkSelfPermission("android.permission.UPDATE_DEVICE_STATS") == 0) {
            f0 f00 = new f0(jobScheduler0);
            Method method1 = f0.c;
            if(method1 == null) {
                v = 0;
            }
            else {
                try {
                    Integer integer0 = (Integer)method1.invoke(UserHandle.class, null);
                    v = integer0 == null ? 0 : ((int)integer0);
                }
                catch(IllegalAccessException | InvocationTargetException illegalAccessException0) {
                    if(Log.isLoggable("JobSchedulerCompat", 6)) {
                        Log.e("JobSchedulerCompat", "myUserId invocation illegal", illegalAccessException0);
                    }
                    v = 0;
                }
            }
            JobScheduler jobScheduler1 = f00.a;
            if(method0 != null) {
                try {
                    Integer integer1 = (Integer)method0.invoke(jobScheduler1, jobInfo0, s, v, s1);
                    return integer1 == null ? 0 : ((int)integer1);
                }
                catch(IllegalAccessException | InvocationTargetException illegalAccessException1) {
                    Log.e(s1, "error calling scheduleAsPackage", illegalAccessException1);
                }
            }
            return jobScheduler1.schedule(jobInfo0);
        }
        return jobScheduler0.schedule(jobInfo0);
    }
}

