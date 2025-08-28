package r4;

import D0.c;
import android.os.IBinder;
import android.os.RemoteException;

public final class l implements Runnable {
    public final r zza;
    public final IBinder zzb;

    public l(r r0, IBinder iBinder0) {
        super();
        this.zza = r0;
        this.zzb = iBinder0;
    }

    @Override
    public final void run() {
        r r0 = this.zza;
        IBinder iBinder0 = this.zzb;
        __monitor_enter(r0);
        try {
            if(iBinder0 == null) {
                r0.a(0, "Null service connection");
                goto label_5;
            }
            r0.d = new c(iBinder0);
            goto label_13;
        }
        catch(Throwable throwable0) {
            __monitor_exit(r0);
            throw throwable0;
        }
    label_5:
        __monitor_exit(r0);
        return;
        try {
            try {
                r0.d = new c(iBinder0);
                goto label_13;
            }
            catch(RemoteException remoteException0) {
            }
            r0.a(0, remoteException0.getMessage());
        }
        catch(Throwable throwable0) {
            __monitor_exit(r0);
            throw throwable0;
        }
        __monitor_exit(r0);
        return;
        try {
        label_13:
            r0.b = 2;
            m m0 = new m(r0);
            r0.g.b.execute(m0);
        }
        catch(Throwable throwable0) {
            __monitor_exit(r0);
            throw throwable0;
        }
        __monitor_exit(r0);
    }
}

