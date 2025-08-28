package s4;

import B4.c;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.pm.Signature;
import android.os.IBinder;
import android.os.RemoteException;
import android.os.StrictMode.ThreadPolicy;
import android.os.StrictMode;
import android.util.Log;
import com.google.android.gms.common.zzo;
import com.google.android.gms.common.zzq;
import com.google.android.gms.dynamite.DynamiteModule.LoadingException;
import u4.S;
import u4.s;

public final class g {
    public final Context a;
    public volatile String b;
    public static g c;

    public g(Context context0) {
        super();
        this.a = context0.getApplicationContext();
    }

    public static final q a(PackageInfo packageInfo0, q[] arr_q) {
        Signature[] arr_signature = packageInfo0.signatures;
        if(arr_signature == null) {
            return null;
        }
        if(arr_signature.length != 1) {
            Log.w("GoogleSignatureVerifier", "Package has more than one signature.");
            return null;
        }
        r r0 = new r(packageInfo0.signatures[0].toByteArray());
        for(int v = 0; v < arr_q.length; ++v) {
            if(arr_q[v].equals(r0)) {
                return arr_q[v];
            }
        }
        return null;
    }

    public final y b(String s) {
        y y3;
        y y2;
        PackageInfo packageInfo0;
        y y1;
        zzq zzq0;
        y y0;
        boolean z;
        PackageManager.NameNotFoundException packageManager$NameNotFoundException0 = null;
        if(s == null) {
            return new y(false, "null pkg", null);
        }
        if(!s.equals(this.b)) {
            StrictMode.ThreadPolicy strictMode$ThreadPolicy0 = StrictMode.allowThreadDiskReads();
            try {
                try {
                    t.b();
                    z = ((S)t.c).zzi();
                    goto label_16;
                }
                catch(DynamiteModule.LoadingException | RemoteException dynamiteModule$LoadingException0) {
                }
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", dynamiteModule$LoadingException0);
            }
            catch(Throwable throwable0) {
                StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
                throw throwable0;
            }
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
            z = false;
            goto label_17;
        label_16:
            StrictMode.setThreadPolicy(strictMode$ThreadPolicy0);
        label_17:
            if(z) {
                boolean z1 = f.honorsDebugCertificates(this.a);
                StrictMode.ThreadPolicy strictMode$ThreadPolicy1 = StrictMode.allowThreadDiskReads();
                try {
                    s.checkNotNull(t.e);
                    try {
                        t.b();
                    }
                    catch(DynamiteModule.LoadingException dynamiteModule$LoadingException1) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", dynamiteModule$LoadingException1);
                        y0 = new y(false, "module init: " + dynamiteModule$LoadingException1.getMessage(), dynamiteModule$LoadingException1);
                        y1 = y0;
                        goto label_51;
                    }
                    zzo zzo0 = new zzo(s, z1, false, ((IBinder)c.wrap(t.e)), false);
                    try {
                        zzq0 = ((S)t.c).zze(zzo0);
                    }
                    catch(RemoteException remoteException0) {
                        Log.e("GoogleCertificates", "Failed to get Google certificates from remote", remoteException0);
                        y0 = new y(false, "module call", remoteException0);
                        y1 = y0;
                        goto label_51;
                    }
                    if(zzq0.zzb()) {
                        zzq0.zzc();
                        y1 = new y(true, null, null);
                    }
                    else {
                        String s1 = zzq0.zza();
                        if(zzq0.zzd() == 4) {
                            packageManager$NameNotFoundException0 = new PackageManager.NameNotFoundException();
                        }
                        if(s1 == null) {
                            s1 = "error checking package certificate";
                        }
                        zzq0.zzc();
                        zzq0.zzd();
                        y1 = new y(false, s1, packageManager$NameNotFoundException0);
                    }
                }
                catch(Throwable throwable1) {
                    StrictMode.setThreadPolicy(strictMode$ThreadPolicy1);
                    throw throwable1;
                }
            label_51:
                StrictMode.setThreadPolicy(strictMode$ThreadPolicy1);
            }
            else {
                try {
                    packageInfo0 = this.a.getPackageManager().getPackageInfo(s, 0x40);
                }
                catch(PackageManager.NameNotFoundException packageManager$NameNotFoundException1) {
                    return new y(false, "no pkg " + s, packageManager$NameNotFoundException1);
                }
                boolean z2 = f.honorsDebugCertificates(this.a);
                if(packageInfo0 == null) {
                    y1 = new y(false, "null pkg", null);
                }
                else if(packageInfo0.signatures == null || packageInfo0.signatures.length != 1) {
                    y1 = new y(false, "single cert required", null);
                }
                else {
                    r r0 = new r(packageInfo0.signatures[0].toByteArray());
                    String s2 = packageInfo0.packageName;
                    StrictMode.ThreadPolicy strictMode$ThreadPolicy2 = StrictMode.allowThreadDiskReads();
                    try {
                        y2 = t.a(s2, r0, z2, false);
                    }
                    catch(Throwable throwable2) {
                        StrictMode.setThreadPolicy(strictMode$ThreadPolicy2);
                        throw throwable2;
                    }
                    StrictMode.setThreadPolicy(strictMode$ThreadPolicy2);
                    if(!y2.a || (packageInfo0.applicationInfo == null || (packageInfo0.applicationInfo.flags & 2) == 0)) {
                        y1 = y2;
                    }
                    else {
                        StrictMode.ThreadPolicy strictMode$ThreadPolicy3 = StrictMode.allowThreadDiskReads();
                        try {
                            y3 = t.a(s2, r0, false, true);
                        }
                        catch(Throwable throwable3) {
                            StrictMode.setThreadPolicy(strictMode$ThreadPolicy3);
                            throw throwable3;
                        }
                        StrictMode.setThreadPolicy(strictMode$ThreadPolicy3);
                        y1 = y3.a ? new y(false, "debuggable release cert app rejected", null) : y2;
                    }
                }
            }
            if(y1.a) {
                this.b = s;
            }
            return y1;
        }
        return y.d;
    }

    public static g getInstance(Context context0) {
        s.checkNotNull(context0);
        Class class0 = g.class;
        __monitor_enter(class0);
        try {
            if(g.c == null) {
                Class class1 = t.class;
                __monitor_enter(class1);
                try {
                    if(t.e != null) {
                        Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
                    }
                    else if(context0 != null) {
                        t.e = context0.getApplicationContext();
                    }
                }
                catch(Throwable throwable1) {
                    __monitor_exit(class1);
                    throw throwable1;
                }
                __monitor_exit(class1);
                g.c = new g(context0);
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(class0);
            throw throwable0;
        }
        __monitor_exit(class0);
        return g.c;
    }

    public boolean isGooglePublicSignedPackage(PackageInfo packageInfo0) {
        if(packageInfo0 == null) {
            return false;
        }
        if(g.zzb(packageInfo0, false)) {
            return true;
        }
        if(g.zzb(packageInfo0, true)) {
            if(f.honorsDebugCertificates(this.a)) {
                return true;
            }
            Log.w("GoogleSignatureVerifier", "Test-keys aren\'t accepted on this build.");
        }
        return false;
    }

    public boolean isPackageGoogleSigned(String s) {
        y y0 = this.b(s);
        y0.b();
        return y0.a;
    }

    public boolean isUidGoogleSigned(int v) {
        String[] arr_s = this.a.getPackageManager().getPackagesForUid(v);
        y y0 = null;
        if(arr_s == null || arr_s.length == 0) {
            y0 = new y(false, "no pkgs", null);
        }
        else {
            for(int v1 = 0; v1 < arr_s.length; ++v1) {
                y0 = this.b(arr_s[v1]);
                if(y0.a) {
                    y0.b();
                    return y0.a;
                }
            }
            s.checkNotNull(y0);
        }
        y0.b();
        return y0.a;
    }

    public static final boolean zzb(PackageInfo packageInfo0, boolean z) {
        if(z && packageInfo0 != null && ("com.android.vending".equals(packageInfo0.packageName) || "com.google.android.gms".equals(packageInfo0.packageName))) {
            if(packageInfo0.applicationInfo != null && (packageInfo0.applicationInfo.flags & 0x81) != 0) {
                return packageInfo0 == null || packageInfo0.signatures == null ? false : g.a(packageInfo0, s4.s.a) != null;
            }
            return packageInfo0 == null || packageInfo0.signatures == null ? false : g.a(packageInfo0, new q[]{s4.s.a[0]}) != null;
        }
        return packageInfo0 == null || packageInfo0.signatures == null ? false : (z ? g.a(packageInfo0, s4.s.a) : g.a(packageInfo0, new q[]{s4.s.a[0]})) != null;
    }
}

