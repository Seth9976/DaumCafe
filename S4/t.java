package s4;

import B4.c;
import C4.d;
import android.content.Context;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.zzs;
import com.google.android.gms.dynamite.DynamiteModule.LoadingException;
import u4.S;
import u4.T;
import u4.U;
import u4.s;

public abstract class t {
    public static final p a;
    public static final p b;
    public static volatile U c;
    public static final Object d;
    public static Context e;

    static {
        new p(q.b("0\u0082\u0005È0\u0082\u0003° \u0003\u0002\u0001\u0002\u0002\u0014\u0010\u008Ae\bsù/\u008EQí"), 0);
        new p(q.b("0\u0082\u0006\u00040\u0082\u0003ì \u0003\u0002\u0001\u0002\u0002\u0014\u0003£²­×árÊkì"), 1);
        t.a = new p(q.b("0\u0082\u0004C0\u0082\u0003+ \u0003\u0002\u0001\u0002\u0002\t\u0000Âà\u0087FdJ0\u008D0"), 2);
        t.b = new p(q.b("0\u0082\u0004¨0\u0082\u0003\u0090 \u0003\u0002\u0001\u0002\u0002\t\u0000Õ\u0085¸l}ÓNõ0"), 3);
        t.d = new Object();
    }

    public static y a(String s, q q0, boolean z, boolean z1) {
        try {
            t.b();
        }
        catch(DynamiteModule.LoadingException dynamiteModule$LoadingException0) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", dynamiteModule$LoadingException0);
            return new y(false, "module init: " + dynamiteModule$LoadingException0.getMessage(), dynamiteModule$LoadingException0);
        }
        s.checkNotNull(t.e);
        zzs zzs0 = new zzs(s, q0, z, z1);
        try {
            if(((S)t.c).zzh(zzs0, c.wrap(t.e.getPackageManager()))) {
                return y.d;
            }
        }
        catch(RemoteException remoteException0) {
            Log.e("GoogleCertificates", "Failed to get Google certificates from remote", remoteException0);
            return new y(false, "module call", remoteException0);
        }
        return new x(new o(z, s, q0));
    }

    public static void b() {
        if(t.c != null) {
            return;
        }
        s.checkNotNull(t.e);
        Object object0 = t.d;
        __monitor_enter(object0);
        try {
            if(t.c == null) {
                t.c = T.zzb(d.load(t.e, d.PREFER_HIGHEST_OR_LOCAL_VERSION_NO_FORCE_STAGING, "com.google.android.gms.googlecertificates").instantiate("com.google.android.gms.common.GoogleCertificatesImpl"));
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(object0);
            throw throwable0;
        }
        __monitor_exit(object0);
    }
}

