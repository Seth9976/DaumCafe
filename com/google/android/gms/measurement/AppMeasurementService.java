package com.google.android.gms.measurement;

import android.app.Service;
import android.app.job.JobParameters;
import android.content.Intent;
import android.os.IBinder;
import com.google.android.gms.measurement.internal.U4;
import com.google.android.gms.measurement.internal.Y4;
import l1.a;

public final class AppMeasurementService extends Service implements Y4 {
    public U4 b;

    public AppMeasurementService() {
        super();
    }

    public final U4 a() {
        if(this.b == null) {
            this.b = new U4(this);
        }
        return this.b;
    }

    @Override  // android.app.Service
    public final IBinder onBind(Intent intent0) {
        return this.a().zza(intent0);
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

    @Override  // android.app.Service
    public final int onStartCommand(Intent intent0, int v, int v1) {
        return this.a().zza(intent0, v, v1);
    }

    @Override  // android.app.Service
    public final boolean onUnbind(Intent intent0) {
        return this.a().zzc(intent0);
    }

    @Override  // com.google.android.gms.measurement.internal.Y4
    public final void zza(JobParameters jobParameters0, boolean z) {
        throw new UnsupportedOperationException();
    }

    @Override  // com.google.android.gms.measurement.internal.Y4
    public final void zza(Intent intent0) {
        a.completeWakefulIntent(intent0);
    }

    @Override  // com.google.android.gms.measurement.internal.Y4
    public final boolean zza(int v) {
        return this.stopSelfResult(v);
    }
}

