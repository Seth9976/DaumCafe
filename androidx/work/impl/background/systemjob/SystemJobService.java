package androidx.work.impl.background.systemjob;

import T1.e;
import T1.g;
import android.app.Application;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.os.Build.VERSION;
import android.os.PersistableBundle;
import androidx.work.f0;
import androidx.work.impl.M;
import androidx.work.impl.Q;
import androidx.work.impl.f;
import androidx.work.impl.model.w;
import androidx.work.impl.s;
import androidx.work.impl.x;
import androidx.work.impl.y;
import androidx.work.z;
import java.util.Arrays;
import java.util.HashMap;

public class SystemJobService extends JobService implements f {
    public Q b;
    public final HashMap c;
    public final y d;
    public M e;
    public static final String f;

    static {
        SystemJobService.f = z.tagWithPrefix("SystemJobService");
    }

    public SystemJobService() {
        super();
        this.c = new HashMap();
        this.d = new y();
    }

    public static w a(JobParameters jobParameters0) {
        try {
            PersistableBundle persistableBundle0 = jobParameters0.getExtras();
            return persistableBundle0 == null || !persistableBundle0.containsKey("EXTRA_WORK_SPEC_ID") ? null : new w(persistableBundle0.getString("EXTRA_WORK_SPEC_ID"), persistableBundle0.getInt("EXTRA_WORK_SPEC_GENERATION"));
        }
        catch(NullPointerException unused_ex) {
        }
        return null;
    }

    @Override  // android.app.Service
    public void onCreate() {
        super.onCreate();
        try {
            Q q0 = Q.getInstance(this.getApplicationContext());
            this.b = q0;
            s s0 = q0.getProcessor();
            this.e = new M(s0, this.b.getWorkTaskExecutor());
            s0.addExecutionListener(this);
        }
        catch(IllegalStateException illegalStateException0) {
            Class class0 = this.getApplication().getClass();
            if(!Application.class.equals(class0)) {
                throw new IllegalStateException("WorkManager needs to be initialized via a ContentProvider#onCreate() or an Application#onCreate().", illegalStateException0);
            }
            z.get().warning(SystemJobService.f, "Could not find WorkManager instance; this may be because an auto-backup is in progress. Ignoring JobScheduler commands for now. Please make sure that you are initializing WorkManager if you have manually disabled WorkManagerInitializer.");
        }
    }

    @Override  // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        Q q0 = this.b;
        if(q0 != null) {
            q0.getProcessor().removeExecutionListener(this);
        }
    }

    @Override  // androidx.work.impl.f
    public void onExecuted(w w0, boolean z) {
        JobParameters jobParameters0;
        z.get().debug(SystemJobService.f, w0.getWorkSpecId() + " executed on JobScheduler");
        HashMap hashMap0 = this.c;
        __monitor_enter(hashMap0);
        try {
            jobParameters0 = (JobParameters)this.c.remove(w0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(hashMap0);
            throw throwable0;
        }
        __monitor_exit(hashMap0);
        this.d.remove(w0);
        if(jobParameters0 != null) {
            this.jobFinished(jobParameters0, z);
        }
    }

    @Override  // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters0) {
        if(this.b == null) {
            z.get().debug(SystemJobService.f, "WorkManager is not initialized; requesting retry.");
            this.jobFinished(jobParameters0, true);
            return false;
        }
        w w0 = SystemJobService.a(jobParameters0);
        if(w0 == null) {
            z.get().error(SystemJobService.f, "WorkSpec id not found!");
            return false;
        }
        HashMap hashMap0 = this.c;
        __monitor_enter(hashMap0);
        try {
            if(this.c.containsKey(w0)) {
                z.get().debug(SystemJobService.f, "Job is already being executed by SystemJobService: " + w0);
                goto label_12;
            }
            goto label_14;
        }
        catch(Throwable throwable0) {
            __monitor_exit(hashMap0);
            throw throwable0;
        }
    label_12:
        __monitor_exit(hashMap0);
        return false;
        try {
        label_14:
            z.get().debug(SystemJobService.f, "onStartJob for " + w0);
            this.c.put(w0, jobParameters0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(hashMap0);
            throw throwable0;
        }
        __monitor_exit(hashMap0);
        f0 f00 = new f0();
        if(e.b(jobParameters0) != null) {
            f00.triggeredContentUris = Arrays.asList(e.b(jobParameters0));
        }
        if(e.a(jobParameters0) != null) {
            f00.triggeredContentAuthorities = Arrays.asList(e.a(jobParameters0));
        }
        f00.network = T1.f.a(jobParameters0);
        this.e.startWork(this.d.tokenFor(w0), f00);
        return true;
    }

    @Override  // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters0) {
        if(this.b == null) {
            z.get().debug(SystemJobService.f, "WorkManager is not initialized; requesting retry.");
            return true;
        }
        w w0 = SystemJobService.a(jobParameters0);
        if(w0 == null) {
            z.get().error(SystemJobService.f, "WorkSpec id not found!");
            return false;
        }
        z.get().debug(SystemJobService.f, "onStopJob for " + w0);
        HashMap hashMap0 = this.c;
        __monitor_enter(hashMap0);
        try {
            this.c.remove(w0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(hashMap0);
            throw throwable0;
        }
        __monitor_exit(hashMap0);
        x x0 = this.d.remove(w0);
        if(x0 != null) {
            int v = Build.VERSION.SDK_INT < 0x1F ? 0xFFFFFE00 : g.a(jobParameters0);
            this.e.stopWorkWithReason(x0, v);
        }
        return !this.b.getProcessor().isCancelled(w0.getWorkSpecId());
    }
}

