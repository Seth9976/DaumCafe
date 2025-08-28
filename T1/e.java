package T1;

import android.app.job.JobParameters;
import android.net.Uri;

public abstract class e {
    public static String[] a(JobParameters jobParameters0) {
        return jobParameters0.getTriggeredContentAuthorities();
    }

    public static Uri[] b(JobParameters jobParameters0) {
        return jobParameters0.getTriggeredContentUris();
    }
}

