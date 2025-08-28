package m3;

import android.app.job.JobInfo.Builder;
import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.util.Base64;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.JobInfoSchedulerService;
import f3.E;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.zip.Adler32;
import n3.d;
import q3.a;

public final class e implements r {
    public final Context a;
    public final d b;
    public final i c;

    public e(Context context0, d d0, i i0) {
        super();
        this.a = context0;
        this.b = d0;
        this.c = i0;
    }

    @Override  // m3.r
    public void schedule(E e0, int v) {
        this.schedule(e0, v, false);
    }

    @Override  // m3.r
    public void schedule(E e0, int v, boolean z) {
        ComponentName componentName0 = new ComponentName(this.a, JobInfoSchedulerService.class);
        Object object0 = this.a.getSystemService("jobscheduler");
        Adler32 adler320 = new Adler32();
        adler320.update(this.a.getPackageName().getBytes(Charset.forName("UTF-8")));
        adler320.update(e0.getBackendName().getBytes(Charset.forName("UTF-8")));
        adler320.update(ByteBuffer.allocate(4).putInt(a.toInt(e0.getPriority())).array());
        if(e0.getExtras() != null) {
            adler320.update(e0.getExtras());
        }
        int v1 = (int)adler320.getValue();
        if(!z) {
            for(Object object1: ((JobScheduler)object0).getAllPendingJobs()) {
                int v2 = ((JobInfo)object1).getExtras().getInt("attemptNumber");
                if(((JobInfo)object1).getId() == v1) {
                    if(v2 < v) {
                        break;
                    }
                    j3.a.d("JobInfoScheduler", "Upload for context %s is already scheduled. Returning...", e0);
                    return;
                }
                if(false) {
                    break;
                }
            }
        }
        long v3 = ((n3.r)this.b).getNextCallTime(e0);
        JobInfo.Builder jobInfo$Builder0 = new JobInfo.Builder(v1, componentName0);
        Priority priority0 = e0.getPriority();
        JobInfo.Builder jobInfo$Builder1 = this.c.configureJob(jobInfo$Builder0, priority0, v3, v);
        PersistableBundle persistableBundle0 = new PersistableBundle();
        persistableBundle0.putInt("attemptNumber", v);
        persistableBundle0.putString("backendName", e0.getBackendName());
        persistableBundle0.putInt("priority", a.toInt(e0.getPriority()));
        if(e0.getExtras() != null) {
            persistableBundle0.putString("extras", Base64.encodeToString(e0.getExtras(), 0));
        }
        jobInfo$Builder1.setExtras(persistableBundle0);
        Priority priority1 = e0.getPriority();
        j3.a.d("JobInfoScheduler", "Scheduling upload for context %s with jobId=%d in %dms(Backend next call timestamp %d). Attempt %d", new Object[]{e0, v1, this.c.getScheduleDelay(priority1, v3, v), v3, v});
        ((JobScheduler)object0).schedule(jobInfo$Builder1.build());
    }
}

