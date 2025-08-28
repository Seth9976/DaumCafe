package com.google.android.gms.measurement.internal;

import com.google.android.gms.internal.measurement.e0;
import java.io.IOException;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map.Entry;
import java.util.Map;
import u4.s;

public final class a2 implements Runnable {
    public final URL b;
    public final byte[] c;
    public final V1 d;
    public final String e;
    public final Map f;
    public final W1 g;

    public a2(W1 w10, String s, URL uRL0, byte[] arr_b, Map map0, V1 v10) {
        this.g = w10;
        super();
        s.checkNotEmpty(s);
        s.checkNotNull(uRL0);
        s.checkNotNull(v10);
        this.b = uRL0;
        this.c = arr_b;
        this.d = v10;
        this.e = s;
        this.f = map0;
    }

    @Override
    public final void run() {
        byte[] arr_b2;
        Map map3;
        int v2;
        Throwable throwable2;
        int v1;
        IOException iOException2;
        int v;
        Map map1;
        Map map0;
        HttpURLConnection httpURLConnection0;
        String s = this.e;
        W1 w10 = this.g;
        w10.zzr();
        OutputStream outputStream0 = null;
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
            httpURLConnection0 = null;
            map0 = null;
            v = 0;
            goto label_80;
        }
        catch(Throwable throwable0) {
            httpURLConnection0 = null;
            map1 = null;
            v1 = 0;
            throwable2 = throwable0;
            goto label_94;
        }
        try {
            Map map2 = this.f;
            if(map2 != null) {
                for(Object object0: map2.entrySet()) {
                    httpURLConnection0.addRequestProperty(((String)((Map.Entry)object0).getKey()), ((String)((Map.Entry)object0).getValue()));
                }
            }
            byte[] arr_b = this.c;
            if(arr_b != null) {
                byte[] arr_b1 = w10.g_().F(arr_b);
                w10.zzj().zzp().zza("Uploading data. size", ((int)arr_b1.length));
                httpURLConnection0.setDoOutput(true);
                httpURLConnection0.addRequestProperty("Content-Encoding", "gzip");
                httpURLConnection0.setFixedLengthStreamingMode(arr_b1.length);
                httpURLConnection0.connect();
                OutputStream outputStream1 = httpURLConnection0.getOutputStream();
                try {
                    outputStream1.write(arr_b1);
                    outputStream1.close();
                }
                catch(IOException iOException1) {
                    map0 = null;
                    v = 0;
                    outputStream0 = outputStream1;
                    iOException2 = iOException1;
                    goto label_81;
                }
                catch(Throwable throwable1) {
                    map1 = null;
                    v1 = 0;
                    outputStream0 = outputStream1;
                    throwable2 = throwable1;
                    goto label_94;
                }
            }
            v2 = httpURLConnection0.getResponseCode();
            goto label_64;
        }
        catch(IOException iOException0) {
            map0 = null;
            v = 0;
            goto label_80;
        }
        catch(Throwable throwable0) {
            map1 = null;
        }
        v1 = 0;
        throwable2 = throwable0;
        goto label_94;
        try {
        label_64:
            map3 = httpURLConnection0.getHeaderFields();
        }
        catch(IOException iOException0) {
            map0 = null;
            v = v2;
            goto label_80;
        }
        catch(Throwable throwable3) {
            map1 = null;
            throwable2 = throwable3;
            v1 = v2;
            goto label_94;
        }
        try {
            arr_b2 = W1.a(httpURLConnection0);
            goto label_103;
        }
        catch(IOException iOException0) {
            v = v2;
            map0 = map3;
        label_80:
            iOException2 = iOException0;
        label_81:
            if(outputStream0 != null) {
                try {
                    outputStream0.close();
                }
                catch(IOException iOException3) {
                    w10.zzj().zzg().zza("Error closing HTTP compressed POST connection output stream. appId", P1.c(s), iOException3);
                }
            }
            if(httpURLConnection0 != null) {
                httpURLConnection0.disconnect();
            }
            w10.zzl().zzb(new X1(this.e, this.d, v, iOException2, null, map0));
            return;
        }
        catch(Throwable throwable4) {
            throwable2 = throwable4;
            v1 = v2;
            map1 = map3;
        }
    label_94:
        if(outputStream0 != null) {
            try {
                outputStream0.close();
            }
            catch(IOException iOException4) {
                w10.zzj().zzg().zza("Error closing HTTP compressed POST connection output stream. appId", P1.c(s), iOException4);
            }
        }
        if(httpURLConnection0 != null) {
            httpURLConnection0.disconnect();
        }
        w10.zzl().zzb(new X1(this.e, this.d, v1, null, null, map1));
        throw throwable2;
    label_103:
        httpURLConnection0.disconnect();
        w10.zzl().zzb(new X1(this.e, this.d, v2, null, arr_b2, map3));
    }
}

