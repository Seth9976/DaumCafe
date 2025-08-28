package com.google.android.gms.measurement.internal;

import android.app.AlarmManager;
import android.app.job.JobInfo.Builder;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.ServiceInfo;
import android.os.PersistableBundle;
import com.google.android.gms.internal.measurement.d0;
import com.google.android.gms.internal.measurement.f0;
import y4.f;
import y4.i;

public final class k5 extends p5 {
    public final AlarmManager d;
    public n5 e;
    public Integer f;

    public k5(s5 s50) {
        super(s50);
        this.d = (AlarmManager)this.zza().getSystemService("alarm");
    }

    public final int a() {
        if(this.f == null) {
            this.f = ("measurement" + this.zza().getPackageName()).hashCode();
        }
        return (int)this.f;
    }

    public final s b() {
        if(this.e == null) {
            this.e = new n5(this, this.b.l);
        }
        return this.e;
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final A5 g_() {
        return super.g_();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    public final void zza(long v) {
        this.zzak();
        Context context0 = this.zza();
        if(!H5.s(context0)) {
            this.zzj().zzc().zza("Receiver not registered/enabled");
        }
        u4.s.checkNotNull(context0);
        try {
            PackageManager packageManager0 = context0.getPackageManager();
            if(packageManager0 == null) {
                goto label_10;
            }
            else {
                ServiceInfo serviceInfo0 = packageManager0.getServiceInfo(new ComponentName(context0, "com.google.android.gms.measurement.AppMeasurementJobService"), 0);
                if(serviceInfo0 == null) {
                    goto label_10;
                }
                else if(!serviceInfo0.enabled) {
                    goto label_10;
                }
            }
            goto label_11;
        }
        catch(PackageManager.NameNotFoundException unused_ex) {
        }
    label_10:
        this.zzj().zzc().zza("Service not registered/enabled");
    label_11:
        this.zzu();
        this.zzj().zzp().zza("Scheduling upload, millis", v);
        ((i)this.zzb()).elapsedRealtime();
        if(v < Math.max(0L, ((long)(((Long)D.zzx.zza(null))))) && !this.b().zzc()) {
            this.b().zza(v);
        }
        Context context1 = this.zza();
        ComponentName componentName0 = new ComponentName(context1, "com.google.android.gms.measurement.AppMeasurementJobService");
        int v1 = this.a();
        PersistableBundle persistableBundle0 = new PersistableBundle();
        persistableBundle0.putString("action", "com.google.android.gms.measurement.UPLOAD");
        f0.zza(context1, new JobInfo.Builder(v1, componentName0).setMinimumLatency(v).setOverrideDeadline(v << 1).setExtras(persistableBundle0).build(), "com.google.android.gms", "UploadAlarm");
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final f zzb() {
        return super.zzb();
    }

    @Override  // com.google.android.gms.measurement.internal.p5
    public final boolean zzc() {
        AlarmManager alarmManager0 = this.d;
        if(alarmManager0 != null) {
            Context context0 = this.zza();
            alarmManager0.cancel(d0.zza(context0, 0, new Intent().setClassName(context0, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), d0.zza));
        }
        JobScheduler jobScheduler0 = (JobScheduler)this.zza().getSystemService("jobscheduler");
        if(jobScheduler0 != null) {
            jobScheduler0.cancel(this.a());
        }
        return false;
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final e zzd() {
        return super.zzd();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final h zze() {
        return super.zze();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w zzf() {
        return super.zzf();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final N5 zzg() {
        return super.zzg();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final k zzh() {
        return super.zzh();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final O1 zzi() {
        return super.zzi();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final P1 zzj() {
        return super.zzj();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final b2 zzk() {
        return super.zzk();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final w2 zzl() {
        return super.zzl();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final n2 zzm() {
        return super.zzm();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final S4 zzn() {
        return super.zzn();
    }

    @Override  // com.google.android.gms.measurement.internal.m5
    public final o5 zzo() {
        return super.zzo();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final H5 zzq() {
        return super.zzq();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzr() {
        super.zzr();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzs() {
        super.zzs();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final void zzt() {
        super.zzt();
    }

    public final void zzu() {
        this.zzak();
        this.zzj().zzp().zza("Unscheduling upload");
        AlarmManager alarmManager0 = this.d;
        if(alarmManager0 != null) {
            Context context0 = this.zza();
            alarmManager0.cancel(d0.zza(context0, 0, new Intent().setClassName(context0, "com.google.android.gms.measurement.AppMeasurementReceiver").setAction("com.google.android.gms.measurement.UPLOAD"), d0.zza));
        }
        this.b().a();
        JobScheduler jobScheduler0 = (JobScheduler)this.zza().getSystemService("jobscheduler");
        if(jobScheduler0 != null) {
            jobScheduler0.cancel(this.a());
        }
    }
}

