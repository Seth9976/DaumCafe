package com.google.android.gms.measurement;

import android.annotation.TargetApi;
import android.app.job.JobParameters;
import android.app.job.JobService;
import android.content.Intent;
import com.google.android.gms.measurement.internal.U4;
import com.google.android.gms.measurement.internal.Y4;

@TargetApi(24)
public final class AppMeasurementJobService extends JobService implements Y4 {
    public U4 b;

    public AppMeasurementJobService() {
        super();
    }

    public final U4 a() {
        if(this.b == null) {
            this.b = new U4(this);
        }
        return this.b;
    }

    @Override  // android.app.Service
    public final void onCreate() {
        super.onCreate();
        this.a().zza();
    }

    @Override  // android.app.Service
    public final void onDestroy() {
        this.a().zzb();
        super.onDestroy();
    }

    @Override  // android.app.Service
    public final void onRebind(Intent intent0) {
        this.a().zzb(intent0);
    }

    @Override  // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters0) {
        return this.a().zza(jobParameters0);
    }

    @Override  // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters0) {
        return false;
    }

    @Override  // android.app.Service
    public final boolean onUnbind(Intent intent0) {
        return this.a().zzc(intent0);
    }

    @Override  // com.google.android.gms.measurement.internal.Y4
    @TargetApi(24)
    public final void zza(JobParameters jobParameters0, boolean z) {
        this.jobFinished(jobParameters0, false);
    }

    @Override  // com.google.android.gms.measurement.internal.Y4
    public final void zza(Intent intent0) {
    }

    @Override  // com.google.android.gms.measurement.internal.Y4
    public final boolean zza(int v) {
        throw new UnsupportedOperationException();
    }
}

