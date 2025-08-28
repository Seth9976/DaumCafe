package com.google.android.gms.measurement.internal;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.net.HttpURLConnection;
import jeb.synthetic.TWR;
import y4.f;

public final class e4 extends b3 {
    @Override  // com.google.android.gms.measurement.internal.b3
    public final boolean b() {
        return false;
    }

    public static byte[] c(HttpURLConnection httpURLConnection0) {
        byte[] arr_b1;
        InputStream inputStream0 = null;
        try {
            ByteArrayOutputStream byteArrayOutputStream0 = new ByteArrayOutputStream();
            inputStream0 = httpURLConnection0.getInputStream();
            byte[] arr_b = new byte[0x400];
            int v;
            while((v = inputStream0.read(arr_b)) > 0) {
                byteArrayOutputStream0.write(arr_b, 0, v);
            }
            arr_b1 = byteArrayOutputStream0.toByteArray();
        }
        catch(Throwable throwable0) {
            TWR.safeClose$NT(inputStream0, throwable0);
            throw throwable0;
        }
        inputStream0.close();
        return arr_b1;
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final Context zza() {
        return super.zza();
    }

    @Override  // com.google.android.gms.measurement.internal.c3
    public final f zzb() {
        return super.zzb();
    }

    public final boolean zzc() {
        this.a();
        ConnectivityManager connectivityManager0 = (ConnectivityManager)this.zza().getSystemService("connectivity");
        NetworkInfo networkInfo0 = null;
        if(connectivityManager0 != null) {
            try {
                networkInfo0 = connectivityManager0.getActiveNetworkInfo();
            }
            catch(SecurityException unused_ex) {
            }
        }
        return networkInfo0 != null && networkInfo0.isConnected();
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
}

