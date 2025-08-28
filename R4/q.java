package r4;

import android.util.Log;
import com.google.android.gms.cloudmessaging.zzs;

public final class q implements Runnable {
    public final r zza;
    public final u zzb;

    public q(r r0, u u0) {
        super();
        this.zza = r0;
        this.zzb = u0;
    }

    @Override
    public final void run() {
        r r0 = this.zza;
        int v = this.zzb.a;
        __monitor_enter(r0);
        try {
            u u0 = (u)r0.f.get(v);
            if(u0 != null) {
                Log.w("MessengerIpcClient", "Timing out request: " + v);
                r0.f.remove(v);
                u0.c(new zzs(3, "Timed out waiting for response", null));
                r0.c();
            }
        }
        catch(Throwable throwable0) {
            __monitor_exit(r0);
            throw throwable0;
        }
        __monitor_exit(r0);
    }
}

