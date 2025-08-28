package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import f3.D;
import f3.E;
import f3.I;
import q3.a;

public class JobInfoSchedulerService extends JobService {
    public static final int b;

    public JobInfoSchedulerService() {
        super();
    }

    @Override  // android.app.job.JobService
    public boolean onStartJob(JobParameters jobParameters0) {
        String s = jobParameters0.getExtras().getString("backendName");
        String s1 = jobParameters0.getExtras().getString("extras");
        int v = jobParameters0.getExtras().getInt("priority");
        int v1 = jobParameters0.getExtras().getInt("attemptNumber");
        I.initialize(this.getApplicationContext());
        D d0 = E.builder().setBackendName(s).setPriority(a.valueOf(v));
        if(s1 != null) {
            d0.setExtras(Base64.decode(s1, 0));
        }
        I.getInstance().getUploader().upload(d0.build(), v1, new com.kakao.keditor.widget.extention.a(11, this, jobParameters0));
        return true;
    }

    @Override  // android.app.job.JobService
    public boolean onStopJob(JobParameters jobParameters0) {
        return true;
    }
}

