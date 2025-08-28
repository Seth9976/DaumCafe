package com.google.android.gms.measurement.internal;

import A4.c;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences.Editor;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build.VERSION;
import android.os.Bundle;
import android.os.RemoteException;
import androidx.core.view.N1;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.internal.measurement.D5;
import com.google.android.gms.internal.measurement.G6;
import com.google.android.gms.internal.measurement.U6;
import com.google.android.gms.internal.measurement.t0;
import com.google.android.gms.internal.measurement.u6;
import java.security.MessageDigest;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import u4.s;
import x4.a;
import y4.f;
import y4.i;

public final class s4 extends a1 {
    public final M4 c;
    public I1 d;
    public volatile Boolean e;
    public final r4 f;
    public final j5 g;
    public final ArrayList h;
    public final F4 i;

    public s4(D2 d20) {
        super(d20);
        this.h = new ArrayList();
        this.g = new j5(d20.zzb());
        this.c = new M4(this);
        this.f = new r4(this, d20);
        this.i = new F4(this, d20);
    }

    public final void b(zzae zzae0) {
        s.checkNotNull(zzae0);
        this.zzt();
        this.zzu();
        boolean z = this.zzh().zza(zzae0);
        zzae zzae1 = new zzae(zzae0);
        this.e(new I4(this, this.j(true), z, zzae1, zzae0));
    }

    public final void c(I1 i10, AbstractSafeParcelable abstractSafeParcelable0, zzo zzo0) {
        int v2;
        this.zzt();
        this.zzu();
        int v1 = 0;
        for(int v = 100; v1 < 1001 && v == 100; v = v2) {
            ArrayList arrayList0 = new ArrayList();
            List list0 = this.zzh().zza(100);
            if(list0 == null) {
                v2 = 0;
            }
            else {
                arrayList0.addAll(list0);
                v2 = list0.size();
            }
            if(abstractSafeParcelable0 != null && v2 < 100) {
                arrayList0.add(abstractSafeParcelable0);
            }
            int v3 = arrayList0.size();
            int v4 = 0;
            while(v4 < v3) {
                Object object0 = arrayList0.get(v4);
                ++v4;
                AbstractSafeParcelable abstractSafeParcelable1 = (AbstractSafeParcelable)object0;
                if(abstractSafeParcelable1 instanceof zzbe) {
                    try {
                        i10.zza(((zzbe)abstractSafeParcelable1), zzo0);
                    }
                    catch(RemoteException remoteException0) {
                        this.zzj().zzg().zza("Failed to send event to the service", remoteException0);
                    }
                }
                else if(abstractSafeParcelable1 instanceof zznb) {
                    try {
                        i10.zza(((zznb)abstractSafeParcelable1), zzo0);
                    }
                    catch(RemoteException remoteException1) {
                        this.zzj().zzg().zza("Failed to send user property to the service", remoteException1);
                    }
                }
                else if(abstractSafeParcelable1 instanceof zzae) {
                    try {
                        i10.zza(((zzae)abstractSafeParcelable1), zzo0);
                    }
                    catch(RemoteException remoteException2) {
                        this.zzj().zzg().zza("Failed to send conditional user property to the service", remoteException2);
                    }
                }
                else {
                    this.zzj().zzg().zza("Discarding data. Unrecognized parcel type.");
                }
            }
            ++v1;
        }
    }

    public final void d(boolean z) {
        this.zzt();
        this.zzu();
        if(z) {
            this.zzh().zzaa();
        }
        if(this.f()) {
            this.e(new G4(this, this.j(false)));
        }
    }

    public final void e(Runnable runnable0) {
        this.zzt();
        if(this.zzah()) {
            runnable0.run();
            return;
        }
        ArrayList arrayList0 = this.h;
        if(((long)arrayList0.size()) >= 1000L) {
            this.zzj().zzg().zza("Discarding data. Max runnable queue size reached");
            return;
        }
        arrayList0.add(runnable0);
        this.i.zza(60000L);
        this.zzad();
    }

    public final boolean f() {
        this.zzt();
        this.zzu();
        return this.g() ? this.zzq().zzg() >= ((int)(((Integer)D.zzbm.zza(null)))) : true;
    }

    public final boolean g() {
        int v2;
        this.zzt();
        this.zzu();
        if(this.e == null) {
            this.zzt();
            this.zzu();
            b2 b20 = this.zzk();
            b20.zzt();
            int v = 0;
            Boolean boolean0 = b20.f().contains("use_service") ? Boolean.valueOf(b20.f().getBoolean("use_service", false)) : null;
            boolean z = true;
            if(boolean0 == null || !boolean0.booleanValue()) {
                J1 j10 = this.zzg();
                j10.zzu();
                if(j10.k == 1) {
                    v2 = 1;
                }
                else {
                    this.zzj().zzp().zza("Checking service availability");
                    int v1 = this.zzq().zza(12451000);
                    switch(v1) {
                        case 0: {
                            this.zzj().zzp().zza("Service available");
                            v2 = 1;
                            break;
                        }
                        case 1: {
                            this.zzj().zzp().zza("Service missing");
                            v2 = 1;
                            z = false;
                            break;
                        }
                        case 2: {
                            this.zzj().zzc().zza("Service container out of date");
                            if(this.zzq().zzg() < 0x4423) {
                                v2 = 1;
                                z = false;
                            }
                            else {
                                if(boolean0 != null) {
                                    z = false;
                                }
                                v2 = 0;
                            }
                            break;
                        }
                        case 3: {
                            this.zzj().zzu().zza("Service disabled");
                            v2 = 0;
                            z = false;
                            break;
                        }
                        case 9: {
                            this.zzj().zzu().zza("Service invalid");
                            v2 = 0;
                            z = false;
                            break;
                        }
                        case 18: {
                            this.zzj().zzu().zza("Service updating");
                            v2 = 1;
                            break;
                        }
                        default: {
                            this.zzj().zzu().zza("Unexpected service status", v1);
                            v2 = 0;
                            z = false;
                        }
                    }
                }
                if(z || !this.zze().zzx()) {
                    v = v2;
                }
                else {
                    this.zzj().zzg().zza("No way to upload. Consider using the full version of Analytics");
                }
                if(v != 0) {
                    b2 b21 = this.zzk();
                    b21.zzt();
                    SharedPreferences.Editor sharedPreferences$Editor0 = b21.f().edit();
                    sharedPreferences$Editor0.putBoolean("use_service", z);
                    sharedPreferences$Editor0.apply();
                }
            }
            this.e = Boolean.valueOf(z);
        }
        return this.e.booleanValue();
    }

    public final void h() {
        this.zzt();
        R1 r10 = this.zzj().zzp();
        ArrayList arrayList0 = this.h;
        r10.zza("Processing queued up service tasks", arrayList0.size());
        for(Object object0: arrayList0) {
            Runnable runnable0 = (Runnable)object0;
            try {
                runnable0.run();
            }
            catch(RuntimeException runtimeException0) {
                this.zzj().zzg().zza("Task exception while flushing queue", runtimeException0);
            }
        }
        arrayList0.clear();
        this.i.a();
    }

    public final void i() {
        this.zzt();
        this.g.zzb();
        long v = (long)(((Long)D.zzaj.zza(null)));
        this.f.zza(v);
    }

    public final zzo j(boolean z) {
        int v12;
        int v11;
        long v10;
        String s12;
        String s11;
        List list1;
        Object object0;
        String s7;
        boolean z2;
        int v5;
        Class class0;
        long v2;
        int v;
        String s1;
        J1 j10 = this.zzg();
        String s = z ? this.zzj().zzx() : null;
        j10.zzt();
        f3 f30 = j10.zzk().h();
        if(!D5.zza() || !j10.zze().zza(D.zzcl)) {
            s1 = "";
            v = 100;
        }
        else {
            b2 b20 = j10.zzk();
            b20.zzt();
            s1 = t.zza(b20.f().getString("dma_consent_settings", null)).zzf();
            v = f30.zza();
        }
        String s2 = j10.b();
        String s3 = j10.zzae();
        j10.zzu();
        String s4 = j10.d;
        j10.zzu();
        long v1 = (long)j10.e;
        j10.zzu();
        s.checkNotNull(j10.f);
        String s5 = j10.f;
        j10.zzu();
        j10.zzt();
        D2 d20 = j10.a;
        if(Long.compare(j10.g, 0L) == 0) {
            H5 h50 = d20.zzt();
            Context context0 = j10.zza();
            String s6 = j10.zza().getPackageName();
            h50.zzt();
            s.checkNotNull(context0);
            s.checkNotEmpty(s6);
            PackageManager packageManager0 = context0.getPackageManager();
            MessageDigest messageDigest0 = H5.O();
            if(messageDigest0 == null) {
                h50.zzj().zzg().zza("Could not get MD5 instance");
                v2 = -1L;
            }
            else {
                if(packageManager0 != null) {
                    try {
                        if(h50.F(context0, s6)) {
                            goto label_50;
                        }
                        else {
                            Signature[] arr_signature = c.packageManager(context0).getPackageInfo(h50.zza().getPackageName(), 0x40).signatures;
                            if(arr_signature == null || arr_signature.length <= 0) {
                                h50.zzj().zzu().zza("Could not get signatures");
                                v2 = -1L;
                            }
                            else {
                                v2 = H5.f(messageDigest0.digest(arr_signature[0].toByteArray()));
                            }
                        }
                        goto label_53;
                    }
                    catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException0) {
                    }
                    h50.zzj().zzg().zza("Package name not found", packageManager$NameNotFoundException0);
                    v2 = 0L;
                    goto label_53;
                }
            label_50:
                v2 = 0L;
            }
        label_53:
            j10.g = v2;
        }
        long v3 = j10.g;
        boolean z1 = d20.zzac();
        int v4 = !j10.zzk().zzm;
        j10.zzt();
        if(!d20.zzac()) {
        label_84:
            v5 = v4;
            z2 = z1;
            s7 = null;
        }
        else if(U6.zza() && j10.zze().zza(D.zzbj)) {
            j10.zzj().zzp().zza("Disabled IID for tests.");
            goto label_84;
        }
        else {
            try {
                class0 = j10.zza().getClassLoader().loadClass("com.google.firebase.analytics.FirebaseAnalytics");
            }
            catch(ClassNotFoundException unused_ex) {
                v5 = v4;
                z2 = z1;
                s7 = null;
                goto label_87;
            }
            if(class0 == null) {
                goto label_84;
            }
            else {
                try {
                    v5 = v4;
                    z2 = z1;
                    object0 = class0.getDeclaredMethod("getInstance", Context.class).invoke(null, j10.zza());
                }
                catch(Exception unused_ex) {
                    j10.zzj().zzw().zza("Failed to obtain Firebase Analytics instance");
                    s7 = null;
                    goto label_87;
                }
                if(object0 == null) {
                    s7 = null;
                }
                else {
                    try {
                        s7 = (String)class0.getDeclaredMethod("getFirebaseInstanceId", null).invoke(object0, null);
                    }
                    catch(Exception unused_ex) {
                        j10.zzj().zzv().zza("Failed to retrieve Firebase Instance Id");
                        s7 = null;
                    }
                }
            }
        }
    label_87:
        long v6 = d20.zzn().zzc.zza();
        long v7 = Long.compare(v6, 0L) == 0 ? d20.H : Math.min(d20.H, v6);
        j10.zzu();
        int v8 = j10.k;
        boolean z3 = j10.zze().zzu();
        b2 b21 = j10.zzk();
        b21.zzt();
        boolean z4 = b21.f().getBoolean("deferred_analytics_collection", false);
        j10.zzu();
        String s8 = j10.m;
        Boolean boolean0 = j10.zze().c("google_analytics_default_allow_ad_personalization_signals");
        Boolean boolean1 = boolean0 == null ? null : Boolean.valueOf(!boolean0.booleanValue());
        List list0 = j10.i;
        String s9 = f30.zze();
        if(j10.j == null) {
            j10.j = j10.zzq().zzp();
        }
        String s10 = j10.j;
        if(!G6.zza() || !j10.zze().zza(D.zzbq)) {
            list1 = list0;
            s11 = s8;
            s12 = null;
        }
        else {
            j10.zzt();
            if(j10.o == 0L) {
                list1 = list0;
                s11 = s8;
            }
            else {
                list1 = list0;
                s11 = s8;
                long v9 = ((i)j10.zzb()).currentTimeMillis() - j10.o;
                if(j10.n != null && v9 > 86400000L && j10.p == null) {
                    j10.c();
                }
            }
            if(j10.n == null) {
                j10.c();
            }
            s12 = j10.n;
        }
        Boolean boolean2 = j10.zze().c("google_analytics_sgtm_upload_enabled");
        boolean z5 = boolean2 == null ? false : boolean2.booleanValue();
        H5 h51 = j10.zzq();
        String s13 = j10.b();
        if(h51.zza().getPackageManager() == null) {
            v10 = 0L;
        }
        else {
            try {
                ApplicationInfo applicationInfo0 = c.packageManager(h51.zza()).getApplicationInfo(s13, 0);
                if(applicationInfo0 == null) {
                    goto label_136;
                }
                else {
                    v11 = applicationInfo0.targetSdkVersion;
                }
            }
            catch(PackageManager.NameNotFoundException unused_ex) {
                h51.zzj().zzn().zza("PackageManager failed to find running app: app_id", s13);
                v11 = 0;
            }
            goto label_137;
        label_136:
            v11 = 0;
        label_137:
            v10 = (long)v11;
        }
        if(!u6.zza() || !j10.zze().zza(D.zzcf)) {
            v12 = 0;
        }
        else {
            j10.zzq();
            v12 = Build.VERSION.SDK_INT < 30 || N1.a() <= 3 ? 0 : N1.C();
        }
        long v13 = !u6.zza() || !j10.zze().zza(D.zzcf) ? 0L : j10.zzq().zzh();
        String s14 = j10.zze().zzp();
        return new zzo(s2, s3, s4, v1, s5, 84002L, v3, s, z2, ((boolean)v5), s7, 0L, v7, v8, z3, z4, s11, boolean1, j10.h, list1, s9, s10, s12, z5, v10, v, s1, v12, v13, s14);
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    public final void zza(Bundle bundle0) {
        this.zzt();
        this.zzu();
        this.e(new B4(this, this.j(false), bundle0));
    }

    public final void zza(t0 t00) {
        this.zzt();
        this.zzu();
        this.e(new A4(this, this.j(false), t00));
    }

    public final void zza(t0 t00, zzbe zzbe0, String s) {
        this.zzt();
        this.zzu();
        if(this.zzq().zza(12451000) != 0) {
            this.zzj().zzu().zza("Not bundling data. Service unavailable or out of date");
            this.zzq().zza(t00, new byte[0]);
            return;
        }
        this.e(new E4(this, zzbe0, s, t00));
    }

    public final void zza(AtomicReference atomicReference0) {
        this.zzt();
        this.zzu();
        this.e(new x4(this, atomicReference0, this.j(false)));
    }

    public final void zzad() {
        this.zzt();
        this.zzu();
        if(this.zzah()) {
            return;
        }
        boolean z = this.g();
        M4 m40 = this.c;
        if(z) {
            m40.zza();
            return;
        }
        if(!this.zze().zzx()) {
            List list0 = this.zza().getPackageManager().queryIntentServices(new Intent().setClassName(this.zza(), "com.google.android.gms.measurement.AppMeasurementService"), 0x10000);
            if(list0 != null && !list0.isEmpty()) {
                Intent intent0 = new Intent("com.google.android.gms.measurement.START");
                intent0.setComponent(new ComponentName(this.zza(), "com.google.android.gms.measurement.AppMeasurementService"));
                m40.zza(intent0);
                return;
            }
            this.zzj().zzg().zza("Unable to use remote or local measurement implementation. Please register the AppMeasurementService service in the app manifest");
        }
    }

    public final void zzae() {
        this.zzt();
        this.zzu();
        this.c.zzb();
        try {
            a.getInstance().unbindService(this.zza(), this.c);
        }
        catch(IllegalStateException | IllegalArgumentException unused_ex) {
        }
        this.d = null;
    }

    public final boolean zzah() {
        this.zzt();
        this.zzu();
        return this.d != null;
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final f zzb() {
        return super.zzb();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final x zzc() {
        return super.zzc();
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

    @Override  // com.google.android.gms.measurement.internal.B1
    public final J1 zzg() {
        return super.zzg();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final M1 zzh() {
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

    @Override  // com.google.android.gms.measurement.internal.B1
    public final o3 zzm() {
        return super.zzm();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final j4 zzn() {
        return super.zzn();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final s4 zzo() {
        return super.zzo();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final b5 zzp() {
        return super.zzp();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final H5 zzq() {
        return super.zzq();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final void zzr() {
        super.zzr();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final void zzs() {
        super.zzs();
    }

    @Override  // com.google.android.gms.measurement.internal.B1
    public final void zzt() {
        super.zzt();
    }

    @Override  // com.google.android.gms.measurement.internal.a1
    public final boolean zzz() {
        return false;
    }
}

