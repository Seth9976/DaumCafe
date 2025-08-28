package r4;

import N4.e;
import N4.j;
import androidx.collection.z0;
import java.util.concurrent.ScheduledFuture;

public final class f implements e {
    public final b zza;
    public final String zzb;
    public final ScheduledFuture zzc;

    public f(b b0, String s, ScheduledFuture scheduledFuture0) {
        super();
        this.zza = b0;
        this.zzb = s;
        this.zzc = scheduledFuture0;
    }

    @Override  // N4.e
    public final void onComplete(j j0) {
        ScheduledFuture scheduledFuture0 = this.zzc;
        z0 z00 = this.zza.a;
        __monitor_enter(z00);
        try {
            this.zza.a.remove(this.zzb);
        }
        catch(Throwable throwable0) {
            __monitor_exit(z00);
            throw throwable0;
        }
        __monitor_exit(z00);
        scheduledFuture0.cancel(false);
    }
}

