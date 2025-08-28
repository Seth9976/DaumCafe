package m3;

import android.app.job.JobInfo.Builder;
import com.google.android.datatransport.Priority;
import com.google.android.datatransport.runtime.scheduling.jobscheduling.SchedulerConfig.Flag;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p3.a;

public abstract class i {
    public i() {
        super();
    }

    public abstract a a();

    public abstract Map b();

    public static f builder() {
        return new f();
    }

    public JobInfo.Builder configureJob(JobInfo.Builder jobInfo$Builder0, Priority priority0, long v, int v1) {
        jobInfo$Builder0.setMinimumLatency(this.getScheduleDelay(priority0, v, v1));
        Set set0 = ((h)this.b().get(priority0)).b();
        if(set0.contains(SchedulerConfig.Flag.NETWORK_UNMETERED)) {
            jobInfo$Builder0.setRequiredNetworkType(2);
        }
        else {
            jobInfo$Builder0.setRequiredNetworkType(1);
        }
        if(set0.contains(SchedulerConfig.Flag.DEVICE_CHARGING)) {
            jobInfo$Builder0.setRequiresCharging(true);
        }
        if(set0.contains(SchedulerConfig.Flag.DEVICE_IDLE)) {
            jobInfo$Builder0.setRequiresDeviceIdle(true);
        }
        return jobInfo$Builder0;
    }

    public static i getDefault(a a0) {
        f f0 = i.builder();
        h h0 = h.builder().setDelta(30000L).setMaxAllowedDelay(86400000L).build();
        f f1 = f0.addConfig(Priority.DEFAULT, h0);
        h h1 = h.builder().setDelta(1000L).setMaxAllowedDelay(86400000L).build();
        f f2 = f1.addConfig(Priority.HIGHEST, h1);
        h h2 = h.builder().setDelta(86400000L).setMaxAllowedDelay(86400000L).setFlags(Collections.unmodifiableSet(new HashSet(Arrays.asList(new SchedulerConfig.Flag[]{SchedulerConfig.Flag.DEVICE_IDLE})))).build();
        return f2.addConfig(Priority.VERY_LOW, h2).setClock(a0).build();
    }

    public Set getFlags(Priority priority0) {
        return ((h)this.b().get(priority0)).b();
    }

    public long getScheduleDelay(Priority priority0, long v, int v1) {
        long v2 = this.a().getTime();
        h h0 = (h)this.b().get(priority0);
        long v3 = h0.a();
        return v3 <= 1L ? Math.min(Math.max(((long)(Math.pow(3.0, v1 - 1) * ((double)v3) * Math.max(1.0, 9.21034 / Math.log(2L * ((long)(v1 - 1)))))), v - v2), h0.c()) : Math.min(Math.max(((long)(Math.pow(3.0, v1 - 1) * ((double)v3) * Math.max(1.0, 9.21034 / Math.log(v3 * ((long)(v1 - 1)))))), v - v2), h0.c());
    }
}

