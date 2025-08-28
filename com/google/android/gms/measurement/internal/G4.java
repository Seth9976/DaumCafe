package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.e0;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import u4.s;

public final class g4 implements Runnable {
    public final URL b;
    public final d4 c;
    public final String d;
    public final e4 e;

    public g4(e4 e40, String s, URL uRL0, byte[] arr_b, Map map0, d4 d40) {
        this.e = e40;
        super();
        s.checkNotEmpty(s);
        s.checkNotNull(uRL0);
        s.checkNotNull(d40);
        this.b = uRL0;
        this.c = d40;
        this.d = s;
    }

    @Override
    public final void run() {
        byte[] arr_b;
        Throwable throwable1;
        Map map0;
        IOException iOException1;
        int v;
        HttpURLConnection httpURLConnection0;
        e4 e40 = this.e;
        e40.zzr();
        try {
            URLConnection uRLConnection0 = e0.zza().zza(this.b, "client-measurement");
            if(!(uRLConnection0 instanceof HttpURLConnection)) {
                throw new IOException("Failed to obtain HTTP connection");
            }
            httpURLConnection0 = (HttpURLConnection)uRLConnection0;
            httpURLConnection0.setDefaultUseCaches(false);
            httpURLConnection0.setConnectTimeout(60000);
            httpURLConnection0.setReadTimeout(61000);
            httpURLConnection0.setInstanceFollowRedirects(false);
            httpURLConnection0.setDoInput(true);
        }
        catch(IOException iOException0) {
            v = 0;
            iOException1 = iOException0;
            httpURLConnection0 = null;
            map0 = null;
            goto label_50;
        }
        catch(Throwable throwable0) {
            v = 0;
            throwable1 = throwable0;
            httpURLConnection0 = null;
            map0 = null;
            goto label_56;
        }
        try {
            v = httpURLConnection0.getResponseCode();
        }
        catch(IOException iOException2) {
            iOException1 = iOException2;
            map0 = null;
            v = 0;
            goto label_50;
        }
        catch(Throwable throwable2) {
            throwable1 = throwable2;
            map0 = null;
            v = 0;
            goto label_56;
        }
        try {
            map0 = httpURLConnection0.getHeaderFields();
        }
        catch(IOException iOException3) {
            iOException1 = iOException3;
            map0 = null;
            goto label_50;
        }
        catch(Throwable throwable3) {
            throwable1 = throwable3;
            map0 = null;
            goto label_56;
        }
        try {
            arr_b = e4.c(httpURLConnection0);
            goto label_60;
        }
        catch(IOException iOException4) {
            iOException1 = iOException4;
        label_50:
            if(httpURLConnection0 != null) {
                httpURLConnection0.disconnect();
            }
            e40.zzl().zzb(new f4(this, v, iOException1, null, map0));
            return;
        }
        catch(Throwable throwable4) {
            throwable1 = throwable4;
        }
    label_56:
        if(httpURLConnection0 != null) {
            httpURLConnection0.disconnect();
        }
        e40.zzl().zzb(new f4(this, v, null, null, map0));
        throw throwable1;
    label_60:
        httpURLConnection0.disconnect();
        e40.zzl().zzb(new f4(this, v, null, arr_b, map0));
    }
}

